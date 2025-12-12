package edu.najah.cap.advance.assignments.assignment2.pool;

public class DBConnection {

    private final int id;
    private boolean inUse = false;

    public DBConnection(int id) {
        this.id = id;
    }

    public int getId() { return id; }
    public boolean isInUse() { return inUse; }
    public void setInUse(boolean inUse) { this.inUse = inUse; }
}
