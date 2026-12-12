package com.mycompany.eventmanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Session {

    private String sessionId;
    private String title;
    private String speakerId;
    private String timeSlot;
    private int capacity;
    private final ArrayList<Registration> registrations = new ArrayList<>();

    public Session(String sessionId, String title, String speakerId, String timeSlot, int capacity) {
        setSessionId(sessionId);
        setTitle(title);
        setSpeakerId(speakerId);
        setTimeSlot(timeSlot);
        setCapacity(capacity);
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = Validation.requireText(sessionId, "Session ID");
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = Validation.requireText(title, "Title");
    }

    public String getSpeakerId() {
        return speakerId;
    }

    public void setSpeakerId(String speakerId) {
        this.speakerId = Validation.requireText(speakerId, "Speaker ID");
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = Validation.requireText(timeSlot, "Time slot");
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.capacity = capacity;
    }

    public List<Registration> getRegistrations() {
        return Collections.unmodifiableList(registrations);
    }

    public void addRegistration(Registration registration) {
        if (registration != null) {
            registrations.add(registration);
        }
    }

    public int getRegisteredCount() {
        return registrations.size();
    }

    public boolean isFull() {
        return registrations.size() >= capacity;
    }

    public int getSeatsLeft() {
        return capacity - registrations.size();
    }

    @Override
    public String toString() {
        return "Session ID: " + sessionId
                + "\nTitle: " + title
                + "\nSpeaker ID: " + speakerId
                + "\nTime Slot: " + timeSlot
                + "\nCapacity: " + capacity;
    }
}
