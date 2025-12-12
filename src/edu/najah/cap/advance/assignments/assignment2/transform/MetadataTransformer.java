package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.model.Event;

public class MetadataTransformer implements Transformer {
    @Override
    public String transform(String data, Event event) {
        return event.isAddMetadata()
                ? "META(" + event.getMetadata() + ")::" + data
                : data;
    }
}
