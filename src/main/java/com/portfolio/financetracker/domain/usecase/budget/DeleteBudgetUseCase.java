package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.entity.User;

public interface DeleteBudgetUseCase {
    void execute(Long id, User user);
}
