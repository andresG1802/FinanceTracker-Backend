package com.portfolio.financetracker.domain.usecase.auth;

import com.portfolio.financetracker.domain.dto.request.RegisterRequest;
import com.portfolio.financetracker.domain.dto.response.AuthResponse;

public interface RegisterUseCase {
    AuthResponse execute(RegisterRequest request);
}
