package com.example.skillswap;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.Calendar;
import java.util.Locale;

/**
 * Activity for sending exchange request for a specific skill
 */
public class ExchangeRequestActivity extends AppCompatActivity {

    private Button btnChooseDateTime, btnSendRequest;
    private String skillName = "";
    private String ownerName = "";
    private String ownerEmail = "";
    private String chosenDateTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exchange_request);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            getSupportActionBar().setTitle("Exchange Request");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnChooseDateTime = findViewById(R.id.btnChooseDate);
        btnSendRequest = findViewById(R.id.btnSendRequest);

        // Get data passed from Skill item
        skillName = getIntent().getStringExtra("skillName");
        ownerName = getIntent().getStringExtra("ownerName");
        ownerEmail = getIntent().getStringExtra("ownerEmail");

        // Button listeners
        if (btnChooseDateTime != null) {
            btnChooseDateTime.setOnClickListener(v -> showDateTimePicker());
        }

        if (btnSendRequest != null) {
            btnSendRequest.setOnClickListener(v -> sendExchangeRequest());
        }
    }

    private void showDateTimePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePicker = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    TimePickerDialog timePicker = new TimePickerDialog(this,
                            (timeView, hourOfDay, minute) -> {
                                chosenDateTime = String.format(Locale.getDefault(),
                                        "%02d/%02d/%04d %02d:%02d",
                                        dayOfMonth, month + 1, year, hourOfDay, minute);
                                btnChooseDateTime.setText("Selected: " + chosenDateTime);
                            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
                    timePicker.show();
                }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePicker.show();
    }

    private void sendExchangeRequest() {
        if (chosenDateTime.isEmpty()) {
            Toast.makeText(this, "Please choose date and time first!", Toast.LENGTH_SHORT).show();
            return;
        }

        UserSession session = UserSession.getInstance();
        if (session.getEmail() == null || session.getEmail().isEmpty()) {
            Toast.makeText(this, "Session expired. Please login again.", Toast.LENGTH_SHORT).show();
            return;
        }

        Request request = new Request(
                skillName,
                session.getFullName(),
                session.getEmail(),
                ownerName,
                ownerEmail,
                chosenDateTime,
                "Pending"
        );

        Helper dbHelper = new Helper(this);
        long result = dbHelper.addRequest(request);

        if (result > 0) {
            Toast.makeText(this, "Request Sent Successfully! ✅", Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to send request", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}