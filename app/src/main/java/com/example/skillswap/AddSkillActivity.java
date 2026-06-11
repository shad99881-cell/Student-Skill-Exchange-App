package com.example.skillswap;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity for adding a new skill offered by the user
 */
public class AddSkillActivity extends AppCompatActivity {

    private EditText etSkillName, etCategory, etLevel, etDescription;
    private Button btnAddSkill;
    private Helper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_skill);

        dbHelper = new Helper(this);

        etSkillName = findViewById(R.id.etSkillName);
        etCategory = findViewById(R.id.etCategory);
        etLevel = findViewById(R.id.etLevel);
        etDescription = findViewById(R.id.etDescription);
        btnAddSkill = findViewById(R.id.btnAddSkill);

        btnAddSkill.setOnClickListener(v -> {
            String name = etSkillName.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String level = etLevel.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(category) || TextUtils.isEmpty(level)) {
                Toast.makeText(this, "Please fill Skill Name, Category and Level", Toast.LENGTH_SHORT).show();
                return;
            }

            Skill skill = new Skill(
                    name,
                    category,
                    level,
                    UserSession.getInstance().getFullName(),
                    UserSession.getInstance().getEmail(),
                    description.isEmpty() ? "No description provided" : description
            );

            long result = dbHelper.addSkill(skill);

            if (result > 0) {
                Toast.makeText(this, "Skill added successfully!", Toast.LENGTH_LONG).show();
                // Clear fields
                etSkillName.setText("");
                etCategory.setText("");
                etLevel.setText("");
                etDescription.setText("");
            } else {
                Toast.makeText(this, "Failed to add skill", Toast.LENGTH_SHORT).show();
            }
        });
    }
}