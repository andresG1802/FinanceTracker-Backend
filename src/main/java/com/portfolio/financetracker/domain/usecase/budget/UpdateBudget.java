package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.request.BudgetRequest;
import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateBudget implements UpdateBudgetUseCase {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public BudgetResponse execute(Long id, BudgetRequest request, User user) {
        var budget = budgetRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Presupuesto no encontrado con id: " + id));
        budget.setLimitAmount(request.getLimitAmount());
        return BudgetMapper.toResponse(budgetRepository.save(budget), user, transactionRepository);
    }
}
