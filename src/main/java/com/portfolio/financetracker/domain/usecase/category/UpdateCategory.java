package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.dto.request.CategoryRequest;
import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateCategory implements UpdateCategoryUseCase {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse execute(Long id, CategoryRequest request, User user) {
        Category category = categoryRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + id));

        boolean nameChanged = !category.getName().equals(request.getName());
        if (nameChanged && categoryRepository.existsByNameAndUser(request.getName(), user)) {
            throw new BusinessException("Ya existe una categoría con ese nombre");
        }

        category.setName(request.getName());
        category.setType(request.getType());
        category.setColor(request.getColor());
        category.setIcon(request.getIcon());

        return CategoryMapper.toResponse(categoryRepository.save(category));
    }
}
