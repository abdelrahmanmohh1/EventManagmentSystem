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
fm.loadEvents(em);
fm.loadSessions(em);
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
        System.out.println("4. Back");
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

            default:
                System.out.println("Invalid Choice!");
        }

    } while (eventChoice != 4);

    break;
        case 2:
            System.out.println("Manage Sessions");
            break;
        case 3:
            System.out.println("Manage Attendees");
            break;
        case 4:
            System.out.println("Manage Speakers");
            break;
        case 5:
            System.out.println("Register for a Session ");
            break;
        case 6:
            System.out.println("View Attendee Schedule ");
            break;
        case 7:
            System.out.println("View Reports");
            break;
        case 8:
            fm.saveEvents(em);
            fm.saveSessions(em);
            System.out.println("Goodbye!");
            break;
        default :
            System.out.println("Invaild Choice!");
            
    }
}while (choice!=8);
    input.close();
}
    
    }
