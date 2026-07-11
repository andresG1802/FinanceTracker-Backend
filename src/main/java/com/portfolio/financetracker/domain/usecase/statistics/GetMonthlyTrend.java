package com.portfolio.financetracker.domain.usecase.statistics;

import com.portfolio.financetracker.domain.dto.response.MonthlyTrendResponse;
import com.portfolio.financetracker.domain.dto.response.MonthlyTrendResponse.TrendPoint;
import com.portfolio.financetracker.domain.entity.User;
import com.portfolio.financetracker.domain.entity.enums.TransactionType;
import com.portfolio.financetracker.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GetMonthlyTrend implements GetMonthlyTrendUseCase {

    private final TransactionRepository transactionRepository;

    @Override
    public MonthlyTrendResponse execute(User user, int months) {
        LocalDate since = LocalDate.now().minusMonths(months).withDayOfMonth(1);
        List<Object[]> rows = transactionRepository.monthlyTrend(user, since);

        Map<String, TrendPoint.TrendPointBuilder> map = new HashMap<>();

        for (Object[] row : rows) {
            int year = ((Number) row[0]).intValue();
            int month = ((Number) row[1]).intValue();
            TransactionType type = TransactionType.valueOf(row[2].toString());
            BigDecimal amount = (BigDecimal) row[3];
            String key = year + "-" + month;

            TrendPoint.TrendPointBuilder builder = map.computeIfAbsent(key,
                    k -> TrendPoint.builder().year(year).month(month)
                            .income(BigDecimal.ZERO).expenses(BigDecimal.ZERO));

            if (type == TransactionType.INCOME) {
                builder.income(amount);
            } else {
                builder.expenses(amount);
            }
        }

        List<TrendPoint> trend = new ArrayList<>();
        for (int i = months; i >= 0; i--) {
            LocalDate d = LocalDate.now().minusMonths(i);
            String key = d.getYear() + "-" + d.getMonthValue();
            TrendPoint.TrendPointBuilder builder = map.getOrDefault(key,
                    TrendPoint.builder().year(d.getYear()).month(d.getMonthValue())
                            .income(BigDecimal.ZERO).expenses(BigDecimal.ZERO));
            TrendPoint point = builder.build();
            point = TrendPoint.builder()
                    .year(point.getYear()).month(point.getMonth())
                    .income(point.getIncome()).expenses(point.getExpenses())
                    .balance(point.getIncome().subtract(point.getExpenses()))
                    .build();
            trend.add(point);
        }

        return MonthlyTrendResponse.builder().trend(trend).build();
    }
}
