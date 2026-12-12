package com.mycompany.eventmanagementsystem;

public class Attendee extends Person {

    public static final String ROLE = "ATTENDEE";

    public Attendee(String attendeeId, String name, String email) {
        super(attendeeId, name, email);
    }

    @Override
    public String getRole() {
        return ROLE;
    }

    @Override
    public String getDetails() {
        return "";
    }

    @Override
    public RoleMenu createMenu(EventManager em, FileManager fm, ConsoleInput io) {
        return new AttendeeMenu(this, em, fm, io);
    }

    @Override
    public String toFileString() {
        return ROLE + DELIMITER + getId() + DELIMITER + getName() + DELIMITER + getEmail();
    }
}
