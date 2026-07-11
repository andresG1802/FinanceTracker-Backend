package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;

import java.util.List;

public interface GetBudgetsUseCase {
    List<BudgetResponse> execute(User user, int month, int year);
}
