package com.course.lottery.service;

import com.course.lottery.api.dto.*;
import com.course.lottery.api.error.ConflictException;
import com.course.lottery.api.error.NotFoundException;
import com.course.lottery.domain.Draw;
import com.course.lottery.domain.DrawStatus;
import com.course.lottery.domain.Ticket;
import com.course.lottery.repo.DrawRepository;
import com.course.lottery.repo.TicketRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class DrawService {
    private final DrawRepository drawRepository;
    private final TicketRepository ticketRepository;

    public DrawService(DrawRepository drawRepository, TicketRepository ticketRepository) {
        this.drawRepository = drawRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public DrawResponse createDraw() {
        if (drawRepository.existsByStatus(DrawStatus.ACTIVE)) {
            throw new ConflictException("Активная жеребьёвка уже существует.");
        }
        Draw draw = new Draw(DrawStatus.ACTIVE);
        draw = drawRepository.save(draw);
        return new DrawResponse(draw.getId(), draw.getStatus().name(), NumberUtils.toList(draw.getWinningNumbers()));
    }

    @Transactional
    public DrawResultsResponse closeDraw(Long drawId) {
        Draw draw = drawRepository.findById(drawId)
        .orElseThrow(() -> new NotFoundException("Жеребьёвка " + drawId + " не найдена."));
        if (draw.getStatus() == DrawStatus.CLOSED) {
            throw new ConflictException("Жеребьёвка уже закрыта.");
        }

        Set<Integer> winningNumbers = NumberUtils.randomWinning();
        draw.setWinningNumbers(winningNumbers);
        draw.setStatus(DrawStatus.CLOSED);
        drawRepository.save(draw);

        List<Ticket> winningTickets = ticketRepository.findAllByDrawId(draw.getId());
        int winners = 0;
        for (Ticket ticket : winningTickets) {
            boolean win = winningNumbers.equals(ticket.getNumbers());
            ticket.setWinner(win);
            if (win) winners++;
        }
        ticketRepository.saveAll(winningTickets);

        List<TicketResponse> ticketDtos = winningTickets.stream()
        .map(ticket -> new TicketResponse(
            ticket.getId(),
            draw.getId(),
            NumberUtils.toList(ticket.getNumbers()),
            ticket.isWinner()))
        .toList();

        return new DrawResultsResponse(draw.getId(), draw.getStatus().name(), NumberUtils.toList(draw.getWinningNumbers()), ticketDtos, winners);
    }

    @Transactional(readOnly = true)
    public DrawResultsResponse getResults(Long drawId) {
        Draw draw = drawRepository.findById(drawId)
        .orElseThrow(() -> new NotFoundException("Жеребьёвка " + drawId + " не найдена."));

        List<Ticket> winningTickets = ticketRepository.findAllByDrawId(draw.getId());
        int winners = (int) winningTickets.stream().filter(Ticket::isWinner).count();

        return new DrawResultsResponse(
            draw.getId(),
            draw.getStatus().name(),
            NumberUtils.toList(draw.getWinningNumbers()),
            winningTickets.stream().map(ticket -> new TicketResponse(
                ticket.getId(),
                draw.getId(),
                NumberUtils.toList(ticket.getNumbers()),
                ticket.isWinner()
            )).toList(),
            winners
        );
    }
}
