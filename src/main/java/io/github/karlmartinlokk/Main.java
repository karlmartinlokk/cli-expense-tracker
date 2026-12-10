package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Storage storage = new Storage();
        storage.addExpense(new Expense(Category.FOOD, "coffee", new BigDecimal("3.50"), LocalDate.now()));
        storage.addExpense(new Expense(Category.HOUSING, "rent", new BigDecimal("600"), LocalDate.now()));

        String intro = "Welcome to your CLI expenses tracker!";
        System.out.println("\n"+ "\033[1;32m" + intro + "\033[0m" + "\n");
        
        System.out.println("\033[1;33m" + "Current expenses:" + "\033[0m");
        for (Expense expense : storage.getAll()) {
            System.out.printf("%-14s %-12s %10.2f   %-10s %n", expense.category(), expense.description(), expense.amount(), expense.date());
        }
    }
}