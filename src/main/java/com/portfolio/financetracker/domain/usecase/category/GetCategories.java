package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetCategories implements GetCategoriesUseCase {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> execute(User user, TransactionType type) {
        if (type != null) {
            return categoryRepository.findByUserAndType(user, type).stream()
                    .map(CategoryMapper::toResponse)
                    .toList();
        }
        return categoryRepository.findByUser(user).stream()
                .map(CategoryMapper::toResponse)
                .toList();
    }
}
