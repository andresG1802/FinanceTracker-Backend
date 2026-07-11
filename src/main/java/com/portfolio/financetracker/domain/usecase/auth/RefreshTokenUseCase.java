package com.portfolio.financetracker.domain.usecase.auth;

import com.portfolio.financetracker.domain.dto.response.AuthResponse;

public interface RefreshTokenUseCase {
    AuthResponse execute(String refreshToken);
}
