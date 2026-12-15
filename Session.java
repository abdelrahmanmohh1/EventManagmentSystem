package com.mycompany.eventmanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


// This class manages session information and registrations.
public class Session {

    
// Session attributes
    private String sessionId;
    private String title;
    private String speakerId;
    private String timeSlot;
    private int capacity;

    

// Stores all registrations for this session
    private final ArrayList<Registration> registrations = new ArrayList<>();





     // Constructor initializes session data
    public Session(String sessionId, String title, String speakerId, String timeSlot, int capacity) {
        setSessionId(sessionId);
        setTitle(title);
        setSpeakerId(speakerId);
        setTimeSlot(timeSlot);
        setCapacity(capacity);
    }




    // Getter and setter for session ID
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = Validation.requireText(sessionId, "Session ID");
    }


 // Getter and setter for session title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = Validation.requireText(title, "Title");
    }




     // Getter and setter for speaker ID
    public String getSpeakerId() {
        return speakerId;
    }
    public void setSpeakerId(String speakerId) {
        this.speakerId = Validation.requireText(speakerId, "Speaker ID");
    }


    
// Getter and setter for time slot
    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = Validation.requireText(timeSlot, "Time slot");
    }




     // Getter for capacity
    public int getCapacity() {
        return capacity;
    }


    // Setter for capacity with validation
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.capacity = capacity;
    }


    
// Returns registrations as a read-only list
    public List<Registration> getRegistrations() {
        return Collections.unmodifiableList(registrations);
    }

    
  // Adds a registration if it is not null
    public void addRegistration(Registration registration) {
        if (registration != null) {
            registrations.add(registration);
        }
    }


     // Returns the number of registered people
    public int getRegisteredCount() {
        return registrations.size();
    }
// Checks if the session has reached its capacity
    public boolean isFull() {
        return registrations.size() >= capacity;
    }
 // Calculates the remaining available seats
    public int getSeatsLeft() {
        return capacity - registrations.size();
    }


    // Returns session information as readable text
    @Override
    public String toString() {
        return "Session ID: " + sessionId
                + "\nTitle: " + title
                + "\nSpeaker ID: " + speakerId
                + "\nTime Slot: " + timeSlot
                + "\nCapacity: " + capacity;
    }
}
