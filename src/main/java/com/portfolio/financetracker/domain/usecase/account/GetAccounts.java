package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAccounts implements GetAccountsUseCase {

    private final AccountRepository accountRepository;

    @Override
    public List<AccountResponse> execute(User user) {
        return accountRepository.findByUser(user).stream()
                .map(AccountMapper::toResponse)
                .toList();
    }
}
