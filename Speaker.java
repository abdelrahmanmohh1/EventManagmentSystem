/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
public class Speaker extends Person {

    public static final String ROLE = "SPEAKER";

    private String bio;
    private String affiliation;

    public Speaker(String speakerId, String name, String email,
                   String bio, String affiliation) {
        super(speakerId, name, email);
        this.bio = (bio == null) ? "" : checkNoDelimiter(bio.trim(), "Bio");
        this.affiliation = (affiliation == null) ? "" : checkNoDelimiter(affiliation.trim(), "Affiliation");
    }

    public Speaker(String speakerId, String name, String email) {
        this(speakerId, name, email, "", "");
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = (bio == null) ? "" : checkNoDelimiter(bio.trim(), "Bio");
    }

    public String getAffiliation() {
        return affiliation;
    }

    public void setAffiliation(String affiliation) {
        this.affiliation = (affiliation == null)
                ? "" : checkNoDelimiter(affiliation.trim(), "Affiliation");
    }

    @Override
    public String getRole() {
        return ROLE;
    }

    @Override
    public String getDetails() {
        return "Affiliation: " + (affiliation.isEmpty() ? "N/A" : affiliation)
                + " | Bio: " + (bio.isEmpty() ? "N/A" : bio);
    }

    @Override
    public String[] getMenuOptions() {
        return new String[] {
            "View my sessions",
            "View attendee count per session",
            "Logout"
        };
    }

    @Override
    public String toFileString() {
        return ROLE + DELIMITER + getId() + DELIMITER + getName() + DELIMITER
                + getEmail() + DELIMITER + bio + DELIMITER + affiliation;
    }
}
