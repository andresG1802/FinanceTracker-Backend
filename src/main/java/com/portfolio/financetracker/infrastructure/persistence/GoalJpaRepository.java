package com.portfolio.financetracker.infrastructure.persistence;

import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GoalJpaRepository extends JpaRepository<Goal, Long> {
    List<Goal> findByUser(User user);
    Optional<Goal> findByIdAndUser(Long id, User user);
}
