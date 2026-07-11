package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.ContributeToGoalRequest;
import com.portfolio.financetracker.domain.dto.request.GoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.usecase.goal.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@RequiredArgsConstructor
@Tag(name = "Goals", description = "Metas de ahorro con seguimiento de progreso")
public class GoalController {

    private final CreateGoalUseCase createGoal;
    private final GetGoalsUseCase getGoals;
    private final GetGoalUseCase getGoal;
    private final UpdateGoalUseCase updateGoal;
    private final DeleteGoalUseCase deleteGoal;
    private final ContributeToGoalUseCase contributeToGoal;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear meta de ahorro")
    public GoalResponse create(@Valid @RequestBody GoalRequest request,
                               @AuthenticationPrincipal User user) {
        return createGoal.execute(request, user);
    }

    @GetMapping
    @Operation(summary = "Listar todas las metas del usuario")
    public List<GoalResponse> findAll(@AuthenticationPrincipal User user) {
        return getGoals.execute(user);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener meta por ID")
    public GoalResponse findById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return getGoal.execute(id, user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar meta de ahorro")
    public GoalResponse update(@PathVariable Long id,
                               @Valid @RequestBody GoalRequest request,
                               @AuthenticationPrincipal User user) {
        return updateGoal.execute(id, request, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar meta de ahorro")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        deleteGoal.execute(id, user);
    }

    @PostMapping("/{id}/contribute")
    @Operation(summary = "Contribuir monto a una meta de ahorro")
    public GoalResponse contribute(@PathVariable Long id,
                                   @Valid @RequestBody ContributeToGoalRequest request,
                                   @AuthenticationPrincipal User user) {
        return contributeToGoal.execute(id, request, user);
    }
}
