package com.example.skillswap;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/**
 * Database Helper class - Manages all database operations for the app
 */
public class Helper extends SQLiteOpenHelper {

    private static final String DB_NAME = "SkillSwapDB";
    private static final int DB_VERSION = 8;   // Increased version to update database

    public Helper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users Table
        db.execSQL("CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "fullName TEXT, " +
                "email TEXT UNIQUE, " +
                "universityId TEXT, " +
                "password TEXT, " +
                "role TEXT)");

        // Skills Table
        db.execSQL("CREATE TABLE IF NOT EXISTS skills (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "skillName TEXT NOT NULL, " +
                "category TEXT, " +
                "level TEXT, " +
                "ownerName TEXT, " +
                "ownerEmail TEXT, " +
                "description TEXT, " +
                "rating REAL DEFAULT 0)");

        // Requests Table
        db.execSQL("CREATE TABLE IF NOT EXISTS requests (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "skillName TEXT, " +
                "requesterName TEXT, " +
                "requesterEmail TEXT, " +
                "ownerName TEXT, " +
                "ownerEmail TEXT, " +
                "dateTime TEXT, " +
                "status TEXT DEFAULT 'Pending')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop and recreate tables when version changes
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS skills");
        db.execSQL("DROP TABLE IF EXISTS requests");
        onCreate(db);
    }

    // ======================= User Methods =======================

    public long registerUser(String fullName, String email, String universityId, String password, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fullName", fullName);
        values.put("email", email);
        values.put("universityId", universityId);
        values.put("password", password);
        values.put("role", role);
        return db.insert("users", null, values);
    }

    public boolean checkLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email = ? AND password = ?",
                new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public User getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email = ?", new String[]{email});
        if (cursor.moveToFirst()) {
            User user = new User(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
            );
            cursor.close();
            return user;
        }
        cursor.close();
        return null;
    }

    /**
     * NEW: Update user profile in database
     */
    public boolean updateUserProfile(String email, String newFullName, String newUniversityId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fullName", newFullName);
        values.put("universityId", newUniversityId);

        int rowsAffected = db.update("users", values, "email = ?", new String[]{email});
        return rowsAffected > 0;
    }

    // ======================= Skill Methods =======================

    public long addSkill(Skill skill) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("skillName", skill.getSkillName());
        values.put("category", skill.getCategory());
        values.put("level", skill.getLevel());
        values.put("ownerName", skill.getOwnerName());
        values.put("ownerEmail", skill.getOwnerEmail());
        values.put("description", skill.getDescription());
        values.put("rating", skill.getRating());
        return db.insert("skills", null, values);
    }

    public List<Skill> getAllSkills() {
        List<Skill> skills = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM skills ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Skill skill = new Skill(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getFloat(7)
                );
                skills.add(skill);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return skills;
    }

    public List<Skill> getMySkills(String userEmail) {
        List<Skill> skills = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM skills WHERE ownerEmail = ? ORDER BY id DESC",
                new String[]{userEmail});

        if (cursor.moveToFirst()) {
            do {
                Skill skill = new Skill(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getFloat(7)
                );
                skills.add(skill);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return skills;
    }

    public void updateSkillRating(String skillId, float rating) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("rating", rating);
        db.update("skills", values, "id = ?", new String[]{skillId});
    }

    // ======================= Request Methods =======================

    public long addRequest(Request request) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("skillName", request.getSkillName());
        values.put("requesterName", request.getRequesterName());
        values.put("requesterEmail", request.getRequesterEmail());
        values.put("ownerName", request.getOwnerName());
        values.put("ownerEmail", request.getOwnerEmail());
        values.put("dateTime", request.getDateTime());
        values.put("status", request.getStatus());
        return db.insert("requests", null, values);
    }

    public List<Request> getMyRequests(String userEmail) {
        List<Request> requests = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM requests WHERE requesterEmail = ? OR ownerEmail = ? ORDER BY id DESC",
                new String[]{userEmail, userEmail}
        );

        if (cursor.moveToFirst()) {
            do {
                Request request = new Request(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getString(7)
                );
                requests.add(request);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return requests;
    }

    public void updateRequestStatus(int requestId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("status", newStatus);
        db.update("requests", values, "id = ?", new String[]{String.valueOf(requestId)});
    }
}