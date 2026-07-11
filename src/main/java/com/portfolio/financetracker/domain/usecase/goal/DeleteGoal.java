package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteGoal implements DeleteGoalUseCase {

    private final GoalRepository goalRepository;

    @Override
    public void execute(Long id, User user) {
        var goal = goalRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Meta no encontrada con id: " + id));
        goalRepository.delete(goal);
    }
}
