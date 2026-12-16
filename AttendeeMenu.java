package com.mycompany.eventmanagementsystem;

public class AttendeeMenu extends RoleMenu {

    public AttendeeMenu(Attendee me, EventManager em, FileManager fm, ConsoleInput io) {
        super(me, em, fm, io);
    }
// returns the options that will be displayed to the attendee
    @Override
    protected String[] options() {
        return new String[] {
            "Browse events and sessions",
            "Register for a session",
            "View my schedule",
            "View available sessions of an event",
            "Search sessions (title or speaker)",
            "Logout"
        };
    }
 // executes the operation selected by the attendee.
    @Override
    protected void handle(int choice) {
        switch (choice) {
            case 1: em.listEventsAndSessions(); break;
            case 2: registerFlow(user.getId()); break;
            case 3: em.printPersonalSchedule(user.getId()); break;
            case 4: em.printAvailableSessionsForEvent(io.readLine("Event ID: ")); break;
            case 5: em.printSessionSearch(io.readLine("Keyword: ")); break;
            default: System.out.println("Invalid choice!");
        }
    }
}
