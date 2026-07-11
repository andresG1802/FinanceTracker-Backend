package com.portfolio.financetracker.domain.datasource;

import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface GoalDatasource {
    Goal save(Goal goal);
    Optional<Goal> findByIdAndUser(Long id, User user);
    List<Goal> findByUser(User user);
    void delete(Goal goal);
}
