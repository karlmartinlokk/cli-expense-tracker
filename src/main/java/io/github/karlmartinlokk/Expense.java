package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(Category category, String description, BigDecimal amount, LocalDate date) {
}
