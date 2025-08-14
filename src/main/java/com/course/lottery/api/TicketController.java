package com.course.lottery.api;

import com.course.lottery.api.dto.TicketCreateRequest;
import com.course.lottery.api.dto.TicketResponse;
import com.course.lottery.service.TicketService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) { this.ticketService = ticketService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse buy(@Valid @RequestBody TicketCreateRequest request) {
        return ticketService.buyTicket(request);
    }
}
