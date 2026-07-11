package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteBudget implements DeleteBudgetUseCase {

    private final BudgetRepository budgetRepository;

    @Override
    public void execute(Long id, User user) {
        var budget = budgetRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Presupuesto no encontrado con id: " + id));
        budgetRepository.delete(budget);
    }
}
