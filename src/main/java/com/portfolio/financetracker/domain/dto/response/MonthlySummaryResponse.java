package com.portfolio.financetracker.domain.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class MonthlySummaryResponse {
    private int month;
    private int year;
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal balance;
    private List<CategoryExpenseResponse> expensesByCategory;

    @Data
    @Builder
    public static class CategoryExpenseResponse {
        private String categoryName;
        private String categoryColor;
        private BigDecimal total;
        private double percentage;
    }
}
