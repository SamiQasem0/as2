package edu.najah.cap.advance.assignments.assignment2.persistence;

public class ConsoleDatabase implements Database {
    @Override
    public void save(String id, String data) {
        System.out.println("[DB] Saved " + id + ":" + data);
    }
}
