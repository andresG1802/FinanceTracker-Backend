package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;

import java.util.List;

public interface GetCategoriesUseCase {
    List<CategoryResponse> execute(User user, TransactionType type);
}
