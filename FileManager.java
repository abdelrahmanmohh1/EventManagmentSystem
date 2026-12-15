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

    public void loadAll(EventManager em) { // Loads all system data from text files into EventManager.
        loadPersons(em);
        loadEvents(em);
        loadSessions(em);
        loadRegistrations(em); // The order is important because sessions depend on events,
                              // and registrations depend on existing attendees and sessions.
    }

    public void saveAll(EventManager em) {   // Saves all system data from EventManager into their corresponding text files.
        savePersons(em);
        saveEvents(em);
        saveSessions(em);
        saveRegistrations(em); // Each save method handles a specific type of data.
    }

    public void savePersons(EventManager em) { // Saves all people from EventManager into persons.txt.
        StringBuilder data = new StringBuilder(); // Uses StringBuilder to collect person data before writing it.
        for (Person person : em.getPeople()) {
            data.append(person.toFileString()).append("\n"); // toFileString() converts each person into a storable string.
        }
        write(PERSONS_FILE, data.toString());
    }

    public void saveEvents(EventManager em) { // Saves all events into events.txt.
        StringBuilder data = new StringBuilder();  // Collects all event data before writing it.
        for (Event event : em.getEvents()) {  // Loops through all events in EventManager.
            data.append(event.getEventId()).append(SEPARATOR)
                    .append(escape(event.getName())).append(SEPARATOR) // Escapes | in the event name to avoid confusion with separators.
                    .append(event.getDate()).append(SEPARATOR)
                    .append(event.getLocation()).append("\n"); // Separates each event record with a new line.
        }
        write(EVENTS_FILE, data.toString()); // Writes all collected data into events.txt.
    }

    public void saveSessions(EventManager em) { // Saves all sessions into sessions.txt.
        StringBuilder data = new StringBuilder(); // Collects all session data before writing it.
        for (Event event : em.getEvents()) {  // Loops through all events.
            for (Session session : event.getSessions()) { // Loops through sessions belonging to each event.
                data.append(event.getEventId()).append(SEPARATOR)
                        .append(session.getSessionId()).append(SEPARATOR)
                        .append(escape(session.getTitle())).append(SEPARATOR)
                        .append(escape(session.getSpeakerId())).append(SEPARATOR)
                        .append(escape(session.getTimeSlot())).append(SEPARATOR)
                        .append(session.getCapacity()).append("\n");
            }
        }
        write(SESSIONS_FILE, data.toString()); // Writes all collected session data into sessions.txt.
    }

    public void saveRegistrations(EventManager em) { // Saves all registrations into registrations.txt.
        StringBuilder data = new StringBuilder(); // Collects all registration data before writing it.
        for (Registration registration : em.getRegistrations()) { // Loops through all registrations.
            data.append(registration.toFileString()).append("\n");  // Converts each registration into a storable string.
        }
        write(REGISTRATIONS_FILE, data.toString());  // Writes all collected data into registrations.txt.
}
    }

    public void loadPersons(EventManager em) { // Loads all people from persons.txt into EventManager.
        for (String line : readLines(PERSONS_FILE)) {  // Reads each line from the file separately.
            try {
                em.addPerson(Person.fromFileString(line)); // Converts each line into the correct Person object and adds it to EventManager.
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid person data: " + line); // Prints an error message if the person data is invalid.
            }
        }
    }

    public void loadEvents(EventManager em) { // Loads all events from events.txt into EventManager.
        for (String line : readLines(EVENTS_FILE)) { // Reads each event record separately.
            String[] parts = line.split(SPLIT_PATTERN, -1); // Splits each line into its event attributes.
        
            if (parts.length != 4) { // Checks if the event contains exactly four attributes.
                System.out.println("Skipping bad event line: " + line);
                continue; // Skips the invalid line and continues with the next one.
            }
            try {
                em.addEvent(new Event(parts[0], unescape(parts[1]), parts[2], parts[3]));  // Creates an Event object and adds it to EventManager.
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping bad event line: " + line);  // Handles invalid event data.
            }
        }
    }

    public void loadSessions(EventManager em) { // Loads all sessions from sessions.txt into EventManager.
        for (String line : readLines(SESSIONS_FILE)) { // Reads each session record separately.
            String[] parts = line.split(SPLIT_PATTERN, -1);  // Splits each line into six attributes.
            if (parts.length != 6) { // Checks if the session contains exactly six attributes.
                System.out.println("Skipping bad session line: " + line);
                continue; // Skips invalid lines and continues with the next one.
            }
            try {
                Session session = new Session(parts[1], unescape(parts[2]), unescape(parts[3]),
                        unescape(parts[4]), Integer.parseInt(parts[5])); // Creates a Session object using the saved attributes.
                em.addSessionToEvent(parts[0], session); // Adds the session to its corresponding event.
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping bad session line: " + line);  // Handles invalid session data.
            }
        }
    }

    public void loadRegistrations(EventManager em) { // Loads all registrations from registrations.txt into EventManager.
        for (String line : readLines(REGISTRATIONS_FILE)) { // Reads each registration record separately.
            try {
                if (!em.addRegistration(Registration.fromFileString(line))) { // Converts the line into a Registration object and adds it to EventManager.
                    System.out.println("Skipping registration with missing session/attendee: " + line);  // Prints a message if the attendee or session does not exist.
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid registration data: " + line); // Handles invalid registration data.
            }
        }
    }

    private String escape(String value) { // Escapes the separator character inside text values.
        return value.replace("|", "\\|");  // Replaces | with \| to avoid confusion with separators.
    }

    private String unescape(String value) { // Restores escaped characters when loading data.
        return value.replace("\\|", "|");  // Converts \| back to |.
    }

    private void write(String fileName, String data) { // Writes data into the specified file.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) { // Opens the file for writing and creates it if it does not exist.
            writer.write(data); // Writes the collected data into the file, replacing its previous content.
        } catch (IOException e) {
            System.out.println("Error Saving Data: " + e.getMessage());  // Handles errors that occur while saving data.
    }
        }
    }

    private List<String> readLines(String fileName) { // Reads all non-empty lines from the specified file.
        List<String> lines = new ArrayList<>(); // Creates a list to store the file lines.
        if (!new File(fileName).exists()) { // Checks if the file exists.
            return lines; // Returns an empty list if the file does not exist.
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) { // Opens the file for reading.
            String line;
            while ((line = reader.readLine()) != null) {  // Reads the file line by line until the end.
                if (!line.trim().isEmpty()) { // Checks that the line is not empty.
                    lines.add(line);  // Adds the non-empty line to the list.
                }
            }
        } catch (IOException e) {
            System.out.println("Error Loading Data: " + e.getMessage()); // Handles errors that occur while loading data.
        }
        return lines; // Returns all collected lines.
    }
}
