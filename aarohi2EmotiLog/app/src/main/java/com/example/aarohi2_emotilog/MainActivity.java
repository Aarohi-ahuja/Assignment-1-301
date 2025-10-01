package com.example.aarohi2_emotilog;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/**
 * Main screen of the app.
 * Handles UI buttons, logs emotions with timestamps, and
 * provides access to EventListActivity and SummaryActivity.
 */
public class MainActivity extends AppCompatActivity {

    public static ArrayList<String> logs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHappy = findViewById(R.id.btnHappy);
        Button btnSad = findViewById(R.id.btnSad);
        Button btnExcited = findViewById(R.id.btnExcited);
        Button btnAngry = findViewById(R.id.btnAngry);
        Button btnGrateful = findViewById(R.id.btnGrateful);
        Button btnCalm = findViewById(R.id.btnCalm);
        Button btnViewLogs = findViewById(R.id.btnViewLogs);
        Button btnSummary = findViewById(R.id.btnSummary);

        btnHappy.setOnClickListener(v -> logEmotion("Happy"));
        btnSad.setOnClickListener(v -> logEmotion("Sad"));
        btnExcited.setOnClickListener(v -> logEmotion("Bored"));
        btnAngry.setOnClickListener(v -> logEmotion("Annoyed"));
        btnGrateful.setOnClickListener(v -> logEmotion("Sleepy"));
        btnCalm.setOnClickListener(v -> logEmotion("Love"));

        btnViewLogs.setOnClickListener(v -> {
            startActivity(new android.content.Intent(MainActivity.this, EventListActivity.class));
        });

        btnSummary.setOnClickListener(v -> {
            startActivity(new android.content.Intent(MainActivity.this, SummaryActivity.class));
        });
    }

    private void logEmotion(String emotion) {
        // timestamp
        String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                .format(new Date());

        String entry = emotion + " at " + time;
        logs.add(entry);

        Toast.makeText(this, "Logged: " + entry, Toast.LENGTH_SHORT).show();
    }
}
