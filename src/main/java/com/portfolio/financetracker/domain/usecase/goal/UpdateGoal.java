package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.request.GoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateGoal implements UpdateGoalUseCase {

    private final GoalRepository goalRepository;

    @Override
    public GoalResponse execute(Long id, GoalRequest request, User user) {
        Goal goal = goalRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Meta no encontrada con id: " + id));

        goal.setName(request.getName());
        goal.setDescription(request.getDescription());
        goal.setTargetAmount(request.getTargetAmount());
        goal.setDeadline(request.getDeadline());

        return GoalMapper.toResponse(goalRepository.save(goal));
    }
}
