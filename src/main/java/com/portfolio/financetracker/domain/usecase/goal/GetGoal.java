package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetGoal implements GetGoalUseCase {

    private final GoalRepository goalRepository;

    @Override
    public GoalResponse execute(Long id, User user) {
        return goalRepository.findByIdAndUser(id, user)
                .map(GoalMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Meta no encontrada con id: " + id));
    }
}
