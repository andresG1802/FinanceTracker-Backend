package com.portfolio.financetracker.infrastructure.repository;

import com.portfolio.financetracker.domain.datasource.BudgetDatasource;
import com.portfolio.financetracker.domain.entity.Budget;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BudgetRepositoryImpl implements BudgetRepository {

    private final BudgetDatasource datasource;

    @Override
    public Budget save(Budget budget) { return datasource.save(budget); }

    @Override
    public Optional<Budget> findByIdAndUser(Long id, User user) { return datasource.findByIdAndUser(id, user); }

    @Override
    public List<Budget> findByUserAndMonthAndYear(User user, Integer month, Integer year) { return datasource.findByUserAndMonthAndYear(user, month, year); }

    @Override
    public Optional<Budget> findByUserAndCategoryAndMonthAndYear(User user, Category category, Integer month, Integer year) { return datasource.findByUserAndCategoryAndMonthAndYear(user, category, month, year); }

    @Override
    public List<Budget> findByUser(User user) { return datasource.findByUser(user); }

    @Override
    public void delete(Budget budget) { datasource.delete(budget); }
}
