package com.course.lottery.domain;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "tickets", indexes = {
    @Index(name = "idx_ticket_draw", columnList = "draw_id")
})
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "draw_id", nullable = false)
    private Draw draw;

    @Convert(converter = IntSetConverter.class)
    @Column(name = "numbers", nullable = false)
    private Set<Integer> numbers;

    @Column(name = "winner", nullable = false)
    private boolean winner = false;

    public Ticket() {}

    public Ticket(Draw draw, Set<Integer> numbers) {
        this.draw = draw;
        this.numbers = numbers;
    }

    public Long getId() { return id; }
    public Draw getDraw() { return draw; }
    public void setDraw(Draw draw) { this.draw = draw; }
    public Set<Integer> getNumbers() { return numbers; }
    public void setNumbers(Set<Integer> numbers) { this.numbers = numbers; }
    public boolean isWinner() { return winner; }
    public void setWinner(boolean winner) { this.winner = winner; }
}
