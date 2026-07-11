package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteAccount implements DeleteAccountUseCase {

    private final AccountRepository accountRepository;

    @Override
    public void execute(Long id, User user) {
        var account = accountRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id: " + id));
        accountRepository.delete(account);
    }
}
