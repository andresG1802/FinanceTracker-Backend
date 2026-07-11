package com.portfolio.financetracker.infrastructure.persistence;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionJpaRepository extends JpaRepository<Transaction, Long> {

    Page<Transaction> findByUserOrderByDateDesc(User user, Pageable pageable);
    Page<Transaction> findByUserAndTypeOrderByDateDesc(User user, TransactionType type, Pageable pageable);
    Page<Transaction> findByUserAndDateBetweenOrderByDateDesc(User user, LocalDate start, LocalDate end, Pageable pageable);
    Optional<Transaction> findByIdAndUser(Long id, User user);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user = :user AND t.type = :type AND t.date BETWEEN :start AND :end")
    BigDecimal sumAmountByUserAndTypeAndDateBetween(@Param("user") User user, @Param("type") TransactionType type,
                                                    @Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user = :user AND t.category = :category AND t.date BETWEEN :start AND :end")
    BigDecimal sumAmountByUserAndCategoryAndDateBetween(@Param("user") User user, @Param("category") Category category,
                                                        @Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("""
            SELECT t.category, SUM(t.amount) as total
            FROM Transaction t
            WHERE t.user = :user AND t.type = :type AND t.date BETWEEN :start AND :end
            GROUP BY t.category ORDER BY total DESC
            """)
    List<Object[]> sumByCategory(@Param("user") User user, @Param("type") TransactionType type,
                                 @Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("""
            SELECT FUNCTION('YEAR', t.date), FUNCTION('MONTH', t.date), t.type, SUM(t.amount)
            FROM Transaction t WHERE t.user = :user AND t.date >= :since
            GROUP BY FUNCTION('YEAR', t.date), FUNCTION('MONTH', t.date), t.type
            ORDER BY FUNCTION('YEAR', t.date), FUNCTION('MONTH', t.date)
            """)
    List<Object[]> monthlyTrend(@Param("user") User user, @Param("since") LocalDate since);
}
