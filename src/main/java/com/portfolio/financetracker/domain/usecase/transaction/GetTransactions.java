package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.response.PageResponse;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.Transaction;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class GetTransactions implements GetTransactionsUseCase {

    private final TransactionRepository transactionRepository;

    @Override
    public PageResponse<TransactionResponse> execute(User user, TransactionType type,
                                                     LocalDate startDate, LocalDate endDate,
                                                     int page, int size) {
        var pageable = PageRequest.of(page, size);
        Page<Transaction> result;

        if (startDate != null && endDate != null) {
            result = transactionRepository.findByUserAndDateBetween(user, startDate, endDate, pageable);
        } else if (type != null) {
            result = transactionRepository.findByUserAndType(user, type, pageable);
        } else {
            result = transactionRepository.findByUser(user, pageable);
        }

        return PageResponse.<TransactionResponse>builder()
                .content(result.getContent().stream().map(TransactionMapper::toResponse).toList())
                .page(result.getNumber())
                .size(result.getSize())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .last(result.isLast())
                .build();
    }
}
