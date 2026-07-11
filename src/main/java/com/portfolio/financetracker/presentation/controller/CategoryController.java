package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.CategoryRequest;
import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.usecase.category.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@Tag(name = "Categories", description = "Gestión de categorías de ingresos y gastos")
public class CategoryController {

    private final CreateCategoryUseCase createCategory;
    private final GetCategoriesUseCase getCategories;
    private final GetCategoryUseCase getCategory;
    private final UpdateCategoryUseCase updateCategory;
    private final DeleteCategoryUseCase deleteCategory;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear categoría")
    public CategoryResponse create(@Valid @RequestBody CategoryRequest request,
                                   @AuthenticationPrincipal User user) {
        return createCategory.execute(request, user);
    }

    @GetMapping
    @Operation(summary = "Listar todas las categorías del usuario")
    public List<CategoryResponse> findAll(@AuthenticationPrincipal User user,
                                          @RequestParam(required = false) TransactionType type) {
        return getCategories.execute(user, type);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener categoría por ID")
    public CategoryResponse findById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return getCategory.execute(id, user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar categoría")
    public CategoryResponse update(@PathVariable Long id,
                                   @Valid @RequestBody CategoryRequest request,
                                   @AuthenticationPrincipal User user) {
        return updateCategory.execute(id, request, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar categoría")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        deleteCategory.execute(id, user);
    }
}
