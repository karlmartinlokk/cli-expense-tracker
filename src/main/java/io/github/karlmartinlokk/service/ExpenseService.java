package io.github.karlmartinlokk.service;

import java.math.BigDecimal;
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

    public Map<Category, BigDecimal> summary() {
        Map<Category, BigDecimal> total;
        total = storage.getAll().stream()
            .collect(Collectors.groupingBy(
                Expense::category,
                Collectors.reducing(BigDecimal.ZERO, Expense::amount, BigDecimal::add )
            ));
        return total;
    }
}
