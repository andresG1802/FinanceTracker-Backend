package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetBudget implements GetBudgetUseCase {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public BudgetResponse execute(Long id, User user) {
        return budgetRepository.findByIdAndUser(id, user)
                .map(b -> BudgetMapper.toResponse(b, user, transactionRepository))
                .orElseThrow(() -> new ResourceNotFoundException("Presupuesto no encontrado con id: " + id));
    }
}
