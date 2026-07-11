package com.portfolio.financetracker.infrastructure.repository;

import com.portfolio.financetracker.domain.datasource.GoalDatasource;
import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class GoalRepositoryImpl implements GoalRepository {

    private final GoalDatasource datasource;

    @Override
    public Goal save(Goal goal) { return datasource.save(goal); }

    @Override
    public Optional<Goal> findByIdAndUser(Long id, User user) { return datasource.findByIdAndUser(id, user); }

    @Override
    public List<Goal> findByUser(User user) { return datasource.findByUser(user); }

    @Override
    public void delete(Goal goal) { datasource.delete(goal); }
}
