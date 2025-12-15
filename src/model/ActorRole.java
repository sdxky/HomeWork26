package model;

public class ActorRole {
    private String fullName;
    private String role;

    public ActorRole(String fullName, String role) {
        this.fullName = fullName;
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }
}