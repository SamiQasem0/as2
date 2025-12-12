package edu.najah.cap.advance.assignments.assignment2.handler;

public class EventHandlerFactory {

    public static EventHandler getHandler(String type) {
        switch (type) {
            case "SECURITY": return new SecurityEventHandler();
            case "USER": return new UserEventHandler();
            case "SYSTEM": return new SystemEventHandler();
            default: return event -> {};
        }
    }
}
