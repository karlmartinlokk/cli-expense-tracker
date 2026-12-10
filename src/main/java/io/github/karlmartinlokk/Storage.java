package io.github.karlmartinlokk;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private List<Expense> storage = new ArrayList<>();

    public void addExpense(Expense expense) {
        storage.add(expense);
    }

    public List<Expense> getAll() {
        return List.copyOf(storage);
    }
}
