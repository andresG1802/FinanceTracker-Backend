package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.request.ContributeToGoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface ContributeToGoalUseCase {
    GoalResponse execute(Long id, ContributeToGoalRequest request, User user);
}
