package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.entity.User;

public interface DeleteCategoryUseCase {
    void execute(Long id, User user);
}
