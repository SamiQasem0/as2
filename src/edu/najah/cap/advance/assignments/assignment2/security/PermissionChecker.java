package edu.najah.cap.advance.assignments.assignment2.security;

public class PermissionChecker {

    public static boolean hasPermission(String role) {
        return !"guest".equals(role);
    }
}
