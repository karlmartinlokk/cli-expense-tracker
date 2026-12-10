package io.github.karlmartinlokk;

import java.util.ArrayList;
import java.util.List;

public class Storage {
    private List<String> storage = new ArrayList<>();

    public void addExpense(String expense) {
        storage.add(expense);
    }

    public List<String> getAll() {
        return List.copyOf(storage);
    }
}
