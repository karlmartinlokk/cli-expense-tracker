package io.github.karlmartinlokk;

import java.math.BigDecimal;
import java.time.LocalDate;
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

                switch (input) {
                    case "?", "help", "info" -> listCommands();
                    case "quit", "q" -> running = false;
                    case "list" -> printExpenses(storage);
                    default -> System.out.println("Unknown command, type '?' for help");
                }
            }
        }
    }

    private static void printExpenses(Storage storage) {
        for (Expense expense : storage.getAll()) {
            System.out.printf("%-14s %-12s %10.2f   %-10s %n", expense.category(), expense.description(), expense.amount(), expense.date());
        }
        System.out.println();
    }

    private static void listCommands() {
        System.out.println();
        System.out.println("'list' - lists the current expenses table");
        System.out.println("'add' - add an expense to table");
        System.out.println("'delete' - delete an expense from table");
        System.out.println("'quit', 'q' - exits program");
        System.out.println();
    }
}