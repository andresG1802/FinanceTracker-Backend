package com.portfolio.financetracker.infrastructure.datasource;

import com.portfolio.financetracker.domain.datasource.AccountDatasource;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.infrastructure.persistence.AccountJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AccountDatasourceImpl implements AccountDatasource {

    private final AccountJpaRepository jpaRepository;

    @Override
    public Account save(Account account) { return jpaRepository.save(account); }

    @Override
    public Optional<Account> findByIdAndUser(Long id, User user) { return jpaRepository.findByIdAndUser(id, user); }

    @Override
    public List<Account> findByUser(User user) { return jpaRepository.findByUser(user); }

    @Override
    public boolean existsByNameAndUser(String name, User user) { return jpaRepository.existsByNameAndUser(name, user); }

    @Override
    public void delete(Account account) { jpaRepository.delete(account); }
}
