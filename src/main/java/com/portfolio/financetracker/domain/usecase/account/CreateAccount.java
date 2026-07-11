package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.request.AccountRequest;
import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreateAccount implements CreateAccountUseCase {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponse execute(AccountRequest request, User user) {
        if (accountRepository.existsByNameAndUser(request.getName(), user)) {
            throw new BusinessException("Ya existe una cuenta con ese nombre");
        }

        Account account = Account.builder()
                .name(request.getName())
                .type(request.getType())
                .balance(request.getBalance() != null ? request.getBalance() : BigDecimal.ZERO)
                .currency(request.getCurrency() != null ? request.getCurrency() : "USD")
                .description(request.getDescription())
                .user(user)
                .build();

        return AccountMapper.toResponse(accountRepository.save(account));
    }
}
