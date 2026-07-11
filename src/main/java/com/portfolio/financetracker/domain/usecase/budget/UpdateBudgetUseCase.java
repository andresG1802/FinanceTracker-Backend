package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.request.BudgetRequest;
import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface UpdateBudgetUseCase {
    BudgetResponse execute(Long id, BudgetRequest request, User user);
}
