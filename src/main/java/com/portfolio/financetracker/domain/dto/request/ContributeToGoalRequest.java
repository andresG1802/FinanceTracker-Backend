package com.portfolio.financetracker.domain.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ContributeToGoalRequest {

    @NotNull(message = "El monto de contribución es obligatorio")
    @Positive(message = "El monto debe ser positivo")
    private BigDecimal amount;
}
