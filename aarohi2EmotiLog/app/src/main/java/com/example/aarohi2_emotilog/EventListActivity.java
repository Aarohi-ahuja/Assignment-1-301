package com.example.aarohi2_emotilog;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

/**
 * Shows the list of logged emotions with timestamps.
 * Reads logs from MainActivity and displays them in a ListView.
 */
public class EventListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);

        ListView listView = findViewById(R.id.listViewLogs);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                MainActivity.logs
        );

        listView.setAdapter(adapter);
    }
}
