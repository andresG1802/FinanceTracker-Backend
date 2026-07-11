package com.portfolio.financetracker.infrastructure.datasource;

import com.portfolio.financetracker.domain.datasource.BudgetDatasource;
import com.portfolio.financetracker.domain.entity.Budget;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.infrastructure.persistence.BudgetJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BudgetDatasourceImpl implements BudgetDatasource {

    private final BudgetJpaRepository jpaRepository;

    @Override
    public Budget save(Budget budget) { return jpaRepository.save(budget); }

    @Override
    public Optional<Budget> findByIdAndUser(Long id, User user) { return jpaRepository.findByIdAndUser(id, user); }

    @Override
    public List<Budget> findByUserAndMonthAndYear(User user, Integer month, Integer year) { return jpaRepository.findByUserAndMonthAndYear(user, month, year); }

    @Override
    public Optional<Budget> findByUserAndCategoryAndMonthAndYear(User user, Category category, Integer month, Integer year) { return jpaRepository.findByUserAndCategoryAndMonthAndYear(user, category, month, year); }

    @Override
    public List<Budget> findByUser(User user) { return jpaRepository.findByUser(user); }

    @Override
    public void delete(Budget budget) { jpaRepository.delete(budget); }
}
