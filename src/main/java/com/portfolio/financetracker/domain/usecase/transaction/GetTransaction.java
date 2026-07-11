package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import com.portfolio.financetracker.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetTransaction implements GetTransactionUseCase {

    private final TransactionRepository transactionRepository;

    @Override
    public TransactionResponse execute(Long id, User user) {
        return transactionRepository.findByIdAndUser(id, user)
                .map(TransactionMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada con id: " + id));
    }
}
