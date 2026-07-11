package com.portfolio.financetracker.domain.usecase.goal;

import com.portfolio.financetracker.domain.dto.response.GoalResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetGoals implements GetGoalsUseCase {

    private final GoalRepository goalRepository;

    @Override
    public List<GoalResponse> execute(User user) {
        return goalRepository.findByUser(user).stream()
                .map(GoalMapper::toResponse)
                .toList();
    }
}
