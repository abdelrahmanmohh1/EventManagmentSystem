package com.mycompany.eventmanagementsystem;

import java.util.Scanner;

public class ConsoleInput {

    private final Scanner in = new Scanner(System.in);
    private final Runnable onClose;

    public ConsoleInput(Runnable onClose) {
        this.onClose = onClose;
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) {
            onClose.run();
            System.out.println("\nInput closed. Data saved. Goodbye!");
            System.exit(0);
        }
        return in.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
