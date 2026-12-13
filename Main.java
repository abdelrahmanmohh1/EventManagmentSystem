package com.mycompany.eventmanagementsystem; // we used a package to organize all the classes belonging to our Event Management System

public class Main {
    public static void main(String[] args) {
        FileManager fm = new FileManager();    
        EventManager em = new EventManager();
        fm.loadAll(em); // when the program runs it reads saved data from files and returns them to the program

        if (args.length > 0 && args[0].equalsIgnoreCase("gui")) {   // check if the user passed a command-line argument when running the program
            EventGui.show(em, fm);    // if the argument is "gui" the program opens the graphical interface (GUI).
        } else {
            new ConsoleUI(em, fm).run();   // else the program opens the console interface (ConsoleUI)
        }
    }
}
