package com.mycompany.eventmanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EventManager {
    private final ArrayList<Event> events = new ArrayList<>();
    private final ArrayList<Person> people = new ArrayList<>();
    private final ArrayList<Registration> registrations = new ArrayList<>();

    public List<Event> getEvents() { return Collections.unmodifiableList(events); }
    public List<Person> getPeople() { return Collections.unmodifiableList(people); }
    public List<Registration> getRegistrations() { return Collections.unmodifiableList(registrations); }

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

    public boolean addSessionToEvent(String eventId, Session session) {
        Event event = findEventById(eventId);
        if (event == null || session == null || findSessionById(session.getSessionId()) != null) {
            return false;
        }
        return event.addSession(session);
    }

    public boolean addRegistration(Registration registration) {
        if (registration == null) return false;
        Session session = findSessionById(registration.getSessionId());
        if (session == null || !(findPersonById(registration.getAttendeeId()) instanceof Attendee)) {
            return false;
        }
        registrations.add(registration);
        session.addRegistration(registration);
        return true;
    }

    // validates ID uniqueness, attendee/session existence, capacity, and time clashes.
    // returns null if valid, or an error message explaining why registration failed.
    public String tryRegister(String registrationId, String attendeeId, String sessionId) {
        for (Registration r : registrations) {
            if (r.getRegistrationId().equalsIgnoreCase(registrationId)) {
                return "Registration ID already exists!";
            }
        }
        if (!(findPersonById(attendeeId) instanceof Attendee)) return "Attendee not found.";
        Session session = findSessionById(sessionId);
        if (session == null) return "Session not found.";
        if (isAlreadyRegistered(attendeeId, sessionId)) return "Attendee is already registered for this session.";
        if (session.isFull()) return "Session is full.";

        Session clash = findConflict(attendeeId, session);
        if (clash != null) {
            return "Schedule conflict: attendee already has \"" + clash.getTitle()
                    + "\" (" + clash.getSessionId() + ") at the same time.";
        }

        Registration reg = new Registration(registrationId, attendeeId, sessionId);
        // store in both the global list and the session so counts and lookups stay in sync
        registrations.add(reg);
        session.addRegistration(reg);
        return null;
    }

    public boolean registerAttendee(String regId, String attendeeId, String sessionId) {
        String error = tryRegister(regId, attendeeId, sessionId);
        if (error != null) System.out.println(error);
        return error == null;
    }

    public String nextRegistrationId() {
        int max = 0;
        for (Registration r : registrations) {
          
            if (r.getRegistrationId().matches("(?i)R\\d+")) {   // match IDs formatted like R12 (case-insensitive), extract the number and track the highest
                max = Math.max(max, Integer.parseInt(r.getRegistrationId().substring(1)));
            }
        }
        return "R" + (max + 1);
    }

    public ArrayList<Session> getSessionsOfAttendee(String attendeeId) {
        ArrayList<Session> result = new ArrayList<>();
        for (Registration reg : registrations) {
            if (reg.getAttendeeId().equals(attendeeId)) {
                Session s = findSessionById(reg.getSessionId());
                if (s != null) result.add(s);
            }
        }
        return result;
    }

    public Event findEventOfSession(String sessionId) {
        for (Event e : events) {
            for (Session s : e.getSessions()) {
                if (s.getSessionId().equals(sessionId)) return e;
            }
        }
        return null;
    }

  
    private String slotKey(Session s) {   // combine the parent event's date and session time slot into a normalized key
        Event e = findEventOfSession(s.getSessionId());
        return ((e == null ? "" : e.getDate()) + "#" + s.getTimeSlot()).toLowerCase();
    }

    // Check if the attendee is already booked in a different session at the exact same date and time
    public Session findConflict(String attendeeId, Session target) {
        String key = slotKey(target);
        for (Session other : getSessionsOfAttendee(attendeeId)) {
            if (!other.getSessionId().equals(target.getSessionId()) && slotKey(other).equals(key)) {
                return other;
            }
        }
        return null;
    }

    public String describeSession(Session s) {
        Person speaker = findPersonById(s.getSpeakerId());
        String speakerName = (speaker == null) ? s.getSpeakerId() : speaker.getName();
        return s.getSessionId() + " | " + s.getTitle() + " | Speaker: " + speakerName
                + " | " + s.getTimeSlot() + " | " + s.getRegisteredCount() + "/" + s.getCapacity()
                + " (" + s.getSeatsLeft() + " left)";
    }

    public void listEvents() {
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        for (Event event : events) System.out.println(event);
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
        for (Session session : event.getSessions()) System.out.println(describeSession(session));
    }

    public void listAllSessions() {
        boolean found = false;
        for (Event event : events) {
            for (Session session : event.getSessions()) {
                System.out.println("[" + event.getName() + "] " + describeSession(session));
                found = true;
            }
        }
        if (!found) System.out.println("No sessions found.");
    }

    public void listAttendees() {
        boolean found = false;
        for (Person person : people) {
            if (person instanceof Attendee) {
                System.out.println(person);
                found = true;
            }
        }
        if (!found) System.out.println("No attendees found.");
    }

    public void listSpeakers() {
        boolean found = false;
        for (Person person : people) {
            if (person instanceof Speaker) {
                System.out.println(person);
                found = true;
            }
        }
        if (!found) System.out.println("No speakers found.");
    }

    public void listAttendeesInSession(String sessionId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            System.out.println("Session not found.");
            return;
        }
        System.out.println("Attendees in " + session.getTitle() + " (ID: " + session.getSessionId() + "):");
        boolean found = false;
        for (Registration reg : session.getRegistrations()) {
            Person person = findPersonById(reg.getAttendeeId());
            if (person != null) {
                System.out.println("- " + person.getName() + " (ID: " + person.getId() + ")");
                found = true;
            }
        }
        if (!found) System.out.println("No attendees registered for this session.");
    }

    public void printPersonalSchedule(String attendeeId) {
        Person person = findPersonById(attendeeId);
        if (!(person instanceof Attendee)) {
            System.out.println("Attendee not found.");
            return;
        }
        System.out.println("Schedule for " + person.getName() + " (ID: " + attendeeId + "):");
        ArrayList<Session> mine = getSessionsOfAttendee(attendeeId);
        if (mine.isEmpty()) {
            System.out.println("No sessions registered.");
            return;
        }
        for (Session s : mine) {
            Event e = findEventOfSession(s.getSessionId());
            System.out.println("- [" + (e == null ? "?" : e.getName()) + "] " + s.getTitle()
                    + " | Time: " + s.getTimeSlot());
        }
    }

    public void printFullSessionsReport() {
        System.out.println("=== Full Sessions Report ===");
        boolean anyFull = false;
        for (Event event : events) {
            for (Session session : event.getSessions()) {
                if (session.isFull()) {
                    System.out.println("Event: " + event.getName() + " | Session: " + session.getTitle()
                            + " (" + session.getRegisteredCount() + "/" + session.getCapacity() + ")");
                    anyFull = true;
                }
            }
        }
        if (!anyFull) System.out.println("No full sessions.");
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
            if (!session.isFull()) {
                System.out.println("- " + session.getTitle() + " (" + session.getSeatsLeft()
                        + " spot(s) left, Time: " + session.getTimeSlot() + ")");
                anyAvailable = true;
            }
        }
        if (!anyAvailable) System.out.println("No available sessions in this event.");
    }

    public Event findEventById(String eventId) {
        if (eventId == null) return null;
        for (Event event : events) {
            if (eventId.equals(event.getEventId())) return event;
        }
        return null;
    }

    public Event findEventByName(String eventName) {
        if (eventName == null) return null;
        for (Event event : events) {
            if (eventName.equalsIgnoreCase(event.getName())) return event;
        }
        return null;
    }

    public Person findPersonById(String personId) {
        if (personId == null) return null;
        for (Person person : people) {
            if (personId.equals(person.getId())) return person;
        }
        return null;
    }

    public Person findPersonByName(String name, Class<? extends Person> type) {    // uses Class<? extends Person> to filter by subclass (attendee or speaker) in one shared method
        if (name == null) return null;
        for (Person person : people) {
            if (type.isInstance(person) && name.equalsIgnoreCase(person.getName())) return person;
        }
        return null;
    }

    public Person findAttendeeByName(String attendeeName) {
        return findPersonByName(attendeeName, Attendee.class);
    }

    public Session findSessionById(String sessionId) {
        if (sessionId == null) return null;
        for (Event event : events) {
            for (Session session : event.getSessions()) {
                if (sessionId.equals(session.getSessionId())) return session;
            }
        }
        return null;
    }

    public int getRegisteredCount(String sessionId) {
        Session s = findSessionById(sessionId);
        return (s == null) ? 0 : s.getRegisteredCount();
    }

    private boolean isAlreadyRegistered(String attendeeId, String sessionId) {
        for (Registration reg : registrations) {
            if (reg.getAttendeeId().equals(attendeeId) && reg.getSessionId().equals(sessionId)) return true;
        }
        return false;
    }

    public String tryAddSession(String eventId, Session session) {
        Event event = findEventById(eventId);
        if (event == null) return "Event not found.";
        if (findSessionById(session.getSessionId()) != null) return "Session ID already exists!";
        if (!(findPersonById(session.getSpeakerId()) instanceof Speaker)) return "Speaker not found!";

        // Check all sessions happening on the same date and time slot for double-booked speakers or venues
        for (Event other : events) {
            boolean sameDay = other.getDate().equalsIgnoreCase(event.getDate());
            if (!sameDay) continue;
            for (Session existing : other.getSessions()) {
                if (!existing.getTimeSlot().equalsIgnoreCase(session.getTimeSlot())) continue;
                if (existing.getSpeakerId().equals(session.getSpeakerId())) {
                    return "Speaker conflict: this speaker already teaches \"" + existing.getTitle()
                            + "\" (" + existing.getSessionId() + ") at the same time.";
                }
                if (other.getLocation().equalsIgnoreCase(event.getLocation())) {
                    return "Venue conflict: " + event.getLocation() + " is already used by \""
                            + existing.getTitle() + "\" (" + existing.getSessionId() + ") at the same time.";
                }
            }
        }
        return event.addSession(session) ? null : "Could not add session.";
    }

    public void listEventsAndSessions() {
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        for (Event e : events) {
            System.out.println(e);
            for (Session s : e.getSessions()) System.out.println("    - " + describeSession(s));
        }
    }

    public void printSessionSearch(String keyword) {
        String k = keyword.toLowerCase();
        boolean found = false;
        for (Event e : events) {
            for (Session s : e.getSessions()) {
                Person sp = findPersonById(s.getSpeakerId());
                String speakerName = (sp == null) ? "" : sp.getName().toLowerCase();
                if (s.getTitle().toLowerCase().contains(k) || speakerName.contains(k)) {
                    System.out.println("[" + e.getName() + "] " + describeSession(s));
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No sessions match \"" + keyword + "\".");
    }

    public void printRegistrationsSummary() {
        System.out.println("=== Registrations per session ===");
        boolean any = false;
        for (Event e : events) {
            for (Session s : e.getSessions()) {
                System.out.println(e.getName() + " | " + s.getTitle() + " : "
                        + s.getRegisteredCount() + "/" + s.getCapacity());
                any = true;
            }
        }
        if (!any) System.out.println("No sessions yet.");
    }
    public ArrayList<Session> getSessionsByPopularity(String eventId) {   // copy into a new list before sorting descending so the events original session order stays unchanged
        ArrayList<Session> list = new ArrayList<>();
        Event event = findEventById(eventId);
        if (event != null) {
            list.addAll(event.getSessions());
            list.sort((a, b) -> b.getRegisteredCount() - a.getRegisteredCount());
        }
        return list;
    }

    public ArrayList<Session> getSessionsOfSpeaker(String speakerId) {
        ArrayList<Session> list = new ArrayList<>();
        for (Event event : events) {
            for (Session session : event.getSessions()) {
                if (session.getSpeakerId().equals(speakerId)) list.add(session);
            }
        }
        return list;
    }

   
    public int getTotalAttendeesAcrossEvents() {   // use a HashSet to count unique attendees even if one person registered for multiple sessions
        java.util.HashSet<String> ids = new java.util.HashSet<>();
        for (Registration reg : registrations) ids.add(reg.getAttendeeId());
        return ids.size();
    }
}


    
