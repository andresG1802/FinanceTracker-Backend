package com.portfolio.financetracker.infrastructure.repository;

import com.portfolio.financetracker.domain.datasource.UserDatasource;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserDatasource datasource;

    @Override
    public User save(User user) { return datasource.save(user); }

    @Override
    public Optional<User> findByEmail(String email) { return datasource.findByEmail(email); }

    @Override
    public boolean existsByEmail(String email) { return datasource.existsByEmail(email); }
}
