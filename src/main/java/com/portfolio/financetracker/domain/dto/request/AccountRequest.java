package com.portfolio.financetracker.domain.dto.request;

import com.portfolio.financetracker.domain.entity.enums.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountRequest {

    @NotBlank(message = "El nombre de la cuenta es obligatorio")
    private String name;

    @NotNull(message = "El tipo de cuenta es obligatorio")
    private AccountType type;

    private BigDecimal balance;

    @Size(min = 3, max = 3, message = "La moneda debe tener 3 caracteres (ej: USD, ARS)")
    private String currency;

    private String description;
}
