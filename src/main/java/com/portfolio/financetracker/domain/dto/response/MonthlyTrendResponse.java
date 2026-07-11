package com.portfolio.financetracker.domain.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class MonthlyTrendResponse {
    private List<TrendPoint> trend;

    @Data
    @Builder
    public static class TrendPoint {
        private int year;
        private int month;
        private BigDecimal income;
        private BigDecimal expenses;
        private BigDecimal balance;
    }
}
