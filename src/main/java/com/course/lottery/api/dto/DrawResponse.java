package com.course.lottery.api.dto;

import java.util.List;

public record DrawResponse(Long id, String status, List<Integer> winning_numbers) {}
