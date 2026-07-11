package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.request.CategoryRequest;
import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface UpdateCategoryUseCase {
    CategoryResponse execute(Long id, CategoryRequest request, User user);
}
