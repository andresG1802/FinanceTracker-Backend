package com.portfolio.financetracker.domain.dto.response;

import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CategoryResponse {
    private Long id;
    private String name;
    private TransactionType type;
    private String color;
    private String icon;
    private LocalDateTime createdAt;
}
