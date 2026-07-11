package com.portfolio.financetracker.domain.usecase.auth;

import com.portfolio.financetracker.domain.dto.response.AuthResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.UserRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefreshToken implements RefreshTokenUseCase {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public AuthResponse execute(String refreshToken) {
        String userEmail = jwtService.extractUsername(refreshToken);
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));

        if (!jwtService.isTokenValid(refreshToken, user)) {
            throw new BusinessException("Refresh token inválido o expirado");
        }

        return AuthResponse.builder()
                .accessToken(jwtService.generateToken(user))
                .refreshToken(jwtService.generateRefreshToken(user))
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
