package com.course.lottery.api;

import com.course.lottery.api.dto.DrawResponse;
import com.course.lottery.api.dto.DrawResultsResponse;
import com.course.lottery.service.DrawService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/draws")
public class DrawController {
    private final DrawService drawService;

    public DrawController(DrawService drawService) { this.drawService = drawService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DrawResponse createDraw() {
        return drawService.createDraw();
    }

    @PostMapping("/{id}/close")
    public DrawResultsResponse close(@PathVariable("id") Long draw_id) {
        return drawService.closeDraw(draw_id);
    }

    @GetMapping("/{id}/results")
    public DrawResultsResponse results(@PathVariable("id") Long draw_id) {
        return drawService.getResults(draw_id);
    }
}
