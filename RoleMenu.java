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
        int logout = options().length;
        while (true) {
            System.out.println("\n--- " + user.getRole() + " MENU (" + user.getName() + ") ---");
            String[] opts = options();
            for (int i = 0; i < opts.length; i++) {
                System.out.println((i + 1) + ". " + opts[i]);
            }
            int choice = io.readInt("Choice: ");
            if (choice == logout) {
                return;
            }
            if (choice < 1 || choice > logout) {
                System.out.println("Invalid choice!");
                continue;
            }
            try {
                handle(choice);
                fm.saveAll(em);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    protected void registerFlow(String attendeeId) {
        String sessionId = io.readLine("Session ID: ");
        String regId = em.nextRegistrationId();
        String error = em.tryRegister(regId, attendeeId, sessionId);
        System.out.println(error == null ? "Registration successful! (ID: " + regId + ")" : error);
    }

    protected void searchPerson(Class<? extends Person> type, String label) {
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
