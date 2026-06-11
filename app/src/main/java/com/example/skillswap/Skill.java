package com.example.skillswap;

/**
 * Model class representing a skill offered by a user
 */
public class Skill {
    private String id;
    private String skillName;
    private String category;
    private String level;
    private String ownerName;
    private String ownerEmail;
    private String description;
    private float rating;

    // Constructor for new skills (without id)
    public Skill(String skillName, String category, String level,
                 String ownerName, String ownerEmail, String description) {
        this.id = "0";
        this.skillName = skillName;
        this.category = category;
        this.level = level;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.description = description;
        this.rating = 0f;
    }

    // Full constructor for reading from database
    public Skill(String id, String skillName, String category, String level,
                 String ownerName, String ownerEmail, String description, float rating) {
        this.id = id;
        this.skillName = skillName;
        this.category = category;
        this.level = level;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.description = description;
        this.rating = rating;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getSkillName() { return skillName; }
    public String getCategory() { return category; }
    public String getLevel() { return level; }
    public String getOwnerName() { return ownerName; }
    public String getOwnerEmail() { return ownerEmail; }
    public String getDescription() { return description; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
}