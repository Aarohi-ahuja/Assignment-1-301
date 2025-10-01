package com.example.aarohi2_emotilog;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Shows a summary of logged emotions.
 * Counts how many times each emotion was logged
 * and displays the totals in a ListView.
 */
public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        ListView listView = findViewById(R.id.listViewSummary);

        HashMap<String, Integer> counts = new HashMap<>();
        for (String log : MainActivity.logs) {
            String emotion = log.split(" at ")[0];
            counts.put(emotion, counts.getOrDefault(emotion, 0) + 1);
        }

        ArrayList<String> summaryList = new ArrayList<>();
        for (String emotion : counts.keySet()) {
            summaryList.add(emotion + ": " + counts.get(emotion));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                summaryList
        );

        listView.setAdapter(adapter);
    }
}
