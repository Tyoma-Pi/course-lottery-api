package com.course.lottery.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class TicketCreateRequest {
    @NotNull
    private Long draw_id;

    @NotEmpty
    @Size(min = 5, max = 5)
    private List<Integer> numbers;

    public Long getDraw_id() { return draw_id; }
    public void setDraw_id(Long draw_id) { this.draw_id = draw_id; }
    public List<Integer> getNumbers() { return numbers; }
    private void setNumbers(List<Integer> numbers) { this.numbers = numbers; }
}
