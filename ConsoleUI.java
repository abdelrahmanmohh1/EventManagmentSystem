package com.mycompany.eventmanagementsystem;

public class ConsoleUI {

    private final EventManager em;
    private final FileManager fm;
    private final ConsoleInput io;

    public ConsoleUI(EventManager em, FileManager fm) {
        this.em = em;
        this.fm = fm;
        this.io = new ConsoleInput(() -> fm.saveAll(em));
    }

    public void run() {
        ensureDefaultOrganizer();
        while (true) {
            System.out.println("\n=== Event Management System ===");
            System.out.println("1. Login");
            System.out.println("2. Sign up as attendee");
            System.out.println("3. Exit");
            int choice = io.readInt("Enter your choice: ");
            try {
                if (choice == 1) {
                    login();
                } else if (choice == 2) {
                    signUp();
                } else if (choice == 3) {
                    fm.saveAll(em);
                    System.out.println("Goodbye!");
                    return;
                } else {
                    System.out.println("Invalid choice!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void ensureDefaultOrganizer() {
        for (Person p : em.getPeople()) {
            if (p instanceof Organizer) {
                return;
            }
        }
        em.addPerson(new Organizer("ORG1", "Admin", "admin@event.com", "Management"));
        fm.saveAll(em);
        System.out.println("(First run) Default organizer created. Log in with ID: ORG1");
    }

    private void login() {
        Person p = em.findPersonById(io.readLine("Enter your ID: "));
        if (p == null) {
            System.out.println("No user with this ID.");
            return;
        }
        p.createMenu(em, fm, io).run();
    }

    private void signUp() {
        String id = io.readLine("Choose an ID: ");
        if (em.findPersonById(id) != null) {
            System.out.println("This ID already exists!");
            return;
        }
        em.addPerson(new Attendee(id, io.readLine("Name: "), io.readLine("Email: ")));
        fm.saveAll(em);
        System.out.println("Account created. You can now log in with ID " + id);
    }
}
