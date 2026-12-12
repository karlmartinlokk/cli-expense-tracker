package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Storage storage = new Storage();
        storage.addExpense(new Expense(Category.FOOD, "coffee", new BigDecimal("3.50"), LocalDate.now()));
        storage.addExpense(new Expense(Category.HOUSING, "rent", new BigDecimal("600"), LocalDate.now()));

        String intro = "Welcome to your CLI expenses tracker!";
        System.out.println("\n"+ "\033[1;32m" + intro + "\033[0m" + "\n");

        System.out.println("\033[1;33m" + "Current expenses:" + "\033[0m");
        printExpenses(storage);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                System.out.print("> ");

                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine().trim();
                String[] parts = input.split("\\s+", 2);
                String cmd = parts[0];
                String params = (parts.length > 1) ? parts[1] : null;

                switch (cmd) {
                    case "" -> {System.out.println();}
                    case "?", "help", "info" -> listCommands();
                    case "quit", "q" -> running = false;
                    case "list" -> printExpenses(storage);
                    case "add" -> newExpense(storage, params);
                    default -> System.out.println("Unknown command, type '?' for help\n");
                }
            }
        }
    }

    private static void printExpenses(Storage storage) {
        System.out.printf("\033[1m%-14s %24s %10s   %10s %n\033[0m", "CATEGORY", "DESCRIPTION", "AMOUNT", "DATE");
        for (Expense expense : storage.getAll()) {
            String description = (expense.description().length() > 24) ? expense.description().substring(0, 21) + "..." : expense.description();
            System.out.printf("%-14s %24s %10.2f   %-10s %n", expense.category(), description, expense.amount(), expense.date());
        }
        System.out.println();
    }

    private static void newExpense(Storage storage, String params) {
        // TODO: add error handling
        if (params == null || params.split("\\s+").length < 3) {
            System.out.println("please enter proper format: 'add {CATEGORY} {description} {amount}'");
            return;
        }
        String[] values = params.split("\\s+");
        Category category;
        try {
            category = Category.valueOf(values[0].toUpperCase());
        } catch (IllegalArgumentException err) {
            System.out.print("\u001B[31mError: \u001B[0m");
            System.out.println("Category must be one of the following: \nFOOD \nHOUSING \nENTERTAINMENT \nSUBSCRIPTION \nHEALTH \nTRANSPORTATION \nSHOPPING \nDEBT \nOTHER");
            return;
        }
        String description = String.join(" ", Arrays.copyOfRange(values, 1, values.length-1));
        BigDecimal amount;
        try {
            amount = new BigDecimal(values[values.length-1]);
            if (amount.signum() == -1) {System.out.println("Expense amount must not be negative."); return;}
        } catch (NumberFormatException err) {
            System.out.println("Please enter a valid number for expense amount.");
            return;
        }

        storage.addExpense(new Expense(category, description, amount, LocalDate.now()));
        System.out.printf("Expense '%s' added!%n", description);
    }

    private static void listCommands() {
        System.out.println();
        System.out.println("'list' - show all expenses");
        System.out.println("'add' - add an expense to table");
        System.out.println("'delete' - delete an expense from table");
        System.out.println();
        System.out.println("'quit', 'q' - exit program");
        System.out.println("'?', 'help', 'info' - list commands");
        System.out.println();
    }
}