package com.portfolio.financetracker.domain.usecase.budget;

import com.portfolio.financetracker.domain.dto.request.BudgetRequest;
import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.Budget;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.BudgetRepository;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateBudget implements CreateBudgetUseCase {

    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public BudgetResponse execute(BudgetRequest request, User user) {
        Category category = categoryRepository.findByIdAndUser(request.getCategoryId(), user)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + request.getCategoryId()));

        if (category.getType() != TransactionType.EXPENSE) {
            throw new BusinessException("Solo se pueden crear presupuestos para categorías de tipo EXPENSE");
        }

        budgetRepository.findByUserAndCategoryAndMonthAndYear(user, category, request.getMonth(), request.getYear())
                .ifPresent(b -> { throw new BusinessException("Ya existe un presupuesto para esa categoría en ese mes/año"); });

        Budget budget = Budget.builder()
                .category(category)
                .limitAmount(request.getLimitAmount())
                .month(request.getMonth())
                .year(request.getYear())
                .user(user)
                .build();

        return BudgetMapper.toResponse(budgetRepository.save(budget), user, transactionRepository);
    }
}
