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
        if (!in.hasNextLine()) { //if there is no more input available excute the code inside the curly brackets
            onClose.run();//execute the instruction stored inside onClose in our project this means saving all the input data into the files
            System.out.println("\nInput closed. Data saved. Goodbye!");
            System.exit(0); //tells java to stop the application 0 means the program excuted normally without any errors
        }
        return in.nextLine().trim(); //reads the entire line entered by the user trim() removes uneccessary spaces from the begining and end
    }                                //return Sends the resulting String back to whichever method called readLine()

    public int readInt(String prompt) {
        while (true) {  // keep asking the user for input until a valid integer is entered
            try {
                return Integer.parseInt(readLine(prompt)); //parseInt() turns string input and converts it into int and return it
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number."); // if the input cannot be converted into an integer display and error message and ask the user again
            }
        }
    }
}
