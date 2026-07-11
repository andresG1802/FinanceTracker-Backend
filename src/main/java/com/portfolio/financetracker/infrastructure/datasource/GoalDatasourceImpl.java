package com.portfolio.financetracker.infrastructure.datasource;

import com.portfolio.financetracker.domain.datasource.GoalDatasource;
import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.infrastructure.persistence.GoalJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class GoalDatasourceImpl implements GoalDatasource {

    private final GoalJpaRepository jpaRepository;

    @Override
    public Goal save(Goal goal) { return jpaRepository.save(goal); }

    @Override
    public Optional<Goal> findByIdAndUser(Long id, User user) { return jpaRepository.findByIdAndUser(id, user); }

    @Override
    public List<Goal> findByUser(User user) { return jpaRepository.findByUser(user); }

    @Override
    public void delete(Goal goal) { jpaRepository.delete(goal); }
}
