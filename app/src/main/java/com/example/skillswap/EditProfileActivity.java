package com.example.skillswap;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

/**
 * Edit Profile Activity - Fully fixed with database persistence
 */
public class EditProfileActivity extends AppCompatActivity {

    private EditText etFullName, etUniversityId;
    private Button btnSave;
    private UserSession session;
    private Helper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        session = UserSession.getInstance();
        dbHelper = new Helper(this);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Edit Profile");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Initialize Views
        etFullName = findViewById(R.id.etFullName);
        etUniversityId = findViewById(R.id.etUniversityId);
        btnSave = findViewById(R.id.btnSave);

        // Pre-fill current user data
        if (etFullName != null) {
            etFullName.setText(session.getFullName());
        }
        if (etUniversityId != null) {
            etUniversityId.setText(session.getUniversityId());
        }

        // Save Button Click Listener
        btnSave.setOnClickListener(v -> {
            String newName = etFullName.getText().toString().trim();
            String newUnivId = etUniversityId.getText().toString().trim();

            if (TextUtils.isEmpty(newName)) {
                Toast.makeText(this, "Name cannot be empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            String currentEmail = session.getEmail();

            // Update in Database
            boolean dbUpdated = dbHelper.updateUserProfile(currentEmail, newName, newUnivId);

            // Update in Session
            boolean sessionUpdated = session.updateProfile(newName, newUnivId, session.getRole());

            if (dbUpdated && sessionUpdated) {
                Toast.makeText(this, "Profile Updated Successfully! ✅", Toast.LENGTH_LONG).show();
                finish(); // Return to Profile Fragment
            } else {
                Toast.makeText(this, "Failed to update profile", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}