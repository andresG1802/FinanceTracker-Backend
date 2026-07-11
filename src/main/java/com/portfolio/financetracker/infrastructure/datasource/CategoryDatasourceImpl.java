package com.portfolio.financetracker.infrastructure.datasource;

import com.portfolio.financetracker.domain.datasource.CategoryDatasource;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.infrastructure.persistence.CategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CategoryDatasourceImpl implements CategoryDatasource {

    private final CategoryJpaRepository jpaRepository;

    @Override
    public Category save(Category category) { return jpaRepository.save(category); }

    @Override
    public Optional<Category> findByIdAndUser(Long id, User user) { return jpaRepository.findByIdAndUser(id, user); }

    @Override
    public List<Category> findByUser(User user) { return jpaRepository.findByUser(user); }

    @Override
    public List<Category> findByUserAndType(User user, TransactionType type) { return jpaRepository.findByUserAndType(user, type); }

    @Override
    public boolean existsByNameAndUser(String name, User user) { return jpaRepository.existsByNameAndUser(name, user); }

    @Override
    public void delete(Category category) { jpaRepository.delete(category); }
}
