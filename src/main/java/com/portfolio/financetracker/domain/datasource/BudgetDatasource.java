package com.portfolio.financetracker.domain.datasource;

import com.portfolio.financetracker.domain.entity.Budget;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface BudgetDatasource {
    Budget save(Budget budget);
    Optional<Budget> findByIdAndUser(Long id, User user);
    List<Budget> findByUserAndMonthAndYear(User user, Integer month, Integer year);
    Optional<Budget> findByUserAndCategoryAndMonthAndYear(User user, Category category, Integer month, Integer year);
    List<Budget> findByUser(User user);
    void delete(Budget budget);
}
