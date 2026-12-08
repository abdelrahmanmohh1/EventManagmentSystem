/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
public class Organizer extends Person {

    public static final String ROLE = "ORGANIZER";

    private String department;

    public Organizer(String organizerId, String name, String email, String department) {
        super(organizerId, name, email);
        setDepartment(department);
    }

    public Organizer(String organizerId, String name, String email) {
        this(organizerId, name, email, "");
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = (department == null)
                ? "" : checkNoDelimiter(department.trim(), "Department");
    }

    @Override
    public String getRole() {
        return ROLE;
    }

    @Override
    public String getDetails() {
        return "Department: " + (department.isEmpty() ? "N/A" : department);
    }

    @Override
    public boolean canManageEvents() {
        return true;
    }

    @Override
    public String[] getMenuOptions() {
        return new String[] {
            "Create event",
            "Add session to event",
            "List events and sessions",
            "View registrations summary per session",
            "Manage attendees and speakers",
            "Logout"
        };
    }

    @Override
    public String toFileString() {
        return ROLE + DELIMITER + getId() + DELIMITER + getName() + DELIMITER
                + getEmail() + DELIMITER + department;
    }
}
