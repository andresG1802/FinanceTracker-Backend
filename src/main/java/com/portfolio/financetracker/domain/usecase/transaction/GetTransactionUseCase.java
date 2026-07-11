package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetTransactionUseCase {
    TransactionResponse execute(Long id, User user);
}
