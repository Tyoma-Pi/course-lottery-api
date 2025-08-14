package com.course.lottery.service;

import com.course.lottery.api.dto.TicketCreateRequest;
import com.course.lottery.api.dto.TicketResponse;
import com.course.lottery.api.error.ConflictException;
import com.course.lottery.api.error.NotFoundException;
import com.course.lottery.domain.Draw;
import com.course.lottery.domain.DrawStatus;
import com.course.lottery.domain.Ticket;
import com.course.lottery.repo.DrawRepository;
import com.course.lottery.repo.TicketRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class TicketService {
    private final DrawRepository drawRepository;
    private final TicketRepository ticketRepository;

    public TicketService(DrawRepository drawRepository, TicketRepository ticketRepository) {
        this.drawRepository = drawRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public TicketResponse buyTicket(TicketCreateRequest request) {
        Draw draw = drawRepository.findById(request.getDraw_id())
        .orElseThrow(() -> new NotFoundException("Жеребьёвка " + request.getDraw_id() + " не найдена."));
        if (draw.getStatus() != DrawStatus.ACTIVE) {
            throw new ConflictException("Жеребьёвка не проводится.");
        }

        Set<Integer> ticketNumbers = NumberUtils.validateAndNormalize(request.getNumbers());

        Ticket ticket = new Ticket(draw, ticketNumbers);
        ticket = ticketRepository.save(ticket);

        return new TicketResponse(ticket.getId(), draw.getId(), NumberUtils.toList(ticket.getNumbers()), ticket.isWinner());
    }
}
