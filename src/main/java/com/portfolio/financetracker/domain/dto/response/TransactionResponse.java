package com.portfolio.financetracker.domain.dto.response;

import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {
    private Long id;
    private BigDecimal amount;
    private String description;
    private LocalDate date;
    private TransactionType type;
    private CategoryResponse category;
    private AccountResponse account;
    private LocalDateTime createdAt;
}
