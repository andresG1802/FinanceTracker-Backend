package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetGoalUseCase {
    GoalResponse execute(Long id, User user);
}
