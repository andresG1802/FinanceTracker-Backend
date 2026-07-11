package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.Goal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class GoalMapper {

    private GoalMapper() {}

    public static GoalResponse toResponse(Goal goal) {
        BigDecimal remaining = goal.getTargetAmount().subtract(goal.getCurrentAmount());
        double progress = goal.getTargetAmount().compareTo(BigDecimal.ZERO) == 0 ? 0
                : goal.getCurrentAmount()
                .divide(goal.getTargetAmount(), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)).doubleValue();

        return GoalResponse.builder()
                .id(goal.getId())
                .name(goal.getName())
                .description(goal.getDescription())
                .targetAmount(goal.getTargetAmount())
                .currentAmount(goal.getCurrentAmount())
                .remainingAmount(remaining.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : remaining)
                .progressPercentage(Math.min(Math.round(progress * 100.0) / 100.0, 100.0))
                .deadline(goal.getDeadline())
                .status(goal.getStatus())
                .createdAt(goal.getCreatedAt())
                .updatedAt(goal.getUpdatedAt())
                .build();
    }
}
