package com.portfolio.financetracker.domain.dto.request;

import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionRequest {

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser positivo")
    private BigDecimal amount;

    private String description;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate date;

    @NotNull(message = "El tipo es obligatorio (INCOME o EXPENSE)")
    private TransactionType type;

    private Long categoryId;

    private Long accountId;
}
