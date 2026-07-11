package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.response.MonthlySummaryResponse;
import com.portfolio.financetracker.domain.dto.response.MonthlyTrendResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.usecase.statistics.GetMonthlySummaryUseCase;
import com.portfolio.financetracker.domain.usecase.statistics.GetMonthlyTrendUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
@Tag(name = "Statistics", description = "Resúmenes, reportes y tendencias financieras")
public class StatisticsController {

    private final GetMonthlySummaryUseCase getMonthlySummary;
    private final GetMonthlyTrendUseCase getMonthlyTrend;

    @GetMapping("/summary")
    @Operation(summary = "Resumen mensual: ingresos, gastos, balance y desglose por categoría")
    public MonthlySummaryResponse getMonthlySummary(
            @AuthenticationPrincipal User user,
            @RequestParam(defaultValue = "0") int month,
            @RequestParam(defaultValue = "0") int year) {
        int m = month == 0 ? LocalDate.now().getMonthValue() : month;
        int y = year == 0 ? LocalDate.now().getYear() : year;
        return getMonthlySummary.execute(user, m, y);
    }

    @GetMapping("/trend")
    @Operation(summary = "Tendencia mensual de ingresos y gastos (últimos N meses)")
    public MonthlyTrendResponse getMonthlyTrend(
            @AuthenticationPrincipal User user,
            @RequestParam(defaultValue = "6") int months) {
        return getMonthlyTrend.execute(user, months);
    }
}
