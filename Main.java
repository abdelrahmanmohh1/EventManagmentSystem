package com.mycompany.eventmanagementsystem;

public class Main {
    public static void main(String[] args) {
        FileManager fm = new FileManager();
        EventManager em = new EventManager();
        fm.loadAll(em);

        if (args.length > 0 && args[0].equalsIgnoreCase("gui")) {
            EventGui.show(em, fm);
        } else {
            new ConsoleUI(em, fm).run();
        }
    }
}
