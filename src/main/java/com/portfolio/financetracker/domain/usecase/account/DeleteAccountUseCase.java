package com.portfolio.financetracker.domain.usecase.account;

import com.portfolio.financetracker.domain.entity.User;

public interface DeleteAccountUseCase {
    void execute(Long id, User user);
}
