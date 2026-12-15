package com.mycompany.eventmanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents an event that holds basic details (ID, name, date, location)
 * and a list of sessions belonging to this event.
 */
public class Event {

    // Unique identifier for the event
    private String eventId;

    // Title or name of the event
    private String name;

    // Scheduled date of the event
    private String date;

    // Venue or place where the event takes place
    private String location;

    // Internal list of sessions under this event (final reference so the list instance isn't replaced)
    private final ArrayList<Session> sessions = new ArrayList<>();

    /**
     * Constructs an Event and validates all required fields through setters.
     */
    public Event(String eventId, String name, String date, String location) {
        setEventId(eventId);
        setName(name);
        setDate(date);
        setLocation(location);
    }

    // Returns the event ID
    public String getEventId() {
        return eventId;
    }

    // Validates and sets the event ID (rejects empty/invalid text via Validation)
    public void setEventId(String eventId) {
        this.eventId = Validation.requireText(eventId, "Event ID");
    }

    // Returns the event name
    public String getName() {
        return name;
    }

    // Validates and sets the event name
    public void setName(String name) {
        this.name = Validation.requireText(name, "Event name");
    }

    // Returns the event date
    public String getDate() {
        return date;
    }

    // Validates and sets the event date
    public void setDate(String date) {
        this.date = Validation.requireText(date, "Date");
    }

    // Returns the event location
    public String getLocation() {
        return location;
    }

    // Validates and sets the event location
    public void setLocation(String location) {
        this.location = Validation.requireText(location, "Location");
    }

    /**
     * Returns an unmodifiable view of the sessions list so external classes
     * cannot directly add/remove items without going through addSession.
     */
    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    /**
     * Adds a new session to the event if it is not null and its ID (case-insensitive)
     * does not already exist in the current sessions list.
     *
     * @return true if added successfully, false if null or duplicate session ID
     */
    public boolean addSession(Session session) {
        // Ignore null session objects
        if (session == null) {
            return false;
        }

        // Prevent duplicate session IDs (ignoring uppercase/lowercase differences)
        for (Session existing : sessions) {
            if (existing.getSessionId().equalsIgnoreCase(session.getSessionId())) {
                return false;
            }
        }

        sessions.add(session);
        return true;
    }

    // Returns a readable summary of the event and how many sessions it currently has
    @Override
    public String toString() {
        return "Event{eventId='" + eventId + "', name='" + name + "', date='" + date
                + "', location='" + location + "', sessionsCount=" + sessions.size() + "}";
    }
}
