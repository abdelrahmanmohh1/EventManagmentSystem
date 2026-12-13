package com.mycompany.eventmanagementsystem;

public class ConsoleUI {

    private final EventManager em; //em for managing data
    private final FileManager fm; //fm for storing and reading data
    private final ConsoleInput io; //for reading user input

    public ConsoleUI(EventManager em, FileManager fm) {
        this.em = em; // this.em is the variable of the class em on the other side is the parameter we reciced from main
        this.fm = fm;      // store the recived objects in variables to be used later in other methods
        this.io = new ConsoleInput(() -> fm.saveAll(em)); //we created a new consoleinput object and assigned it to this.io
        // the lambda expression tells consoleinput to save all project data using file manager when the input is closed which is excuted later when onClose.run()is called
    }

    public void run() {
        ensureDefaultOrganizer();  //calls the method to make sure there is a default organizer the method's implementation is in this file
        while (true) { 
            System.out.println("\n=== Event Management System ===");
            System.out.println("1. Login");                              //user's menu
            System.out.println("2. Sign up as attendee");
            System.out.println("3. Exit");
            int choice = io.readInt("Enter your choice: "); //takes the user's integer input
            try {
                if (choice == 1) {
                    login();
                } else if (choice == 2) {
                    signUp();
                } else if (choice == 3) { 
                    fm.saveAll(em); //saves all current data to the files
                    System.out.println("Goodbye!");        
                    return;
                } else {
                    System.out.println("Invalid choice!");
                }
            } catch (IllegalArgumentException e) {               //try and catch are exception handlers so that the program doesn't crash when provided with an invalid input
                System.out.println("Error: " + e.getMessage());  //catch if any invalid argument is provided and get the error message(linked to validation.js)
                
            }
        }
    }

    private void ensureDefaultOrganizer() {
        for (Person p : em.getPeople()) { //this is a for each loop whih means go through every person stored in the EventManager's people list
                                         // getPeople() is a method in the EventManager class its job is to return the list of all people registered in the system.
            
            if (p instanceof Organizer) { //if an organizer already exists exit the method(return)
                return;
            }
        }
        em.addPerson(new Organizer("ORG1", "Admin", "admin@event.com", "Management")); //if organizer does not exist create object of type oragnizer
        fm.saveAll(em); //saves updated data
        System.out.println("(First run) Default organizer created. Log in with ID: ORG1");
    }

    private void login() {
        Person p = em.findPersonById(io.readLine("Enter your ID: ")); //findPersonById takes the id from the user and looks for it in the people list in eventmanager
        if (p == null) { //if a person with this id is not found display a message and return to main menu
            System.out.println("No user with this ID."); 
            return;
        }
        p.createMenu(em, fm, io).run(); //create the appropriate menu for the person whe logged in then run that menu
                                        //createMenu() is declared in Person.java as an abstract method and the actual implementation is in Attendee.java,Speaker.java and Oraginzer.java
    }                                   //.run() tells the newly created menu to start working
                                        //this line is an example of polymorphism in our project

    private void signUp() {  //signup is available for attendee only
        String id = io.readLine("Choose an ID: "); 
        if (em.findPersonById(id) != null) { //if id is found in people list(of eventmanager) display a message that id already exists and return to main menu
            System.out.println("This ID already exists!");
            return;
        }
        em.addPerson(new Attendee(id, io.readLine("Name: "), io.readLine("Email: "))); //if id does not exist add a new peron with the new id
        fm.saveAll(em); // save the data  added to event manager and saved to files
        System.out.println("Account created. You can now log in with ID " + id); //created a new attendee account
    }
}
