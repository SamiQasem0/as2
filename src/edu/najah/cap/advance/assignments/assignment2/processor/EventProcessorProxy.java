package edu.najah.cap.advance.assignments.assignment2.processor;

import edu.najah.cap.advance.assignments.assignment2.model.Event;
import edu.najah.cap.advance.assignments.assignment2.pool.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment2.pool.DBConnection;
import edu.najah.cap.advance.assignments.assignment2.security.PermissionChecker;

public class EventProcessorProxy implements EventProcessor {

    private final EventProcessorImpl realProcessor;

    public EventProcessorProxy(EventProcessorImpl realProcessor) {
        this.realProcessor = realProcessor;
    }

    @Override
    public void process(Event event) {

        if (!PermissionChecker.hasPermission(event.getType())) {
            System.out.println("Authorization failed for: " + event.getType());
            return;
        }

        DBConnection conn = ConnectionPool.getInstance().acquire();
        if (conn == null) return;

        realProcessor.process(event);

        ConnectionPool.getInstance().release(conn);
    }
}
