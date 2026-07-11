package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.request.TransactionRequest;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreateTransaction implements CreateTransactionUseCase {

    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public TransactionResponse execute(TransactionRequest request, User user) {
        Category category = resolveCategory(request.getCategoryId(), user);
        Account account = resolveAccount(request.getAccountId(), user);

        Transaction transaction = Transaction.builder()
                .amount(request.getAmount())
                .description(request.getDescription())
                .date(request.getDate())
                .type(request.getType())
                .category(category)
                .account(account)
                .user(user)
                .build();

        if (account != null) {
            updateAccountBalance(account, request.getAmount(), request.getType());
            accountRepository.save(account);
        }

        return TransactionMapper.toResponse(transactionRepository.save(transaction));
    }

    private Category resolveCategory(Long categoryId, User user) {
        if (categoryId == null) return null;
        return categoryRepository.findByIdAndUser(categoryId, user)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + categoryId));
    }

    private Account resolveAccount(Long accountId, User user) {
        if (accountId == null) return null;
        return accountRepository.findByIdAndUser(accountId, user)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id: " + accountId));
    }

    private void updateAccountBalance(Account account, BigDecimal amount, TransactionType type) {
        if (type == TransactionType.INCOME) {
            account.setBalance(account.getBalance().add(amount));
        } else {
            account.setBalance(account.getBalance().subtract(amount));
        }
    }
}
