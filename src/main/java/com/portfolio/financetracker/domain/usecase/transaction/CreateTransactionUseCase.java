package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.request.TransactionRequest;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface CreateTransactionUseCase {
    TransactionResponse execute(TransactionRequest request, User user);
}
