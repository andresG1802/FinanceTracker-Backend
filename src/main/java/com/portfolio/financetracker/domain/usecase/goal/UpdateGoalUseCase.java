package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.request.GoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface UpdateGoalUseCase {
    GoalResponse execute(Long id, GoalRequest request, User user);
}
