package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;

public interface GetGoalsUseCase {
    List<GoalResponse> execute(User user);
}
