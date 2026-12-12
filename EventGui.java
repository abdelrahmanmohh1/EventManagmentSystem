package com.mycompany.eventmanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EventGui extends JFrame {

    private final EventManager em;
    private final FileManager fm;

    private final DefaultTableModel sessionsModel = new DefaultTableModel(
            new String[] {"Event", "Date", "Session ID", "Title", "Speaker", "Time", "Seats"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JComboBox<Item> attendeeBox = new JComboBox<>();
    private final JComboBox<Item> sessionBox = new JComboBox<>();
    private final JComboBox<Item> scheduleBox = new JComboBox<>();
    private final JTextArea scheduleArea = new JTextArea();
    private final JTextArea fullArea = new JTextArea();
    private final JLabel status = new JLabel(" ");

    private static class Item {
        final String id, label;
        Item(String id, String label) { this.id = id; this.label = label; }
        @Override public String toString() { return label; }
    }

    public static void show(EventManager em, FileManager fm) {
        SwingUtilities.invokeLater(() -> new EventGui(em, fm).setVisible(true));
    }

    public EventGui(EventManager em, FileManager fm) {
        super("Event Management System");
        this.em = em;
        this.fm = fm;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 480);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Events & Sessions", new JScrollPane(new JTable(sessionsModel)));
        tabs.addTab("Register", buildRegisterTab());
        tabs.addTab("My Schedule", buildScheduleTab());
        tabs.addTab("Full Sessions", buildFullTab());
        add(tabs, BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> refreshAll());
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(status, BorderLayout.CENTER);
        bottom.add(refresh, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        refreshAll();
    }

    private JPanel buildRegisterTab() {
        JPanel p = new JPanel(new GridLayout(0, 1, 6, 6));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JButton go = new JButton("Register");
        go.addActionListener(e -> {
            Item a = (Item) attendeeBox.getSelectedItem();
            Item s = (Item) sessionBox.getSelectedItem();
            if (a == null || s == null) {
                status.setText("Pick an attendee and a session.");
                return;
            }
            String error = em.tryRegister(em.nextRegistrationId(), a.id, s.id);
            if (error == null) {
                fm.saveRegistrations(em);
                status.setText("Registered " + a.label + " in " + s.label);
                refreshAll();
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

    private JPanel buildScheduleTab() {
        JPanel p = new JPanel(new BorderLayout(6, 6));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scheduleArea.setEditable(false);
        scheduleBox.addActionListener(e -> showSchedule());
        p.add(scheduleBox, BorderLayout.NORTH);
        p.add(new JScrollPane(scheduleArea), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildFullTab() {
        JPanel p = new JPanel(new BorderLayout());
        fullArea.setEditable(false);
        p.add(new JScrollPane(fullArea), BorderLayout.CENTER);
        return p;
    }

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

    private void refreshAll() {
        sessionsModel.setRowCount(0);
        sessionBox.removeAllItems();
        StringBuilder full = new StringBuilder();
        for (Event e : em.getEvents()) {
            for (Session s : e.getSessions()) {
                Person sp = em.findPersonById(s.getSpeakerId());
                sessionsModel.addRow(new Object[] {e.getName(), e.getDate(), s.getSessionId(), s.getTitle(),
                        sp == null ? s.getSpeakerId() : sp.getName(), s.getTimeSlot(),
                        s.getRegisteredCount() + "/" + s.getCapacity()});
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
