package io.github.karlmartinlokk;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Storage {
    Path filePath = Path.of("expenses.json");
    ObjectMapper mapper = new ObjectMapper();
    private List<Expense> storage = new ArrayList<>();

    public Storage() {
        if (Files.exists(filePath)) {
            storage = mapper.readValue(filePath, new TypeReference<List<Expense>>() {});
        }
    }

    public void addExpense(Expense expense) {
        storage.add(expense);
        mapper.writeValue(filePath, storage);
    }

    public List<Expense> getAll() {
        return List.copyOf(storage);
    }
}
