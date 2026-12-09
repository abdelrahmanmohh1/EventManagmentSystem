/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author i Tech
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
Scanner input=new Scanner(System.in);
FileManager fm = new FileManager();
EventManager em = new EventManager();
fm.loadPersons(em);
fm.loadEvents(em);
fm.loadSessions(em);
fm.loadRegistrations(em);
int choice;
do{
    System.out.println("Event Management System");
    
    
    
    System.out.println("1.Manage Events");
    System.out.println("2.Manage Sessions");
    System.out.println("3.Manage Attendees");
    System.out.println("4.Manage Speakers");
    System.out.println("5.Register for a Session ");
    System.out.println("6.View Attendee Schedule ");
    System.out.println("7.View Reports");
    System.out.println("8.Exit");
    System.out.println("Enter Your Choice");
    choice=input.nextInt();
    switch(choice){
       case 1:
    int eventChoice;

    do {
        System.out.println(" Manage Events ");
        System.out.println("1. Add Event");
        System.out.println("2. View Events");
        System.out.println("3. Add Session");
        System.out.println("4. Search Event");
        System.out.println("5. Back");
        System.out.println("Enter Your Choice:");

        eventChoice = input.nextInt();

        switch (eventChoice) {
            case 1:
    input.nextLine();

    System.out.println("Enter Event ID:");
    String eventId = input.nextLine();

    System.out.println("Enter Event Name:");
    String eventName = input.nextLine();

    System.out.println("Enter Event Date:");
    String eventDate = input.nextLine();

    System.out.println("Enter Event Location:");
    String eventLocation = input.nextLine();

    Event event = new Event(eventId, eventName, eventDate, eventLocation);

    if (em.findEventById(eventId) == null) {
    em.addEvent(event);
    fm.saveEvents(em);
    System.out.println("Event Added Successfully!");
} else {
    System.out.println("Event ID already exists!");
}
    break;

            case 2:
         em.listEvents();
          break;

            case 3:
    input.nextLine();

    System.out.println("Enter Event ID:");
    String selectedEventId = input.nextLine();

      Event selectedEvent = em.findEventById(selectedEventId);

    if (selectedEvent == null) {
        System.out.println("Event not found.");
        break;
    }
     System.out.println("Enter Session ID:");
     String sessionId = input.nextLine();
     if (em.findSessionById(sessionId) != null) {
      System.out.println("Session ID already exists!");
      break;
    }
     System.out.println("Enter Session Title:");
     String sessionTitle = input.nextLine();

     System.out.println("Enter Speaker ID:");
String speakerId = input.nextLine();

Person selectedSpeaker = em.findPersonById(speakerId);

if (!(selectedSpeaker instanceof Speaker)) {
    System.out.println("Speaker not found!");
    break;
}

     System.out.println("Enter Time Slot:");
     String timeSlot = input.nextLine();

     System.out.println("Enter Capacity:");
     int capacity = input.nextInt();
     if (capacity <= 0) {
    System.out.println("Capacity must be greater than zero!");
    break;
    }
     input.nextLine();
     Session session = new Session(
    sessionId,
    sessionTitle,
    speakerId,
    timeSlot,
    capacity
);

if (em.addSessionToEvent(selectedEventId, session)) {
    fm.saveSessions(em);
    System.out.println("Session Added Successfully!");
} else {
    System.out.println("Could not add session.");
}
    break;
case 4:
    input.nextLine();

    System.out.println("Search Event");
    System.out.println("1. Search by ID");
    System.out.println("2. Search by Name");
    System.out.print("Enter your choice: ");

    int searchChoice = input.nextInt();
    input.nextLine();

    Event foundEvent = null;

    if (searchChoice == 1) {
        System.out.print("Enter Event ID: ");
        String searchId = input.nextLine();
        foundEvent = em.findEventById(searchId);

    } else if (searchChoice == 2) {
        System.out.print("Enter Event Name: ");
        String searchName = input.nextLine();
        foundEvent = em.findEventByName(searchName);

    } else {
        System.out.println("Invalid Choice!");
        break;
    }

    if (foundEvent != null) {
        System.out.println(foundEvent);
    } else {
        System.out.println("Event not found.");
    }
    break;
    case 5:
    break;
            default:
                System.out.println("Invalid Choice!");
        }

    } while (eventChoice != 5);

    break;
        
case 2:
    int sessionChoice;

    do {
        System.out.println("Manage Sessions");
        System.out.println("1. View All Sessions");
        System.out.println("2. View Sessions of an Event");
        System.out.println("3. View Attendees in a Session");
        System.out.println("4. View Available Sessions");
        System.out.println("5. Back");
        System.out.print("Enter Your Choice: ");

        sessionChoice = input.nextInt();

        switch (sessionChoice) {

            case 1:
                em.listAllSessions();
                break;

            case 2:
                input.nextLine();

                System.out.print("Enter Event ID: ");
                String eventId = input.nextLine();

                em.listSessionsForEvent(eventId);
                break;

            case 3:
                input.nextLine();

                System.out.print("Enter Session ID: ");
                String sessionId = input.nextLine();

                em.listAttendeesInSession(sessionId);
                break;

            case 4:
                input.nextLine();

                System.out.print("Enter Event ID: ");
                String selectedEventId = input.nextLine();

                em.printAvailableSessionsForEvent(selectedEventId);
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice!");
        }

    } while (sessionChoice != 5);

    break;

        case 3:
    int attendeeChoice;

    do {
        System.out.println("Manage Attendees");
        System.out.println("1. Add Attendee");
        System.out.println("2. View Attendees");
        System.out.println("3. Search Attendee");
        System.out.println("4. Back");
        System.out.print("Enter Your Choice: ");

        attendeeChoice = input.nextInt();

        switch (attendeeChoice) {

    case 1:
        input.nextLine();

        System.out.print("Enter Attendee ID: ");
String attendeeId = input.nextLine();

if (em.findPersonById(attendeeId) != null) {
    System.out.println("Attendee ID already exists!");
    break;
}

        System.out.print("Enter Attendee Name: ");
        String attendeeName = input.nextLine();

        System.out.print("Enter Attendee Email: ");
        String attendeeEmail = input.nextLine();

        Attendee attendee = new Attendee(
            attendeeId, attendeeName, attendeeEmail
        );

        em.addPerson(attendee);
        fm.savePersons(em);

        System.out.println("Attendee added successfully!");
        break;

    case 2:
        em.listAttendees();
        break;

    case 3:
        input.nextLine();

        System.out.println("Search Attendee");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter Your Choice: ");

        int searchChoice = input.nextInt();
        input.nextLine();

        Person foundAttendee = null;

        if (searchChoice == 1) {
            System.out.print("Enter Attendee ID: ");
            String searchId = input.nextLine();

            Person person = em.findPersonById(searchId);

            if (person instanceof Attendee) {
                foundAttendee = person;
            }

        } else if (searchChoice == 2) {
            System.out.print("Enter Attendee Name: ");
            String searchName = input.nextLine();

            foundAttendee = em.findAttendeeByName(searchName);

        } else {
            System.out.println("Invalid Choice!");
            break;
        }

        if (foundAttendee != null) {
            System.out.println(foundAttendee);
        } else {
            System.out.println("Attendee not found.");
        }
        break;

        case 4:
        break;

    default:
        System.out.println("Invalid Choice!");
        }

    } while (attendeeChoice != 4);

    break;


            
        
case 4:
    int speakerChoice;

    do {
        System.out.println("Manage Speakers");
        System.out.println("1. Add Speaker");
        System.out.println("2. View Speakers");
        System.out.println("3. Search Speaker");
        System.out.println("4. Back");
        System.out.print("Enter Your Choice: ");

        speakerChoice = input.nextInt();

        switch (speakerChoice) {

            case 1:
                input.nextLine();

                System.out.print("Enter Speaker ID: ");
                String speakerId = input.nextLine();

                if (em.findPersonById(speakerId) != null) {
                    System.out.println("Speaker ID already exists!");
                    break;
                }

                System.out.print("Enter Speaker Name: ");
                String speakerName = input.nextLine();

                System.out.print("Enter Speaker Email: ");
                String speakerEmail = input.nextLine();

                System.out.print("Enter Speaker Bio: ");
                String bio = input.nextLine();

                System.out.print("Enter Speaker Affiliation: ");
                String affiliation = input.nextLine();

                Speaker speaker = new Speaker(
                    speakerId,
                    speakerName,
                    speakerEmail,
                    bio,
                    affiliation
                );

                em.addPerson(speaker);
                fm.savePersons(em);

                System.out.println("Speaker added successfully!");
                break;

            case 2:
                boolean foundSpeaker = false;

                for (Person person : em.getPeople()) {
                    if (person instanceof Speaker) {
                        System.out.println(person);
                        foundSpeaker = true;
                    }
                }

                if (!foundSpeaker) {
                    System.out.println("No speakers found.");
                }
                break;

            case 3:
                input.nextLine();

                System.out.println("Search Speaker");
                System.out.println("1. Search by ID");
                System.out.println("2. Search by Name");
                System.out.print("Enter Your Choice: ");

                int searchChoice = input.nextInt();
                input.nextLine();

                Person found = null;

                if (searchChoice == 1) {
                    System.out.print("Enter Speaker ID: ");
                    String searchId = input.nextLine();

                    Person person = em.findPersonById(searchId);

                    if (person instanceof Speaker) {
                        found = person;
                    }

                } else if (searchChoice == 2) {
                    System.out.print("Enter Speaker Name: ");
                    String searchName = input.nextLine();

                    for (Person person : em.getPeople()) {
                        if (person instanceof Speaker &&
                            person.getName().equalsIgnoreCase(searchName)) {
                            found = person;
                            break;
                        }
                    }

                } else {
                    System.out.println("Invalid Choice!");
                    break;
                }

                if (found != null) {
                    System.out.println(found);
                } else {
                    System.out.println("Speaker not found.");
                }
                break;

            case 4:
                break;

            default:
                System.out.println("Invalid Choice!");
        }

    } while (speakerChoice != 4);

    break;

        case 5:
    System.out.println("Register for a Session");
     input.nextLine();
    System.out.print("Enter Registration ID: ");
    String registrationId = input.nextLine();

    System.out.print("Enter Attendee ID: ");
    String registeredAttendeeId = input.nextLine();
    System.out.print("Enter Session ID: ");
    String sessionId = input.nextLine();

    boolean registered = em.registerAttendee(
    registrationId, registeredAttendeeId, sessionId
);

    if (registered) {
        fm.saveRegistrations(em);
        System.out.println("Registration successful!");
    }

    break;
        case 6:
    System.out.println("View Attendee Schedule");

    input.nextLine();

    System.out.print("Enter Attendee ID: ");
    String scheduleAttendeeId = input.nextLine();

    em.printPersonalSchedule(scheduleAttendeeId);
    break;
        case 7:
    System.out.println("View Reports");
    em.printFullSessionsReport();
    break;
        case 8:
            fm.savePersons(em);
            fm.saveEvents(em);
            fm.saveSessions(em);
            fm.saveRegistrations(em);
            System.out.println("Goodbye!");
            break;
        default :
            System.out.println("Invaild Choice!");
            
    }
}while (choice!=8);
    input.close();
}
    
    }
