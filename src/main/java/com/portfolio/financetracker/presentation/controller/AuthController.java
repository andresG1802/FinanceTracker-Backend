package com.portfolio.financetracker.presentation.controller;

import com.portfolio.financetracker.domain.dto.request.LoginRequest;
import com.portfolio.financetracker.domain.dto.request.RegisterRequest;
import com.portfolio.financetracker.domain.dto.response.AuthResponse;
import com.portfolio.financetracker.domain.usecase.auth.LoginUseCase;
import com.portfolio.financetracker.domain.usecase.auth.RefreshTokenUseCase;
import com.portfolio.financetracker.domain.usecase.auth.RegisterUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Registro, login y refresh de token")
public class AuthController {

    private final RegisterUseCase register;
    private final LoginUseCase login;
    private final RefreshTokenUseCase refreshToken;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nuevo usuario")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return register.execute(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return login.execute(request);
    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Renovar access token usando refresh token")
    public AuthResponse refreshToken(@RequestHeader("Refresh-Token") String token) {
        return refreshToken.execute(token);
    }
}
