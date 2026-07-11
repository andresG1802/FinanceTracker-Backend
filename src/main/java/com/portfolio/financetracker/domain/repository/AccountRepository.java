package com.portfolio.financetracker.domain.repository;

import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Account save(Account account);
    Optional<Account> findByIdAndUser(Long id, User user);
    List<Account> findByUser(User user);
    boolean existsByNameAndUser(String name, User user);
    void delete(Account account);
}
