package com.course.lottery.repo;

import com.course.lottery.domain.Draw;
import com.course.lottery.domain.DrawStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DrawRepository extends JpaRepository<Draw, Long> {
    boolean existsByStatus(DrawStatus status);
    Optional<Draw> findByStatus(DrawStatus status);
}
