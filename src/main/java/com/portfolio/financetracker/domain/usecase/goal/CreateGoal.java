package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.request.GoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateGoal implements CreateGoalUseCase {

    private final GoalRepository goalRepository;

    @Override
    public GoalResponse execute(GoalRequest request, User user) {
        Goal goal = Goal.builder()
                .name(request.getName())
                .description(request.getDescription())
                .targetAmount(request.getTargetAmount())
                .deadline(request.getDeadline())
                .user(user)
                .build();

        return GoalMapper.toResponse(goalRepository.save(goal));
    }
}
