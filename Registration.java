package com.mycompany.eventmanagementsystem;
//registeration ties between attendee and session
public class Registration {

    private String registrationId; //we need registration id to identify the registration
    private String attendeeId; //we need to know the attendee id to know which attendee registered this session
    private String sessionId; //we need to know the session id to know which session the attendee registered

    public Registration(String registrationId, String attendeeId, String sessionId) {
        setRegistrationId(registrationId);
        setAttendeeId(attendeeId);    //constructor and we use set() instead pf this.attribute to do validation through setters
        setSessionId(sessionId);
    }
//geters and setters
    public String getRegistrationId() { //getter
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = requireText(registrationId, "Registration ID"); //reuiretext is a validation checks that the value is valid before storing it
    }

    public String getAttendeeId() {
        return attendeeId;
    }

    public void setAttendeeId(String attendeeId) {
        this.attendeeId = requireText(attendeeId, "Attendee ID"); //reuiretext is a validation checks that the value is valid before storing it
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = requireText(sessionId, "Session ID");
    }

    public boolean matches(String attendeeId, String sessionId) { //this is a method used to check wether a certain attendee is already registered for this session
        return this.attendeeId.equalsIgnoreCase(attendeeId)    //it prevents the same attendee from registering for the same session twice
                && this.sessionId.equalsIgnoreCase(sessionId);
    }

    public String toFileString() {
        return registrationId + "|" + attendeeId + "|" + sessionId; //its job is to convert the Registration object into a String
                                                                    //this is called serialization converting an object into a format that can be stored.
    }

    public static Registration fromFileString(String line) { //the opposite method of to filestring this method takes the saved string and reconstructs it into a registration object
        if (line == null || line.trim().isEmpty()) {  //checks if the registration is empty      //(deserialization)
            throw new IllegalArgumentException("Empty registration line."); //it tells the program that the provided registration line is invalid
        }
        String[] parts = line.split("\\|", -1); //spliting the string (-1)tells java to preserve trailing empty elements
        if (parts.length != 3) {
            throw new IllegalArgumentException("Bad registration line: " + line);
        }
        return new Registration(parts[0], parts[1], parts[2]);
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        if (value.contains("|")) {
            throw new IllegalArgumentException(fieldName + " cannot contain the '|' character.");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return registrationId.equalsIgnoreCase(((Registration) o).registrationId);
    }

    @Override
    public int hashCode() {
        return registrationId.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Registration{registrationId='" + registrationId + "', attendeeId='" + attendeeId
                + "', sessionId='" + sessionId + "'}";
    }
}
