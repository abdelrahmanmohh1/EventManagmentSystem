/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
public abstract class Person {

    public static final String DELIMITER = "|";

    private String id;
    private String name;
    private String email;


    protected Person(String id, String name, String email) {
        setId(id);
        setName(name);
        setEmail(email);
    }

    public abstract String getRole();
    
    public abstract String getDetails();
    
    public abstract String toFileString();

    public abstract String[] getMenuOptions();

    public boolean canManageEvents() {
        return false;
    }

    public void showMenu() {
        System.out.println("--- " + getRole() + " MENU (" + getName() + ") ---");
        String[] options = getMenuOptions();
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public void displayInfo() {
        System.out.println(this);
    }

    public static Person fromFileString(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty person line.");
        }
     
        String[] p = line.split("\\|", -1);
        String type = p[0].trim().toUpperCase();

        switch (type) {
            case "ATTENDEE":
                if (p.length != 4) {
                    throw new IllegalArgumentException("Bad ATTENDEE line: " + line);
                }
                return new Attendee(p[1], p[2], p[3]);
            case "SPEAKER":
                if (p.length != 6) {
                    throw new IllegalArgumentException("Bad SPEAKER line: " + line);
                }
                return new Speaker(p[1], p[2], p[3], p[4], p[5]);
            case "ORGANIZER":
                if (p.length != 5) {
                    throw new IllegalArgumentException("Bad ORGANIZER line: " + line);
                }
                return new Organizer(p[1], p[2], p[3], p[4]);
            default:
                throw new IllegalArgumentException("Unknown person type: " + type);
        }
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        String value = requireText(email, "Email");
      
        if (!value.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid email format: " + value);
        }
        this.email = value;
    }

    protected static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return checkNoDelimiter(value.trim(), fieldName);
    }

    protected static String checkNoDelimiter(String value, String fieldName) {
        if (value.contains(DELIMITER)) {
            throw new IllegalArgumentException(
                    fieldName + " cannot contain the '" + DELIMITER + "' character.");
        }
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id.equalsIgnoreCase(((Person) o).id);
    }

    @Override
    public int hashCode() {
        return id.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        String details = getDetails();
        return "[" + getRole() + "] " + id + " | " + name + " | " + email
                + (details.isEmpty() ? "" : " | " + details);
    }
}

