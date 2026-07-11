package com.portfolio.financetracker.domain.datasource;

import com.portfolio.financetracker.domain.entity.User;

import java.util.Optional;

public interface UserDatasource {
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
