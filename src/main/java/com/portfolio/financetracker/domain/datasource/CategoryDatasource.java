package com.portfolio.financetracker.domain.datasource;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;

import java.util.List;
import java.util.Optional;

public interface CategoryDatasource {
    Category save(Category category);
    Optional<Category> findByIdAndUser(Long id, User user);
    List<Category> findByUser(User user);
    List<Category> findByUserAndType(User user, TransactionType type);
    boolean existsByNameAndUser(String name, User user);
    void delete(Category category);
}
