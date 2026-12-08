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

public class Event {
    private String eventId;
    private String name;
    private String date;
    private String location;
    private ArrayList<Session> sessions;

    public Event(String eventId, String name, String date, String location) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.location = location;
        this.sessions = new ArrayList<>();
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ArrayList<Session> getSessions() {
        return sessions;
    }

    public boolean addSession(Session s) {
        if (s == null || s.getSessionId() == null
        || s.getSessionId().trim().isEmpty()) {
            return false;
        }
        for (Session existing : sessions) {
            if (existing.getSessionId().equalsIgnoreCase(s.getSessionId())) {
                return false;
            }
        }
        sessions.add(s);
        return true;
    }

    public String toString() {
        return "Event{eventId='" + eventId + "', name='" + name + "', date='" + date +
               "', location='" + location + "', sessionsCount=" + sessions.size() + "}";
    }
}



