package com.portfolio.financetracker.infrastructure.repository;

import com.portfolio.financetracker.domain.datasource.CategoryDatasource;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {

    private final CategoryDatasource datasource;

    @Override
    public Category save(Category category) { return datasource.save(category); }

    @Override
    public Optional<Category> findByIdAndUser(Long id, User user) { return datasource.findByIdAndUser(id, user); }

    @Override
    public List<Category> findByUser(User user) { return datasource.findByUser(user); }

    @Override
    public List<Category> findByUserAndType(User user, TransactionType type) { return datasource.findByUserAndType(user, type); }

    @Override
    public boolean existsByNameAndUser(String name, User user) { return datasource.existsByNameAndUser(name, user); }

    @Override
    public void delete(Category category) { datasource.delete(category); }
}
