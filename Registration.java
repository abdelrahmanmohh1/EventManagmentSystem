package com.mycompany.eventmanagementsystem;

public class Registration {

    private String registrationId;
    private String attendeeId;
    private String sessionId;

    public Registration(String registrationId, String attendeeId, String sessionId) {
        setRegistrationId(registrationId);
        setAttendeeId(attendeeId);
        setSessionId(sessionId);
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = requireText(registrationId, "Registration ID");
    }

    public String getAttendeeId() {
        return attendeeId;
    }

    public void setAttendeeId(String attendeeId) {
        this.attendeeId = requireText(attendeeId, "Attendee ID");
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = requireText(sessionId, "Session ID");
    }

    public boolean matches(String attendeeId, String sessionId) {
        return this.attendeeId.equalsIgnoreCase(attendeeId)
                && this.sessionId.equalsIgnoreCase(sessionId);
    }

    public String toFileString() {
        return registrationId + "|" + attendeeId + "|" + sessionId;
    }

    public static Registration fromFileString(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty registration line.");
        }
        String[] parts = line.split("\\|", -1);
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
