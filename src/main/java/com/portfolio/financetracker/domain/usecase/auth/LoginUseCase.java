package com.portfolio.financetracker.domain.usecase.auth;

import com.portfolio.financetracker.domain.dto.request.LoginRequest;
import com.portfolio.financetracker.domain.dto.response.AuthResponse;

public interface LoginUseCase {
    AuthResponse execute(LoginRequest request);
}
