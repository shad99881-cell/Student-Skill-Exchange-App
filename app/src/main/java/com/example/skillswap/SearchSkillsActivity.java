package com.example.skillswap;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/**
 * Activity to search skills with real-time filtering
 */
public class SearchSkillsActivity extends AppCompatActivity {

    private EditText etSearch;
    private RecyclerView recyclerView;
    private SkillAdapter skillAdapter;
    private Helper dbHelper;
    private List<Skill> allSkills = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_skills);

        dbHelper = new Helper(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            getSupportActionBar().setTitle("Search Skills");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etSearch = findViewById(R.id.etSearch);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadAllSkills();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSkills(s.toString().trim());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadAllSkills() {
        allSkills.clear();
        allSkills.addAll(dbHelper.getAllSkills());

        skillAdapter = new SkillAdapter(this, new ArrayList<>(allSkills));
        recyclerView.setAdapter(skillAdapter);
    }

    private void filterSkills(String query) {
        if (skillAdapter == null) return;

        List<Skill> filteredList = new ArrayList<>();

        if (query.isEmpty()) {
            filteredList.addAll(allSkills);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Skill skill : allSkills) {
                if (skill.getSkillName().toLowerCase().contains(lowerQuery) ||
                        skill.getCategory().toLowerCase().contains(lowerQuery) ||
                        skill.getDescription().toLowerCase().contains(lowerQuery)) {
                    filteredList.add(skill);
                }
            }
        }

        skillAdapter.updateList(filteredList);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAllSkills();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}