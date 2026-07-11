package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.AccountRequest;
import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.usecase.account.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "Gestión de cuentas bancarias y financieras")
public class AccountController {

    private final CreateAccountUseCase createAccount;
    private final GetAccountsUseCase getAccounts;
    private final GetAccountUseCase getAccount;
    private final UpdateAccountUseCase updateAccount;
    private final DeleteAccountUseCase deleteAccount;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear cuenta financiera")
    public AccountResponse create(@Valid @RequestBody AccountRequest request,
                                  @AuthenticationPrincipal User user) {
        return createAccount.execute(request, user);
    }

    @GetMapping
    @Operation(summary = "Listar todas las cuentas del usuario")
    public List<AccountResponse> findAll(@AuthenticationPrincipal User user) {
        return getAccounts.execute(user);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cuenta por ID")
    public AccountResponse findById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return getAccount.execute(id, user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cuenta financiera")
    public AccountResponse update(@PathVariable Long id,
                                  @Valid @RequestBody AccountRequest request,
                                  @AuthenticationPrincipal User user) {
        return updateAccount.execute(id, request, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar cuenta financiera")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        deleteAccount.execute(id, user);
    }
}
