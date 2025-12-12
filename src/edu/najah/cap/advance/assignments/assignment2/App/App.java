package edu.najah.cap.advance.assignments.assignment2.App;

import edu.najah.cap.advance.assignments.assignment2.dashboard.ConsoleDashboard;
import edu.najah.cap.advance.assignments.assignment2.logging.ConsoleLogger;
import edu.najah.cap.advance.assignments.assignment2.model.Event;
import edu.najah.cap.advance.assignments.assignment2.persistence.ConsoleDatabase;
import edu.najah.cap.advance.assignments.assignment2.processor.EventProcessorImpl;
import edu.najah.cap.advance.assignments.assignment2.processor.EventProcessorProxy;

public class App {

    public static void main(String[] args) {


        ConsoleDatabase database = new ConsoleDatabase();
        ConsoleDashboard dashboard = new ConsoleDashboard();
        ConsoleLogger logger = new ConsoleLogger();


        EventProcessorImpl realProcessor = new EventProcessorImpl(database, dashboard, logger);

        // إنشاء البروكسي المسؤول عن:
        // (permissions + connection pool + logging)
        EventProcessorProxy proxy = new EventProcessorProxy(realProcessor);


        Event e1 = new Event("USER", "user-click");
        e1.setEncrypt(true);
        e1.setAddMetadata(true);
        e1.setMetadata("u=42");

        proxy.process(e1);

        System.out.println("\n-----------------------------\n");


        Event e2 = new Event("SECURITY", "failed-login");
        e2.setCompress(true);

        proxy.process(e2);
    }
}
