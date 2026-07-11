package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.entity.User;

public interface DeleteTransactionUseCase {
    void execute(Long id, User user);
}
