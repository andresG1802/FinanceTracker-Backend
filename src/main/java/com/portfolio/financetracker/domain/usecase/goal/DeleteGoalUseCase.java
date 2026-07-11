package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.entity.User;

public interface DeleteGoalUseCase {
    void execute(Long id, User user);
}
