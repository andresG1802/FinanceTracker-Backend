package com.portfolio.financetracker.infrastructure.persistence;

import com.portfolio.financetracker.domain.entity.Budget;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BudgetJpaRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByUserAndMonthAndYear(User user, Integer month, Integer year);
    Optional<Budget> findByUserAndCategoryAndMonthAndYear(User user, Category category, Integer month, Integer year);
    Optional<Budget> findByIdAndUser(Long id, User user);
    List<Budget> findByUser(User user);
}
