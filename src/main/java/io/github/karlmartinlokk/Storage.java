package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Storage {
    private Path filePath = Path.of("expenses.json");
    private ObjectMapper mapper = new ObjectMapper();
    private List<Expense> storage = new ArrayList<>();
    private int nextId = 1;

    public Storage() {
        if (Files.exists(filePath)) {
            storage = mapper.readValue(filePath, new TypeReference<List<Expense>>() {});
            nextId = storage.stream()
                .mapToInt(Expense::id)
                .max()
                .orElse(0) 
                + 1;
        }

    }

    public void addExpense(Category category, String description, BigDecimal amount, LocalDate date) {
        storage.add(new Expense(nextId, category, description, amount, date));
        mapper.writeValue(filePath, storage);
        nextId++;
    }

    public boolean delExpense(int id) {
        boolean success = storage.removeIf(e -> e.id() == id);
        if (success) mapper.writeValue(filePath, storage);
        return success;
    }

    public List<Expense> getAll() {
        return List.copyOf(storage);
    }
}
