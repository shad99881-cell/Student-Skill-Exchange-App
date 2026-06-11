package com.example.skillswap;

/**
 * Model class representing an exchange request
 */
public class Request {

    private int id;
    private String skillName;
    private String requesterName;
    private String requesterEmail;
    private String ownerName;
    private String ownerEmail;
    private String dateTime;
    private String status;

    public Request(int id, String skillName, String requesterName, String requesterEmail,
                   String ownerName, String ownerEmail, String dateTime, String status) {
        this.id = id;
        this.skillName = skillName;
        this.requesterName = requesterName;
        this.requesterEmail = requesterEmail;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.dateTime = dateTime;
        this.status = status;
    }

    public Request(String skillName, String requesterName, String requesterEmail,
                   String ownerName, String ownerEmail, String dateTime, String status) {
        this(0, skillName, requesterName, requesterEmail, ownerName, ownerEmail, dateTime, status);
    }

    // Getters
    public int getId() { return id; }
    public String getSkillName() { return skillName; }
    public String getRequesterName() { return requesterName; }
    public String getRequesterEmail() { return requesterEmail; }
    public String getOwnerName() { return ownerName; }
    public String getOwnerEmail() { return ownerEmail; }
    public String getDateTime() { return dateTime; }
    public String getStatus() { return status != null ? status : "Pending"; }

    public String getPartnerName() {
        return requesterName.equals(UserSession.getInstance().getFullName())
                ? ownerName : requesterName;
    }
}