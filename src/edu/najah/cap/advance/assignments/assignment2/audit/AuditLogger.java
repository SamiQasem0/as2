package edu.najah.cap.advance.assignments.assignment2.audit;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public class AuditLogger {

    public void audit(Event event, String transformedData) {
        System.out.println("----- AUDIT LOG -----");
        System.out.println("Event ID   : " + event.getId());
        System.out.println("Type       : " + event.getType());
        System.out.println("Payload    : " + event.getPayload());
        System.out.println("Processed  : " + transformedData);
        System.out.println("----------------------");
    }
}
