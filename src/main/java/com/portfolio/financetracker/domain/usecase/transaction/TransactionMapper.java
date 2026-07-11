package com.portfolio.financetracker.domain.usecase.transaction;

import com.portfolio.financetracker.domain.dto.response.AccountResponse;
import com.portfolio.financetracker.domain.dto.response.CategoryResponse;
import com.portfolio.financetracker.domain.dto.response.TransactionResponse;
import com.portfolio.financetracker.domain.entity.Account;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.Transaction;

public class TransactionMapper {

    private TransactionMapper() {}

    public static TransactionResponse toResponse(Transaction t) {
        return TransactionResponse.builder()
                .id(t.getId())
                .amount(t.getAmount())
                .description(t.getDescription())
                .date(t.getDate())
                .type(t.getType())
                .category(t.getCategory() != null ? toCategoryResponse(t.getCategory()) : null)
                .account(t.getAccount() != null ? toAccountResponse(t.getAccount()) : null)
                .createdAt(t.getCreatedAt())
                .build();
    }

    private static CategoryResponse toCategoryResponse(Category c) {
        return CategoryResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .type(c.getType())
                .color(c.getColor())
                .icon(c.getIcon())
                .createdAt(c.getCreatedAt())
                .build();
    }

    private static AccountResponse toAccountResponse(Account a) {
        return AccountResponse.builder()
                .id(a.getId())
                .name(a.getName())
                .type(a.getType())
                .balance(a.getBalance())
                .currency(a.getCurrency())
                .description(a.getDescription())
                .createdAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())
                .build();
    }
}
