package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetBudgetAlerts implements GetBudgetAlertsUseCase {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public List<BudgetResponse> execute(User user) {
        return budgetRepository.findByUser(user).stream()
                .map(b -> BudgetMapper.toResponse(b, user, transactionRepository))
                .filter(b -> b.getPercentageUsed() >= 80.0)
                .toList();
    }
}
