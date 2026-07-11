package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.AccountRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteTransaction implements DeleteTransactionUseCase {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public void execute(Long id, User user) {
        Transaction transaction = transactionRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada con id: " + id));

        if (transaction.getAccount() != null) {
            var account = transaction.getAccount();
            if (transaction.getType() == TransactionType.INCOME) {
                account.setBalance(account.getBalance().subtract(transaction.getAmount()));
            } else {
                account.setBalance(account.getBalance().add(transaction.getAmount()));
            }
            accountRepository.save(account);
        }

        transactionRepository.delete(transaction);
    }
}
