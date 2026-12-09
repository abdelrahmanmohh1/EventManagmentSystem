/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
import java.util.ArrayList;

public class EventManager {
    private ArrayList<Event> events;
    private ArrayList<Person> people;
    private ArrayList<Registration> registrations;

    public EventManager() {
        this.events = new ArrayList<>();
        this.people = new ArrayList<>();
        this.registrations = new ArrayList<>();
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    public ArrayList<Person> getPeople() {
        return people;
    }

    public ArrayList<Registration> getRegistrations() {
        return registrations;
    }

    public void addEvent(Event event) {
        if (event != null && findEventById(event.getEventId()) == null) {
            events.add(event);
        }
    }

    public void addPerson(Person person) {
        if (person != null && findPersonById(person.getId()) == null) {
            people.add(person);
        }
    }

    public void addRegistration(Registration registration) {
        if (registration != null) {
            registrations.add(registration);
        }
    }

    public boolean addSessionToEvent(String eventId, Session session) {
        Event event = findEventById(eventId);
        if (event == null || session == null) {
            return false;
        }
       return event.addSession(session);
        
    }

    public boolean registerAttendee(String registrationId, String attendeeId, String sessionId) {
        Person person = findPersonById(attendeeId);
        for (Registration reg : registrations) {
    if (reg.getRegistrationId().equals(registrationId)) {
        System.out.println("Registration ID already exists!");
        return false;
    }
}
        if (!(person instanceof Attendee)) {
            System.out.println("Attendee not found.");
            return false;
        }

        Session session = findSessionById(sessionId);
        if (session == null) {
            System.out.println("Session not found.");
            return false;
        }

        if (isAlreadyRegistered(attendeeId, sessionId)) {
            System.out.println("Attendee is already registered for this session.");
            return false;
        }

        int currentCount = getRegisteredCount(sessionId);
        if (currentCount >= session.getCapacity()) {
            System.out.println("Session is full.");
            return false;
        }

        Registration registration = new Registration(
    registrationId,
    attendeeId,
    sessionId
);

registrations.add(registration);
session.addRegistration(registration);

return true;
    }

    public void listEvents() {
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        for (Event event : events) {
            System.out.println(event);
        }
    }

    public void listSessionsForEvent(String eventId) {
        Event event = findEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }
        if (event.getSessions().isEmpty()) {
            System.out.println("No sessions in this event.");
            return;
        }
        for (Session session : event.getSessions()) {
            System.out.println(session);
        }
    }
    public void listAllSessions() {
      boolean found = false;

    for (Event event : events) {
        for (Session session : event.getSessions()) {
            System.out.println(session);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No sessions found.");
    }
}
    public void listAttendees() {
        boolean found = false;
        for (Person person : people) {
            if (person instanceof Attendee) {
                System.out.println(person);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No attendees found.");
        }
    }

    public void listAttendeesInSession(String sessionId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            System.out.println("Session not found.");
            return;
        }

        System.out.println("Attendees in " + session.getTitle() + " (ID: " + session.getSessionId() + "):");
        boolean found = false;

        for (Registration reg : registrations) {
            if (reg.getSessionId() != null && reg.getSessionId().equals(sessionId)) {
                Person person = findPersonById(reg.getAttendeeId());
                if (person != null) {
                    System.out.println("- " + person.getName() + " (ID: " + person.getId() + ")");
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No attendees registered for this session.");
        }
    }

    public void printPersonalSchedule(String attendeeId) {
        Person person = findPersonById(attendeeId);
        if (!(person instanceof Attendee)) {
            System.out.println("Attendee not found.");
            return;
        }

        System.out.println("Schedule for " + person.getName() + " (ID: " + attendeeId + "):");
        boolean foundAny = false;

        for (Registration reg : registrations) {
            if (reg.getAttendeeId() != null && reg.getAttendeeId().equals(attendeeId)) {
                for (Event event : events) {
                    for (Session session : event.getSessions()) {
                        if (session.getSessionId() != null && session.getSessionId().equals(reg.getSessionId())) {
                            System.out.println("- [" + event.getName() + "] "
                                    + session.getTitle()
                                    + " | Time: " + session.getTimeSlot());
                            foundAny = true;
                        }
                    }
                }
            }
        }

        if (!foundAny) {
            System.out.println("No sessions registered.");
        }
    }

    public void printFullSessionsReport() {
        System.out.println("=== Full Sessions Report ===");
        boolean anyFull = false;

        for (Event event : events) {
            for (Session session : event.getSessions()) {
                int count = getRegisteredCount(session.getSessionId());
                if (count >= session.getCapacity()) {
                    System.out.println("Event: " + event.getName()
                            + " | Session: " + session.getTitle()
                            + " (" + count + "/" + session.getCapacity() + ")");
                    anyFull = true;
                }
            }
        }

        if (!anyFull) {
            System.out.println("No full sessions.");
        }
    }

    public void printAvailableSessionsForEvent(String eventId) {
        Event event = findEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }

        System.out.println("=== Available Sessions for " + event.getName() + " ===");
        boolean anyAvailable = false;

        for (Session session : event.getSessions()) {
            int count = getRegisteredCount(session.getSessionId());
            if (count < session.getCapacity()) {
                int spotsLeft = session.getCapacity() - count;
                System.out.println("- " + session.getTitle()
                        + " (" + spotsLeft + " spot(s) left, Time: " + session.getTimeSlot() + ")");
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("No available sessions in this event.");
        }
    }

    public Event findEventById(String eventId) {
        if (eventId == null) {
            return null;
        }
        for (Event event : events) {
            if (eventId.equals(event.getEventId())) {
                return event;
            }
        }
        return null;
    }
    public Event findEventByName(String eventName) {
    if (eventName == null) {
        return null;
    }

    for (Event event : events) {
        if (eventName.equalsIgnoreCase(event.getName())) {
            return event;
        }
    }

    return null;
}

    public Person findPersonById(String personId) {
        if (personId == null) {
            return null;
        }
        for (Person person : people) {
            if (personId.equals(person.getId())) {
                return person;
            }
        }
        return null;
    }
public Person findAttendeeByName(String attendeeName) {
    if (attendeeName == null) {
        return null;
    }

    for (Person person : people) {
        if (person instanceof Attendee &&
            attendeeName.equalsIgnoreCase(person.getName())) {
            return person;
        }
    }

    return null;
}
    public Session findSessionById(String sessionId) {
        if (sessionId == null) {
            return null;
        }
        for (Event event : events) {
            for (Session session : event.getSessions()) {
                if (sessionId.equals(session.getSessionId())) {
                    return session;
                }
            }
        }
        return null;
    }

    public int getRegisteredCount(String sessionId) {
        int count = 0;
        for (Registration reg : registrations) {
            if (reg.getSessionId() != null && reg.getSessionId().equals(sessionId)) {
                count++;
            }
        }
        return count;
    }

    private boolean isAlreadyRegistered(String attendeeId, String sessionId) {
        for (Registration reg : registrations) {
            if (reg.getAttendeeId() != null && reg.getAttendeeId().equals(attendeeId)
                    && reg.getSessionId() != null && reg.getSessionId().equals(sessionId)) {
                return true;
            }
        }
        return false;
    }
}
