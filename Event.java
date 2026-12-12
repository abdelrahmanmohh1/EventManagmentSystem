package com.mycompany.eventmanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Event {

    private String eventId;
    private String name;
    private String date;
    private String location;
    private final ArrayList<Session> sessions = new ArrayList<>();

    public Event(String eventId, String name, String date, String location) {
        setEventId(eventId);
        setName(name);
        setDate(date);
        setLocation(location);
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = Validation.requireText(eventId, "Event ID");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Validation.requireText(name, "Event name");
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = Validation.requireText(date, "Date");
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = Validation.requireText(location, "Location");
    }

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public boolean addSession(Session session) {
        if (session == null) {
            return false;
        }
        for (Session existing : sessions) {
            if (existing.getSessionId().equalsIgnoreCase(session.getSessionId())) {
                return false;
            }
        }
        sessions.add(session);
        return true;
    }

    @Override
    public String toString() {
        return "Event{eventId='" + eventId + "', name='" + name + "', date='" + date
                + "', location='" + location + "', sessionsCount=" + sessions.size() + "}";
    }
}
