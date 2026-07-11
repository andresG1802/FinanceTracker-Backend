package com.portfolio.financetracker.infrastructure.repository;

import com.portfolio.financetracker.domain.datasource.AccountDatasource;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AccountRepositoryImpl implements AccountRepository {

    private final AccountDatasource datasource;

    @Override
    public Account save(Account account) { return datasource.save(account); }

    @Override
    public Optional<Account> findByIdAndUser(Long id, User user) { return datasource.findByIdAndUser(id, user); }

    @Override
    public List<Account> findByUser(User user) { return datasource.findByUser(user); }

    @Override
    public boolean existsByNameAndUser(String name, User user) { return datasource.existsByNameAndUser(name, user); }

    @Override
    public void delete(Account account) { datasource.delete(account); }
}
