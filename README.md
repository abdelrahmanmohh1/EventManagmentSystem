# Event Management System

Console (and optional Swing GUI) application in Java for managing events, sessions, speakers and
attendees, with registration, capacity limits, schedule-conflict checks and text-file persistence.
Built with OOP: inheritance (`Person` -> `Attendee`, `Speaker`, `Organizer`), composition
(`Event` contains `Session`s), associations (`Registration` links attendees and sessions) and
polymorphism (each role returns its own menu).

## Run

Requires JDK 11 or newer.

```bash
javac -d out *.java
java -cp out com.mycompany.eventmanagementsystem.Main        # console app
java -cp out com.mycompany.eventmanagementsystem.Main gui    # Swing GUI
```

Run these commands in the folder that contains the `.java` files. Data files
(`persons.txt`, `events.txt`, `sessions.txt`, `registrations.txt`) are created in the folder you
run from.

First run: log in with ID `ORG1` (default organizer). Organizers add speakers, attendees, events and
sessions; attendees can also sign up themselves from the start screen.

## Features

- Events, sessions, attendees, speakers: create, list, search
- Registration with capacity check, duplicate check and **schedule-conflict check**
- Role-based login: **Organizer**, **Attendee**, **Speaker** menus
- Reports: personal schedule, full sessions, available sessions, most popular sessions,
  speaker's sessions with counts, totals, registrations per session, session keyword search
- Venue and speaker double-booking check when adding sessions
- File persistence (loaded at start, saved after every change)
- Swing GUI: view events/sessions, register attendees, view schedules and full sessions

## Files

| File | Role |
| --- | --- |
| `Person`, `Attendee`, `Speaker`, `Organizer` | inheritance hierarchy |
| `Event`, `Session`, `Registration` | domain model |
| `EventManager` | business rules and reports |
| `FileManager` | text-file save/load |
| `ConsoleUI`, `RoleMenu`, `OrganizerMenu`, `AttendeeMenu`, `SpeakerMenu`, `ConsoleInput` | console interface |
| `EventGui` | Swing GUI |
| `Validation` | shared input checks |
| `Main` | entry point |
