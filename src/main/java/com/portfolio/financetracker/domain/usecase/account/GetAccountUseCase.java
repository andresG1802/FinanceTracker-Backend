package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetAccountUseCase {
    AccountResponse execute(Long id, User user);
}
