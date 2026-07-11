package com.portfolio.financetracker.domain.usecase.category;

import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.CategoryRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCategory implements DeleteCategoryUseCase {

    private final CategoryRepository categoryRepository;

    @Override
    public void execute(Long id, User user) {
        Category category = categoryRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + id));
        categoryRepository.delete(category);
    }
}
