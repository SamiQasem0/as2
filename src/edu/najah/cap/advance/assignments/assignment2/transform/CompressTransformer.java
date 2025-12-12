package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public class CompressTransformer implements Transformer {
    @Override
    public String transform(String data, Event event) {
        return event.isCompress() ? "CMP(" + data + ")" : data;
    }
}
