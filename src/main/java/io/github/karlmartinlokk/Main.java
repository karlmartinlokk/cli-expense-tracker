package io.github.karlmartinlokk;

public class Main {
    public static void main(String[] args) {

        Storage storage = new Storage();
        storage.addExpense("coffee 3.50");
        storage.addExpense("milk 1.20");

        String intro = "Welcome to your CLI expenses tracker!";
        System.out.println("\n" + intro + "\n");
        
        System.out.println("Current expenses:");
        System.out.println(storage.getAll());
    }
}