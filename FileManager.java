/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class FileManager {
     public void saveData(String fileName, String data) {
    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter(fileName))) {

        writer.write(data);

    } catch (IOException e) {
        System.out.println("Error Saving Data: " + e.getMessage());
    }
}
     public String loadData(String fileName) {
    StringBuilder data = new StringBuilder();
    File file = new File(fileName);

    if (!file.exists()) {
        return "";
    }
    try (BufferedReader reader =
            new BufferedReader(new FileReader(fileName))) {

        String line;
        while ((line = reader.readLine()) != null) {
           data.append(line).append("\n");
        }

    } catch (IOException e) {
        System.out.println("Error Loading Data: " + e.getMessage());
    }

    return data.toString(); 
}
     private final String personsFile ="persons.txt";
     private final String eventsFile="events.txt";
     private final String sessionsFile="sessions.txt";
     private final String registrationsFile="registrations.txt";
     private final String separator="|";
     
     public void savePersons(String data){
         saveData(personsFile,data);
     }
     public String loadPersons(){
         return loadData(personsFile);
     }
      public void saveEvents(String data){
         saveData(eventsFile,data);
     }
     public String loadEvents(){
         return loadData(eventsFile);
     }
      public void saveSessions(String data){
         saveData(sessionsFile,data);
     }
     public String loadSessions(){
         return loadData(sessionsFile);
     }
     public void saveRegistrations(String data){
         saveData(registrationsFile,data);
     }
     public String loadRegistrations(){
         return loadData(registrationsFile);
     }
     public void saveEvents(EventManager em) {
    StringBuilder data = new StringBuilder();
     
    for (Event event : em.getEvents()) {
         String name = event.getName().replace("|", "\\|");
        data.append(event.getEventId()).append(separator)
            .append(name).append(separator)
            .append(event.getDate()).append(separator)
            .append(event.getLocation())
            .append("\n");
    }

    saveData(eventsFile, data.toString());
}
     public void saveSessions(EventManager em) {
    StringBuilder data = new StringBuilder();

    for (Event event : em.getEvents()) {
        for (Session session : event.getSessions()) {
            String title = session.getTitle().replace("|", "\\|");
            String speakerId = session.getSpeakerId().replace("|", "\\|");
            String timeSlot = session.getTimeSlot().replace("|", "\\|");
            data.append(event.getEventId()).append(separator)
           .append(session.getSessionId()).append(separator)
           .append(title).append(separator)
           .append(speakerId).append(separator)
           .append(timeSlot).append(separator)
           .append(session.getCapacity())
           .append("\n");
        }
    }

    saveData(sessionsFile, data.toString());
}
     public void loadSessions(EventManager em) {
    String data = loadData(sessionsFile);

    String[] lines = data.split("\n");
    for (String line : lines) {

    if (line.isEmpty()) {
        continue;
    }
String[] parts = line.split("(?<!\\\\)\\|", -1);
if (parts.length == 6) {
    try {
        parts[2] = parts[2].replace("\\|", "|");
        parts[3] = parts[3].replace("\\|", "|");
        parts[4] = parts[4].replace("\\|", "|");
        Session session = new Session(
            parts[1],
            parts[2],
            parts[3],
            parts[4],
            Integer.parseInt(parts[5])
        );

        em.addSessionToEvent(parts[0], session);

    } catch (NumberFormatException e) {
        System.out.println("Invalid capacity in session data: " + line);
    }
}
}

}
     public void loadEvents(EventManager em) {
    String data = loadData(eventsFile);

    String[] lines = data.split("\n");

    for (String line : lines) {
        if (line.isEmpty()) {
            continue;
        }

        String[] parts = line.split("(?<!\\\\)\\|", -1);

        if (parts.length == 4) {
            parts[1] = parts[1].replace("\\|", "|");
            Event event = new Event(
                parts[0],
                parts[1],
                parts[2],
                parts[3]
            );

            em.addEvent(event);
        }
    }
}

public void savePersons(EventManager em) {
    StringBuilder data = new StringBuilder();

    for (Person person : em.getPeople()) {
        data.append(person.toFileString()).append("\n");
    }

    saveData(personsFile, data.toString());
}

public void saveRegistrations(EventManager em) {
    StringBuilder data = new StringBuilder();

    for (Registration registration : em.getRegistrations()) {
        data.append(registration.toFileString()).append("\n");
    }

    saveData(registrationsFile, data.toString());
}

public void loadRegistrations(EventManager em) {
    String data = loadData(registrationsFile);

    String[] lines = data.split("\n");

    for (String line : lines) {
        if (line.trim().isEmpty()) {
            continue;
        }

        try {
            Registration registration = Registration.fromFileString(line);
            em.addRegistration(registration);

Session session = em.findSessionById(registration.getSessionId());

if (session != null) {
    session.addRegistration(registration);
}

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid registration data: " + line);
        }
    }
}

public void loadPersons(EventManager em) {
    String data = loadData(personsFile);

    String[] lines = data.split("\n");

    for (String line : lines) {
        if (line.trim().isEmpty()) {
            continue;
        }

        try {
            Person person = Person.fromFileString(line);
            em.addPerson(person);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid person data: " + line);
        }
    }
}
}