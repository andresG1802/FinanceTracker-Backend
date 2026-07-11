package com.portfolio.financetracker.domain.dto.request;

import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotNull(message = "El tipo es obligatorio (INCOME o EXPENSE)")
    private TransactionType type;

    private String color;

    private String icon;
}
