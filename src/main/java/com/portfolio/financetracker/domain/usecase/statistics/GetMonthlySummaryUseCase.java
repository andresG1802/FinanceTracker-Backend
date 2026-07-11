package com.portfolio.financetracker.domain.usecase.statistics;

import com.portfolio.financetracker.domain.dto.response.MonthlySummaryResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetMonthlySummaryUseCase {
    MonthlySummaryResponse execute(User user, int month, int year);
}
