package com.course.lottery.api.dto;

import java.util.List;

public record DrawResultsResponse(Long draw_id, String status, List<Integer> winning_numbers, List<TicketResponse> tickets, int winners_counts) {}
