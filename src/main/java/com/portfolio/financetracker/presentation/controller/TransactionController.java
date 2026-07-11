package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.TransactionRequest;
import com.portfolio.financetracker.domain.dto.response.PageResponse;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.usecase.transaction.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Gestión de transacciones con filtros y paginación")
public class TransactionController {

    private final CreateTransactionUseCase createTransaction;
    private final GetTransactionsUseCase getTransactions;
    private final GetTransactionUseCase getTransaction;
    private final UpdateTransactionUseCase updateTransaction;
    private final DeleteTransactionUseCase deleteTransaction;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar transacción")
    public TransactionResponse create(@Valid @RequestBody TransactionRequest request,
                                      @AuthenticationPrincipal User user) {
        return createTransaction.execute(request, user);
    }

    @GetMapping
    @Operation(summary = "Listar transacciones con filtros opcionales y paginación")
    public PageResponse<TransactionResponse> findAll(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return getTransactions.execute(user, type, startDate, endDate, page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener transacción por ID")
    public TransactionResponse findById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return getTransaction.execute(id, user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar transacción")
    public TransactionResponse update(@PathVariable Long id,
                                      @Valid @RequestBody TransactionRequest request,
                                      @AuthenticationPrincipal User user) {
        return updateTransaction.execute(id, request, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar transacción")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        deleteTransaction.execute(id, user);
    }
}
