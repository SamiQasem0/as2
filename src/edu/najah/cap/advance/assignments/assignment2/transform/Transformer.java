package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public interface Transformer {
    String transform(String data, Event event);
}
