package com.course.lottery.domain;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "draws")
public class Draw {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DrawStatus status = DrawStatus.ACTIVE;

    @Convert(converter = IntSetConverter.class)
    @Column(name = "winning_numbers")
    private Set<Integer> winningNumbers;

    public Draw() {}
    public Draw(DrawStatus status) { this.status = status; }

    public Long getId() { return id; }
    public DrawStatus getStatus() { return status; }
    public void setStatus(DrawStatus status) { this.status = status; }
    public Set<Integer> getWinningNumbers() { return winningNumbers; }
    public void setWinningNumbers(Set<Integer> winningNumbers) { this.winningNumbers = winningNumbers; }
}
