package com.mycompany.eventmanagementsystem;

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
    public RoleMenu createMenu(EventManager em, FileManager fm, ConsoleInput io) {
        return new OrganizerMenu(this, em, fm, io);
    }

    @Override
    public String toFileString() {
        return ROLE + DELIMITER + getId() + DELIMITER + getName() + DELIMITER
                + getEmail() + DELIMITER + department;
    }
}
