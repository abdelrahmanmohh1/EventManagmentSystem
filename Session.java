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
public class Session {

    private String sessionId;

    private String title;

    private String speakerId;

    private String timeSlot;

    private int capacity;
    
    private ArrayList<Registration> registrations;
    
    public Session(String sessionId, String title,

                   String speakerId, String timeSlot, int capacity) {

        this.sessionId = sessionId;

        this.title = title;

        this.speakerId = speakerId;

        this.timeSlot = timeSlot;

        this.capacity = capacity;
        
        this.registrations = new ArrayList<>();
    }
    public String getSessionId() {

        return sessionId;

    }

    public String getTitle() {

        return title;

    }

    public String getSpeakerId() {

        return speakerId;

    }

    public String getTimeSlot() {

        return timeSlot;

    }

    public int getCapacity() {

        return capacity;

    }
    
public ArrayList<Registration> getRegistrations() {
    return registrations;
}

public void addRegistration(Registration registration) {
    if (registration != null) {
        registrations.add(registration);
    }
}

public int getRegisteredCount() {
    return registrations.size();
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
