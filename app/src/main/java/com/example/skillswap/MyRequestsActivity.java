package com.example.skillswap;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 * Activity to display all user's exchange requests (incoming and outgoing)
 */
public class MyRequestsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewRequests;
    private TextView tvEmpty;
    private Helper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_requests);

        dbHelper = new Helper(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        recyclerViewRequests = findViewById(R.id.recyclerViewRequests);
        tvEmpty = findViewById(R.id.tvEmpty);

        if (recyclerViewRequests != null) {
            recyclerViewRequests.setLayoutManager(new LinearLayoutManager(this));
        }

        loadRequests();
    }

    private void loadRequests() {
        String currentEmail = UserSession.getInstance().getEmail();
        if (currentEmail == null || currentEmail.isEmpty()) {
            showEmpty("Please login first");
            return;
        }

        List<Request> requests = dbHelper.getMyRequests(currentEmail);

        if (requests.isEmpty()) {
            showEmpty("No exchange requests yet.");
            return;
        }

        recyclerViewRequests.setVisibility(View.VISIBLE);
        RequestsAdapter adapter = new RequestsAdapter(this, requests);
        recyclerViewRequests.setAdapter(adapter);
        tvEmpty.setVisibility(View.GONE);
    }

    private void showEmpty(String message) {
        if (tvEmpty != null) {
            tvEmpty.setText(message);
            tvEmpty.setVisibility(View.VISIBLE);
        }
        if (recyclerViewRequests != null) {
            recyclerViewRequests.setVisibility(View.GONE);
        }
    }

    public void refreshRequests() {
        loadRequests();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRequests();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}