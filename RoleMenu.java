package com.mycompany.eventmanagementsystem;

public abstract class RoleMenu {

    protected final Person user;
    protected final EventManager em; // we used protected not private so that the subclasses that inherit from this class can access these attributes directly
    protected final FileManager fm;
    protected final ConsoleInput io;

    protected RoleMenu(Person user, EventManager em, FileManager fm, ConsoleInput io) {
        this.user = user;
        this.em = em;
        this.fm = fm;
        this.io = io;
    }

    protected abstract String[] options();    //an abstract method meaning that each menu should handle the options shown to the user

    protected abstract void handle(int choice); //an abstract method of what will happen when the user picks a certain choice

    public final void run() {
        int logout = options().length; //we consider log out to be the last option
        while (true) { //infinite loop until user logs out
            System.out.println("\n--- " + user.getRole() + " MENU (" + user.getName() + ") ---");
            String[] opts = options(); //gives us the menu of the current child class infinte amount of times until user logs out
            for (int i = 0; i < opts.length; i++) { //displays the options with numbers
                System.out.println((i + 1) + ". " + opts[i]); 
            }
            int choice = io.readInt("Choice: "); //console input reads the choice of user
            if (choice == logout) { //exits role menu and return back to main menu
                return;
            }
            if (choice < 1 || choice > logout) { //if the user chooses a wrong number 
                System.out.println("Invalid choice!");
                continue; //displays the rolemenu again
            }
            try {
                handle(choice); // handles the choice operations
                fm.saveAll(em); //saves data
            } catch (IllegalArgumentException e) { //catch illegal argument to catch any errors and display an error message
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    protected void registerFlow(String attendeeId) { //this registeration method is shared among the menus
        String sessionId = io.readLine("Session ID: ");
        String regId = em.nextRegistrationId();
        String error = em.tryRegister(regId, attendeeId, sessionId);
        System.out.println(error == null ? "Registration successful! (ID: " + regId + ")" : error);
    }

    protected void searchPerson(Class<? extends Person> type, String label) { //allows us to search for a person by id and name
        System.out.println("1. Search by ID\n2. Search by name");
        int c = io.readInt("Choice: ");
        Person found = null;
        if (c == 1) {
            Person p = em.findPersonById(io.readLine(label + " ID: "));
            if (type.isInstance(p)) {
                found = p;
            }
        } else if (c == 2) {
            found = em.findPersonByName(io.readLine(label + " name: "), type);
        } else {
            System.out.println("Invalid choice!");
            return;
        }
        System.out.println(found != null ? found.toString() : label + " not found.");
    }
}
