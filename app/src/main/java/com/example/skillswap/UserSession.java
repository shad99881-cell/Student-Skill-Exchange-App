package com.example.skillswap;

public class UserSession {

    private static UserSession instance;

    private String fullName;
    private String email;
    private String universityId;
    private String role;
    private boolean isLoggedIn = false;

    private UserSession() {}

    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public void loginUser(String fullName, String email, String universityId, String role) {
        this.fullName = fullName;
        this.email = email;
        this.universityId = universityId;
        this.role = role;
        this.isLoggedIn = true;
    }

    /**
     * Updated method to return boolean for success status
     */
    public boolean updateProfile(String newFullName, String newUniversityId, String role) {
        if (newFullName == null || newFullName.trim().isEmpty()) {
            return false;
        }

        this.fullName = newFullName.trim();
        this.universityId = newUniversityId != null ? newUniversityId.trim() : "";
        this.role = role;

        return true;
    }

    public void logout() {
        this.fullName = null;
        this.email = null;
        this.universityId = null;
        this.role = null;
        this.isLoggedIn = false;
    }

    // Getters
    public String getFullName() { return fullName != null ? fullName : ""; }
    public String getEmail() { return email != null ? email : ""; }
    public String getUniversityId() { return universityId != null ? universityId : ""; }
    public String getRole() { return role != null ? role : ""; }
    public boolean isLoggedIn() { return isLoggedIn; }
}