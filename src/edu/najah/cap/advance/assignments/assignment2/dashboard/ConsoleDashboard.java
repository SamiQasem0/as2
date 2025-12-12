package edu.najah.cap.advance.assignments.assignment2.dashboard;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public class ConsoleDashboard implements Dashboard {
    @Override
    public void updateMetrics(Event e) {
        System.out.println("[Dashboard] updated metrics for event");
    }
}
