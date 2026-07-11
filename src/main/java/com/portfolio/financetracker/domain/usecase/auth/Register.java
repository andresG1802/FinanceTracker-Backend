package com.portfolio.financetracker.domain.usecase.auth;

import com.portfolio.financetracker.domain.dto.request.RegisterRequest;
import com.portfolio.financetracker.domain.dto.response.AuthResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.UserRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Register implements RegisterUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse execute(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("El email ya está registrado");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);

        return AuthResponse.builder()
                .accessToken(jwtService.generateToken(user))
                .refreshToken(jwtService.generateRefreshToken(user))
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
