package edu.najah.cap.advance.assignments.assignment2.logging;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public class ConsoleLogger implements Logger {
    @Override
    public void log(Event event) {
        System.out.println("[LOG] Processed event type " + event.getType());
    }
}
