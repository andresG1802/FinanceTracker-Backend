package com.portfolio.financetracker.domain.repository;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findByIdAndUser(Long id, User user);
    List<Category> findByUser(User user);
    List<Category> findByUserAndType(User user, TransactionType type);
    boolean existsByNameAndUser(String name, User user);
    void delete(Category category);
}
