package com.mycompany.eventmanagementsystem;

import java.util.Scanner;

public class ConsoleInput {

    private final Scanner in = new Scanner(System.in); // we created a scanner object
    private final Runnable onClose; //runnable is a built in java functional interface that represents an action that can be executed later we use it to store a callback that saves all project data when the input is closed

    public ConsoleInput(Runnable onClose) { //constructor 
        this.onClose = onClose;
    }

    public String readLine(String prompt) { //ConsoleUI calls readLine() It passes Enter your ID as an argument Inside readLine()the parameter prompt receives that text
        System.out.print(prompt); // display the prompt (the question or message) on the screen for ex Enter your ID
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
