package com.mycompany.eventmanagementsystem;

import java.util.List;

public class SpeakerMenu extends RoleMenu {

    public SpeakerMenu(Speaker me, EventManager em, FileManager fm, ConsoleInput io) {
        super(me, em, fm, io);
    }
 // returns the options displayed to the speaker
    @Override
    protected String[] options() {
        return new String[] {
            "View my sessions",
            "View attendees and attendee count per session",
            "Logout"
        };
    }
 // executes the operation selected by the speaker
    @Override
    protected void handle(int choice) {
        List<Session> mine = em.getSessionsOfSpeaker(user.getId());
        if (mine.isEmpty()) {
            System.out.println("You have no sessions yet.");
            return;
        }
        for (Session s : mine) {
            if (choice == 1) {
                System.out.println("- " + em.describeSession(s));
            } else if (choice == 2) {
                System.out.println("- " + s.getTitle() + ": " + s.getRegisteredCount() + " attendee(s)");
                em.listAttendeesInSession(s.getSessionId());
            }
        }
    }
}
