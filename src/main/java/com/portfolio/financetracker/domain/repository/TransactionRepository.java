package com.portfolio.financetracker.domain.repository;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    Optional<Transaction> findByIdAndUser(Long id, User user);
    Page<Transaction> findByUser(User user, Pageable pageable);
    Page<Transaction> findByUserAndType(User user, TransactionType type, Pageable pageable);
    Page<Transaction> findByUserAndDateBetween(User user, LocalDate start, LocalDate end, Pageable pageable);
    BigDecimal sumAmountByUserAndTypeAndDateBetween(User user, TransactionType type, LocalDate start, LocalDate end);
    BigDecimal sumAmountByUserAndCategoryAndDateBetween(User user, Category category, LocalDate start, LocalDate end);
    List<Object[]> sumByCategory(User user, TransactionType type, LocalDate start, LocalDate end);
    List<Object[]> monthlyTrend(User user, LocalDate since);
    void delete(Transaction transaction);
}
