package com.mycompany.eventmanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Graphical User Interface (Swing) for viewing events and sessions,
 * registering attendees into sessions, checking schedules, and viewing full sessions.
 */
public class EventGui extends JFrame {

    // Core business logic manager and file persistence manager
    private final EventManager em;
    private final FileManager fm;

    // Read-only table model displaying all events and their sessions
    private final DefaultTableModel sessionsModel = new DefaultTableModel(
            new String[] {"Event", "Date", "Session ID", "Title", "Speaker", "Time", "Seats"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    // Dropdowns and display areas used across the GUI tabs
    private final JComboBox<Item> attendeeBox = new JComboBox<>();
    private final JComboBox<Item> sessionBox = new JComboBox<>();
    private final JComboBox<Item> scheduleBox = new JComboBox<>();
    private final JTextArea scheduleArea = new JTextArea();
    private final JTextArea fullArea = new JTextArea();
    private final JLabel status = new JLabel(" ");

    /**
     * Helper wrapper storing an internal ID alongside the human-readable label
     * shown inside JComboBox dropdowns.
     */
    private static class Item {
        final String id, label;
        Item(String id, String label) { this.id = id; this.label = label; }
        @Override public String toString() { return label; }
    }

    // Launches the GUI window safely on the Swing Event Dispatch Thread (EDT)
    public static void show(EventManager em, FileManager fm) {
        SwingUtilities.invokeLater(() -> new EventGui(em, fm).setVisible(true));
    }

    /**
     * Initializes the main window, tabs, bottom status/refresh bar, and initial data load.
     */
    public EventGui(EventManager em, FileManager fm) {
        super("Event Management System");
        this.em = em;
        this.fm = fm;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 480);
        setLocationRelativeTo(null); // Center window on screen

        // Build main tabbed interface
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Events & Sessions", new JScrollPane(new JTable(sessionsModel)));
        tabs.addTab("Register", buildRegisterTab());
        tabs.addTab("My Schedule", buildScheduleTab());
        tabs.addTab("Full Sessions", buildFullTab());
        add(tabs, BorderLayout.CENTER);

        // Build bottom bar with status message and Refresh button
        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> refreshAll());
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(status, BorderLayout.CENTER);
        bottom.add(refresh, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        // Populate tables, dropdowns, and text areas with current data
        refreshAll();
    }

    // Builds the "Register" tab allowing an attendee to register for a selected session
    private JPanel buildRegisterTab() {
        JPanel p = new JPanel(new GridLayout(0, 1, 6, 6));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JButton go = new JButton("Register");

        go.addActionListener(e -> {
            Item a = (Item) attendeeBox.getSelectedItem();
            Item s = (Item) sessionBox.getSelectedItem();

            // Ensure both selections exist before attempting registration
            if (a == null || s == null) {
                status.setText("Pick an attendee and a session.");
                return;
            }

            // Attempt registration via EventManager; null means success, non-null is an error message
            String error = em.tryRegister(em.nextRegistrationId(), a.id, s.id);
            if (error == null) {
                fm.saveRegistrations(em); // Persist updated registrations to storage
                status.setText("Registered " + a.label + " in " + s.label);
                refreshAll(); // Update seat counts, schedule, and full sessions list
            } else {
                JOptionPane.showMessageDialog(this, error, "Cannot register", JOptionPane.WARNING_MESSAGE);
            }
        });

        p.add(new JLabel("Attendee:"));
        p.add(attendeeBox);
        p.add(new JLabel("Session:"));
        p.add(sessionBox);
        p.add(go);
        return p;
    }

    // Builds the "My Schedule" tab showing sessions registered by the chosen attendee
    private JPanel buildScheduleTab() {
        JPanel p = new JPanel(new BorderLayout(6, 6));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scheduleArea.setEditable(false);
        scheduleBox.addActionListener(e -> showSchedule());
        p.add(scheduleBox, BorderLayout.NORTH);
        p.add(new JScrollPane(scheduleArea), BorderLayout.CENTER);
        return p;
    }

    // Builds the "Full Sessions" tab displaying sessions that reached full capacity
    private JPanel buildFullTab() {
        JPanel p = new JPanel(new BorderLayout());
        fullArea.setEditable(false);
        p.add(new JScrollPane(fullArea), BorderLayout.CENTER);
        return p;
    }

    // Updates scheduleArea with all sessions belonging to the currently selected attendee
    private void showSchedule() {
        Item a = (Item) scheduleBox.getSelectedItem();
        StringBuilder sb = new StringBuilder();
        if (a != null) {
            for (Session s : em.getSessionsOfAttendee(a.id)) {
                Event e = em.findEventOfSession(s.getSessionId());
                sb.append(e.getName()).append(" | ").append(s.getTitle())
                  .append(" | ").append(e.getDate()).append(' ').append(s.getTimeSlot()).append('\n');
            }
            if (sb.length() == 0) {
                sb.append("No sessions registered.");
            }
        }
        scheduleArea.setText(sb.toString());
    }

    /**
     * Reloads all UI components from EventManager:
     * - clears and refills the Events & Sessions table
     * - rebuilds the sessions dropdown and full-sessions text
     * - rebuilds attendee dropdowns (filtering for Attendee instances) and refreshes the schedule view
     */
    private void refreshAll() {
        sessionsModel.setRowCount(0);
        sessionBox.removeAllItems();
        StringBuilder full = new StringBuilder();

        for (Event e : em.getEvents()) {
            for (Session s : e.getSessions()) {
                Person sp = em.findPersonById(s.getSpeakerId());
                sessionsModel.addRow(new Object[] {
                        e.getName(), e.getDate(), s.getSessionId(), s.getTitle(),
                        sp == null ? s.getSpeakerId() : sp.getName(), s.getTimeSlot(),
                        s.getRegisteredCount() + "/" + s.getCapacity()
                });
                sessionBox.addItem(new Item(s.getSessionId(), s.getTitle() + " (" + e.getName() + ", " + s.getTimeSlot() + ")"));

                if (s.isFull()) {
                    full.append(e.getName()).append(" | ").append(s.getTitle()).append(" (")
                        .append(s.getRegisteredCount()).append('/').append(s.getCapacity()).append(")\n");
                }
            }
        }
        fullArea.setText(full.length() == 0 ? "No full sessions." : full.toString());

        attendeeBox.removeAllItems();
        scheduleBox.removeAllItems();
        for (Person p : em.getPeople()) {
            if (p instanceof Attendee) {
                attendeeBox.addItem(new Item(p.getId(), p.getId() + " - " + p.getName()));
                scheduleBox.addItem(new Item(p.getId(), p.getId() + " - " + p.getName()));
            }
        }
        showSchedule();
    }
}
