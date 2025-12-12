package edu.najah.cap.advance.assignments.assignment2.processor;

import edu.najah.cap.advance.assignments.assignment2.dashboard.Dashboard;
import edu.najah.cap.advance.assignments.assignment2.handler.EventHandler;
import edu.najah.cap.advance.assignments.assignment2.handler.EventHandlerFactory;
import edu.najah.cap.advance.assignments.assignment2.logging.Logger;
import edu.najah.cap.advance.assignments.assignment2.model.Event;
import edu.najah.cap.advance.assignments.assignment2.persistence.Database;
import edu.najah.cap.advance.assignments.assignment2.transform.*;

public class EventProcessorImpl implements EventProcessor {

    private final Database db;
    private final Dashboard dashboard;
    private final Logger logger;

    private final Transformer[] transformers = {
            new EncryptTransformer(),
            new CompressTransformer(),
            new MetadataTransformer()
    };

    public EventProcessorImpl(Database db, Dashboard dashboard, Logger logger) {
        this.db = db;
        this.dashboard = dashboard;
        this.logger = logger;
    }

    @Override
    public void process(Event event) {

        if (event.getPayload() == null || event.getPayload().isEmpty()) {
            System.out.println("Invalid Event");
            return;
        }

        dashboard.updateMetrics(event);
        logger.log(event);

        String data = event.getPayload();
        for (Transformer t : transformers) {
            data = t.transform(data, event);
        }

        event.setId(System.currentTimeMillis() + "-" + Math.abs(data.hashCode()));
        db.save(event.getId(), data);

        EventHandler handler = EventHandlerFactory.getHandler(event.getType());
        handler.handle(event);
    }
}
