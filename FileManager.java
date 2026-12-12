package com.mycompany.eventmanagementsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String PERSONS_FILE = "persons.txt";
    private static final String EVENTS_FILE = "events.txt";
    private static final String SESSIONS_FILE = "sessions.txt";
    private static final String REGISTRATIONS_FILE = "registrations.txt";
    private static final String SEPARATOR = "|";
    private static final String SPLIT_PATTERN = "(?<!\\\\)\\|";

    public void loadAll(EventManager em) {
        loadPersons(em);
        loadEvents(em);
        loadSessions(em);
        loadRegistrations(em);
    }

    public void saveAll(EventManager em) {
        savePersons(em);
        saveEvents(em);
        saveSessions(em);
        saveRegistrations(em);
    }

    public void savePersons(EventManager em) {
        StringBuilder data = new StringBuilder();
        for (Person person : em.getPeople()) {
            data.append(person.toFileString()).append("\n");
        }
        write(PERSONS_FILE, data.toString());
    }

    public void saveEvents(EventManager em) {
        StringBuilder data = new StringBuilder();
        for (Event event : em.getEvents()) {
            data.append(event.getEventId()).append(SEPARATOR)
                    .append(escape(event.getName())).append(SEPARATOR)
                    .append(event.getDate()).append(SEPARATOR)
                    .append(event.getLocation()).append("\n");
        }
        write(EVENTS_FILE, data.toString());
    }

    public void saveSessions(EventManager em) {
        StringBuilder data = new StringBuilder();
        for (Event event : em.getEvents()) {
            for (Session session : event.getSessions()) {
                data.append(event.getEventId()).append(SEPARATOR)
                        .append(session.getSessionId()).append(SEPARATOR)
                        .append(escape(session.getTitle())).append(SEPARATOR)
                        .append(escape(session.getSpeakerId())).append(SEPARATOR)
                        .append(escape(session.getTimeSlot())).append(SEPARATOR)
                        .append(session.getCapacity()).append("\n");
            }
        }
        write(SESSIONS_FILE, data.toString());
    }

    public void saveRegistrations(EventManager em) {
        StringBuilder data = new StringBuilder();
        for (Registration registration : em.getRegistrations()) {
            data.append(registration.toFileString()).append("\n");
        }
        write(REGISTRATIONS_FILE, data.toString());
    }

    public void loadPersons(EventManager em) {
        for (String line : readLines(PERSONS_FILE)) {
            try {
                em.addPerson(Person.fromFileString(line));
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid person data: " + line);
            }
        }
    }

    public void loadEvents(EventManager em) {
        for (String line : readLines(EVENTS_FILE)) {
            String[] parts = line.split(SPLIT_PATTERN, -1);
            if (parts.length != 4) {
                System.out.println("Skipping bad event line: " + line);
                continue;
            }
            try {
                em.addEvent(new Event(parts[0], unescape(parts[1]), parts[2], parts[3]));
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping bad event line: " + line);
            }
        }
    }

    public void loadSessions(EventManager em) {
        for (String line : readLines(SESSIONS_FILE)) {
            String[] parts = line.split(SPLIT_PATTERN, -1);
            if (parts.length != 6) {
                System.out.println("Skipping bad session line: " + line);
                continue;
            }
            try {
                Session session = new Session(parts[1], unescape(parts[2]), unescape(parts[3]),
                        unescape(parts[4]), Integer.parseInt(parts[5]));
                em.addSessionToEvent(parts[0], session);
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping bad session line: " + line);
            }
        }
    }

    public void loadRegistrations(EventManager em) {
        for (String line : readLines(REGISTRATIONS_FILE)) {
            try {
                if (!em.addRegistration(Registration.fromFileString(line))) {
                    System.out.println("Skipping registration with missing session/attendee: " + line);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid registration data: " + line);
            }
        }
    }

    private String escape(String value) {
        return value.replace("|", "\\|");
    }

    private String unescape(String value) {
        return value.replace("\\|", "|");
    }

    private void write(String fileName, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(data);
        } catch (IOException e) {
            System.out.println("Error Saving Data: " + e.getMessage());
        }
    }

    private List<String> readLines(String fileName) {
        List<String> lines = new ArrayList<>();
        if (!new File(fileName).exists()) {
            return lines;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error Loading Data: " + e.getMessage());
        }
        return lines;
    }
}
