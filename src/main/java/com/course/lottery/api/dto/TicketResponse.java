package com.course.lottery.api.dto;

import java.util.List;

public record TicketResponse(Long id, Long draw_id, List<Integer> numbers, boolean winner) {}
