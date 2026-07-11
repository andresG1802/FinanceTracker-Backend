package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.request.AccountRequest;
import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface CreateAccountUseCase {
    AccountResponse execute(AccountRequest request, User user);
}
