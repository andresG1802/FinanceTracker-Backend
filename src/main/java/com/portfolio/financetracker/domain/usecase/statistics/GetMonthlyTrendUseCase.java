package com.portfolio.financetracker.domain.usecase.statistics;

import com.portfolio.financetracker.domain.dto.response.MonthlyTrendResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetMonthlyTrendUseCase {
    MonthlyTrendResponse execute(User user, int months);
}
