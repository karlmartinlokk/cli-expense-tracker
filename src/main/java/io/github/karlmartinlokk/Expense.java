package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(int id, Category category, String description, BigDecimal amount, LocalDate date) {
}
