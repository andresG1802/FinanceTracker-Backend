package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.BudgetRequest;
import com.portfolio.financetracker.domain.dto.response.BudgetResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.usecase.budget.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
@Tag(name = "Budgets", description = "Presupuestos mensuales por categoría con alertas")
public class BudgetController {

    private final CreateBudgetUseCase createBudget;
    private final GetBudgetsUseCase getBudgets;
    private final GetBudgetUseCase getBudget;
    private final UpdateBudgetUseCase updateBudget;
    private final DeleteBudgetUseCase deleteBudget;
    private final GetBudgetAlertsUseCase getBudgetAlerts;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear presupuesto mensual")
    public BudgetResponse create(@Valid @RequestBody BudgetRequest request,
                                 @AuthenticationPrincipal User user) {
        return createBudget.execute(request, user);
    }

    @GetMapping
    @Operation(summary = "Listar presupuestos del mes actual (o mes/año especificado)")
    public List<BudgetResponse> findByMonth(
            @AuthenticationPrincipal User user,
            @RequestParam(defaultValue = "0") int month,
            @RequestParam(defaultValue = "0") int year) {
        int m = month == 0 ? LocalDate.now().getMonthValue() : month;
        int y = year == 0 ? LocalDate.now().getYear() : year;
        return getBudgets.execute(user, m, y);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener presupuesto con estado de gasto")
    public BudgetResponse findById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return getBudget.execute(id, user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar monto límite del presupuesto")
    public BudgetResponse update(@PathVariable Long id,
                                 @Valid @RequestBody BudgetRequest request,
                                 @AuthenticationPrincipal User user) {
        return updateBudget.execute(id, request, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar presupuesto")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        deleteBudget.execute(id, user);
    }

    @GetMapping("/alerts")
    @Operation(summary = "Presupuestos con más del 80% consumido (alertas)")
    public List<BudgetResponse> getAlerts(@AuthenticationPrincipal User user) {
        return getBudgetAlerts.execute(user);
    }
}
