package com.mycompany.eventmanagementsystem;

import java.util.List;
//organizer menu inherits from rolemenu
public class OrganizerMenu extends RoleMenu {

    public OrganizerMenu(Organizer me, EventManager em, FileManager fm, ConsoleInput io) {
        super(me, em, fm, io);
    }
 // returns the options that will be displayed in the organizer menu
    @Override
    protected String[] options() {
        return new String[] {
            "Create event",
            "Add session to event",
            "List events and sessions",
            "Search event",
            "Add attendee",
            "List / search attendees",
            "Add speaker",
            "List / search speakers",
            "Register an attendee to a session",
            "Registrations summary per session",
            "Reports",
            "Logout"
        };
    }
// handles the organizer's selected menu option
     // each case calls a method to perform the selected operation
    @Override
    protected void handle(int choice) {
        switch (choice) {
            case 1:  createEvent(); break;
            case 2:  addSession(); break;
            case 3:  em.listEventsAndSessions(); break;
            case 4:  searchEvent(); break;
            case 5:  addAttendee(); break;
            case 6:  listOrSearch(Attendee.class, "Attendee"); break;
            case 7:  addSpeaker(); break;
            case 8:  listOrSearch(Speaker.class, "Speaker"); break;
            case 9:  registerFlow(io.readLine("Attendee ID: ")); break;
            case 10: em.printRegistrationsSummary(); break;
            case 11: reportsMenu(); break;
            default: System.out.println("Invalid choice!");
        }
    }
// Create an Event object and add it to EventManager.
    private void createEvent() {
        String id = io.readLine("Event ID: ");
        if (em.findEventById(id) != null) {  // checks whether another event already uses this id
            System.out.println("Event ID already exists!");
            return;
        }

        em.addEvent(new Event(id, io.readLine("Event name: "),
                io.readLine("Event date (e.g. 2026-05-10): "), io.readLine("Event location (venue): ")));
        System.out.println("Event added successfully!");
    }

    private void addSession() { // collects session information and adds the session to an existing event
        String eventId = io.readLine("Event ID: ");
        String sessionId = io.readLine("Session ID: ");
        String title = io.readLine("Session title: ");
        String speakerId = io.readLine("Speaker ID: ");
        String slot = io.readLine("Time slot (HH:MM-HH:MM, e.g. 10:00-11:00): ");
        if (!slot.matches("\\d{2}:\\d{2}-\\d{2}:\\d{2}")) {
            System.out.println("Bad time format. Use HH:MM-HH:MM.");
            return;
        }
        int capacity = io.readInt("Capacity: ");
        Session session = new Session(sessionId, title, speakerId, slot, capacity);
        String error = em.tryAddSession(eventId, session);
        System.out.println(error == null ? "Session added successfully!" : error);
    }
 // allows the organizer to search for an event using its id or name.
    private void searchEvent() {
        System.out.println("1. Search by ID\n2. Search by name");
        int c = io.readInt("Choice: ");
        Event found;
        if (c == 1) {
            found = em.findEventById(io.readLine("Event ID: "));
        } else if (c == 2) {
            found = em.findEventByName(io.readLine("Event name: "));
        } else {
            System.out.println("Invalid choice!");
            return;
        }
        System.out.println(found != null ? found.toString() : "Event not found.");
    }
 // creates a new attendee and adds them to the system
    private void addAttendee() {
        String id = io.readLine("Attendee ID: ");
        if (em.findPersonById(id) != null) {
            System.out.println("This ID already exists!");
            return;
        }
        em.addPerson(new Attendee(id, io.readLine("Attendee name: "), io.readLine("Attendee email: ")));
        System.out.println("Attendee added successfully! They can log in with ID " + id);
    }
 // creates a new Speaker and adds them to the system
    private void addSpeaker() {
        String id = io.readLine("Speaker ID: ");
        if (em.findPersonById(id) != null) {
            System.out.println("This ID already exists!");
            return;
        }
        em.addPerson(new Speaker(id, io.readLine("Speaker name: "), io.readLine("Speaker email: "),
                io.readLine("Speaker bio: "), io.readLine("Speaker affiliation: ")));
        System.out.println("Speaker added successfully!");
    }
// allows the organizer to either list all people of a specific type or search for one
    private void listOrSearch(Class<? extends Person> type, String label) {
        System.out.println("1. List all\n2. Search");
        int c = io.readInt("Choice: ");
        if (c == 1) {
            if (type == Attendee.class) em.listAttendees(); else em.listSpeakers();
        } else if (c == 2) {
            searchPerson(type, label);
        } else {
            System.out.println("Invalid choice!");
        }
    }
// displays the different reports available to the organizer
    private void reportsMenu() {
        System.out.println("1. Full sessions\n2. Available sessions of an event\n"
                + "3. Most popular sessions of an event\n4. Speaker's sessions with attendee counts\n"
                + "5. Totals across all events");
        switch (io.readInt("Choice: ")) {
            case 1: em.printFullSessionsReport(); break;
            case 2: em.printAvailableSessionsForEvent(io.readLine("Event ID: ")); break;
            case 3:
                int rank = 1;
                List<Session> sorted = em.getSessionsByPopularity(io.readLine("Event ID: "));
                if (sorted.isEmpty()) System.out.println("No sessions (or event not found).");
                for (Session s : sorted) {
                    System.out.println(rank++ + ". " + s.getTitle() + " - " + s.getRegisteredCount() + " attendee(s)");
                }
                break;
            case 4:
                List<Session> list = em.getSessionsOfSpeaker(io.readLine("Speaker ID: "));
                if (list.isEmpty()) System.out.println("No sessions for this speaker.");
                for (Session s : list) {
                    System.out.println("- " + s.getTitle() + " : " + s.getRegisteredCount() + " attendee(s)");
                }
                break;
            case 5:
                System.out.println("Total registrations: " + em.getRegistrations().size());
                System.out.println("Different attendees registered: " + em.getTotalAttendeesAcrossEvents());
                break;
            default: System.out.println("Invalid choice!");
        }
    }
}
