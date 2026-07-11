package com.portfolio.financetracker.infrastructure.persistence;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryJpaRepository extends JpaRepository<Category, Long> {
    List<Category> findByUser(User user);
    List<Category> findByUserAndType(User user, TransactionType type);
    Optional<Category> findByIdAndUser(Long id, User user);
    boolean existsByNameAndUser(String name, User user);
}
