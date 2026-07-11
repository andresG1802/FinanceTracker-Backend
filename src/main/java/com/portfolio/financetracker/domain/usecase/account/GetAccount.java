package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetAccount implements GetAccountUseCase {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponse execute(Long id, User user) {
        return accountRepository.findByIdAndUser(id, user)
                .map(AccountMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id: " + id));
    }
}
