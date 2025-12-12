package edu.najah.cap.advance.assignments.assignment2.pool;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {

    private static final int MAX = 5;
    private static ConnectionPool instance;
    private final List<DBConnection> pool;

    private ConnectionPool() {
        pool = new ArrayList<>();
        for (int i = 1; i <= MAX; i++) {
            pool.add(new DBConnection(i));
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (instance == null) instance = new ConnectionPool();
        return instance;
    }

    public synchronized DBConnection acquire() {
        for (DBConnection c : pool) {
            if (!c.isInUse()) {
                c.setInUse(true);
                System.out.println("Connection opened | ID = " + c.getId());
                return c;
            }
        }
        System.out.println("No available connections");
        return null;
    }

    public synchronized void release(DBConnection c) {
        c.setInUse(false);
        System.out.println("Connection closed | ID = " + c.getId());
    }
}
