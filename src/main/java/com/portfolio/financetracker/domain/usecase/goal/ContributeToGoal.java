package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.request.ContributeToGoalRequest;
import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.Goal;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.GoalStatus;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import com.portfolio.financetracker.exception.BusinessException;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContributeToGoal implements ContributeToGoalUseCase {

    private final GoalRepository goalRepository;

    @Override
    public GoalResponse execute(Long id, ContributeToGoalRequest request, User user) {
        Goal goal = goalRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Meta no encontrada con id: " + id));

        if (goal.getStatus() != GoalStatus.IN_PROGRESS) {
            throw new BusinessException("Solo se pueden hacer contribuciones a metas en progreso");
        }

        goal.setCurrentAmount(goal.getCurrentAmount().add(request.getAmount()));

        if (goal.getCurrentAmount().compareTo(goal.getTargetAmount()) >= 0) {
            goal.setStatus(GoalStatus.COMPLETED);
        }

        return GoalMapper.toResponse(goalRepository.save(goal));
    }
}
