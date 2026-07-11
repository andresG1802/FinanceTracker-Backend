package com.portfolio.financetracker.infrastructure.persistence;

import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountJpaRepository extends JpaRepository<Account, Long> {
    List<Account> findByUser(User user);
    Optional<Account> findByIdAndUser(Long id, User user);
    boolean existsByNameAndUser(String name, User user);
}
