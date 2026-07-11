package com.portfolio.financetracker.infrastructure.datasource;

import com.portfolio.financetracker.domain.datasource.TransactionDatasource;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.infrastructure.persistence.TransactionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TransactionDatasourceImpl implements TransactionDatasource {

    private final TransactionJpaRepository jpaRepository;

    @Override
    public Transaction save(Transaction t) { return jpaRepository.save(t); }

    @Override
    public Optional<Transaction> findByIdAndUser(Long id, User user) { return jpaRepository.findByIdAndUser(id, user); }

    @Override
    public Page<Transaction> findByUser(User user, Pageable pageable) { return jpaRepository.findByUserOrderByDateDesc(user, pageable); }

    @Override
    public Page<Transaction> findByUserAndType(User user, TransactionType type, Pageable pageable) { return jpaRepository.findByUserAndTypeOrderByDateDesc(user, type, pageable); }

    @Override
    public Page<Transaction> findByUserAndDateBetween(User user, LocalDate start, LocalDate end, Pageable pageable) { return jpaRepository.findByUserAndDateBetweenOrderByDateDesc(user, start, end, pageable); }

    @Override
    public BigDecimal sumAmountByUserAndTypeAndDateBetween(User user, TransactionType type, LocalDate start, LocalDate end) { return jpaRepository.sumAmountByUserAndTypeAndDateBetween(user, type, start, end); }

    @Override
    public BigDecimal sumAmountByUserAndCategoryAndDateBetween(User user, Category category, LocalDate start, LocalDate end) { return jpaRepository.sumAmountByUserAndCategoryAndDateBetween(user, category, start, end); }

    @Override
    public List<Object[]> sumByCategory(User user, TransactionType type, LocalDate start, LocalDate end) { return jpaRepository.sumByCategory(user, type, start, end); }

    @Override
    public List<Object[]> monthlyTrend(User user, LocalDate since) { return jpaRepository.monthlyTrend(user, since); }

    @Override
    public void delete(Transaction t) { jpaRepository.delete(t); }
}
