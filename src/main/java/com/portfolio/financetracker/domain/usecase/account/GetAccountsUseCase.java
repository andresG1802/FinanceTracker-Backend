package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;

public interface GetAccountsUseCase {
    List<AccountResponse> execute(User user);
}
