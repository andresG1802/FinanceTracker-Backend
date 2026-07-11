package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.request.AccountRequest;
import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateAccount implements UpdateAccountUseCase {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponse execute(Long id, AccountRequest request, User user) {
        Account account = accountRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id: " + id));

        boolean nameChanged = !account.getName().equals(request.getName());
        if (nameChanged && accountRepository.existsByNameAndUser(request.getName(), user)) {
            throw new BusinessException("Ya existe una cuenta con ese nombre");
        }

        account.setName(request.getName());
        account.setType(request.getType());
        if (request.getBalance() != null) account.setBalance(request.getBalance());
        if (request.getCurrency() != null) account.setCurrency(request.getCurrency());
        account.setDescription(request.getDescription());

        return AccountMapper.toResponse(accountRepository.save(account));
    }
}
