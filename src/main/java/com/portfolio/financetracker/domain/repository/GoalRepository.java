package com.portfolio.financetracker.domain.repository;

import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface GoalRepository {
    Goal save(Goal goal);
    Optional<Goal> findByIdAndUser(Long id, User user);
    List<Goal> findByUser(User user);
    void delete(Goal goal);
}
