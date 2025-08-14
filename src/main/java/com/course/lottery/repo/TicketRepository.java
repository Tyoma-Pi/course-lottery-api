package com.course.lottery.repo;

import com.course.lottery.domain.Ticket;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findAllByDrawId(Long drawId);
}
