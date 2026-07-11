package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.request.CategoryRequest;
import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import com.portfolio.financetracker.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCategory implements CreateCategoryUseCase {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse execute(CategoryRequest request, User user) {
        if (categoryRepository.existsByNameAndUser(request.getName(), user)) {
            throw new BusinessException("Ya existe una categoría con ese nombre");
        }

        Category category = Category.builder()
                .name(request.getName())
                .type(request.getType())
                .color(request.getColor())
                .icon(request.getIcon())
                .user(user)
                .build();

        return CategoryMapper.toResponse(categoryRepository.save(category));
    }
}
