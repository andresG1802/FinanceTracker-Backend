package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.response.PageResponse;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;

import java.time.LocalDate;

public interface GetTransactionsUseCase {
    PageResponse<TransactionResponse> execute(User user, TransactionType type,
                                              LocalDate startDate, LocalDate endDate,
                                              int page, int size);
}
