package com.portfolio.financetracker.domain.usecase.statistics;

import com.portfolio.financetracker.domain.dto.response.MonthlySummaryResponse;
import com.portfolio.financetracker.domain.dto.response.MonthlySummaryResponse.CategoryExpenseResponse;
import com.portfolio.financetracker.domain.entity.Category;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMonthlySummary implements GetMonthlySummaryUseCase {

    private final TransactionRepository transactionRepository;

    @Override
    public MonthlySummaryResponse execute(User user, int month, int year) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        BigDecimal totalIncome = transactionRepository.sumAmountByUserAndTypeAndDateBetween(
                user, TransactionType.INCOME, start, end);
        BigDecimal totalExpenses = transactionRepository.sumAmountByUserAndTypeAndDateBetween(
                user, TransactionType.EXPENSE, start, end);

        List<Object[]> rows = transactionRepository.sumByCategory(user, TransactionType.EXPENSE, start, end);

        List<CategoryExpenseResponse> byCategory = rows.stream()
                .map(row -> {
                    Category cat = (Category) row[0];
                    BigDecimal total = (BigDecimal) row[1];
                    double percentage = totalExpenses.compareTo(BigDecimal.ZERO) == 0 ? 0
                            : total.divide(totalExpenses, 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100)).doubleValue();

                    return CategoryExpenseResponse.builder()
                            .categoryName(cat != null ? cat.getName() : "Sin categoría")
                            .categoryColor(cat != null ? cat.getColor() : null)
                            .total(total)
                            .percentage(Math.round(percentage * 100.0) / 100.0)
                            .build();
                })
                .toList();

        return MonthlySummaryResponse.builder()
                .month(month)
                .year(year)
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .balance(totalIncome.subtract(totalExpenses))
                .expensesByCategory(byCategory)
                .build();
    }
}
