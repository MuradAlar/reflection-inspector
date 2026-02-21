package org;

public class SecretUser {
    private String username = "Agent_Java";
    private String password = "SuperSecretPassword123";
    private int accessLevel = 9;

    public void login() {
        System.out.println("Attempting login for: " + username);
        if (accessLevel > 0) {
            System.out.println("Access GRANTED (Level " + accessLevel + ")");
        } else {
            System.out.println("Access DENIED (Level " + accessLevel + ")");
        }
    }

    //method our Inspector should find and trigger
    public void reset() {
        System.out.println(">> SYSTEM: Reset method was triggered by Reflection!");
        this.accessLevel = 0;
    }

    public void printStatus() {
        System.out.println("User " + username + " has access level: " + accessLevel);
    }
}