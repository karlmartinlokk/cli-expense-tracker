package io.github.karlmartinlokk.service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;

import io.github.karlmartinlokk.Storage;
import io.github.karlmartinlokk.Category;
import io.github.karlmartinlokk.Expense;


public class ExpenseService {
    private final Storage storage;

    public ExpenseService(Storage storage) {
        this.storage = storage;
    }

    public Map<Category, BigDecimal> summary(YearMonth yearMonth) {
        Map<Category, BigDecimal> total;
        total = storage.getAll().stream()
            .filter(e -> yearMonth == null || YearMonth.from(e.date()).equals(yearMonth))
            .collect(Collectors.groupingBy(
                Expense::category,
                Collectors.reducing(BigDecimal.ZERO, Expense::amount, BigDecimal::add )
            ));
        return total;
    }
}
