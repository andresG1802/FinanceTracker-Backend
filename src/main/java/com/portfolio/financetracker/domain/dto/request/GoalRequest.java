package com.portfolio.financetracker.domain.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class GoalRequest {

    @NotBlank(message = "El nombre de la meta es obligatorio")
    private String name;

    private String description;

    @NotNull(message = "El monto objetivo es obligatorio")
    @Positive(message = "El monto objetivo debe ser positivo")
    private BigDecimal targetAmount;

    @Future(message = "La fecha límite debe ser futura")
    private LocalDate deadline;
}
