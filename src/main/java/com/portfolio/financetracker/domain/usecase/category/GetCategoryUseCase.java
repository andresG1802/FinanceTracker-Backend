package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.User;

public interface GetCategoryUseCase {
    CategoryResponse execute(Long id, User user);
}
