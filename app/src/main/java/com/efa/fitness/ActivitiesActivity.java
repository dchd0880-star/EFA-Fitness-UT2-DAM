package com.efa.fitness;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class ActivitiesActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_activities);

        ArrayList<SportActivity> activities = new ArrayList<>();
        activities.add(new SportActivity(getString(R.string.activity_running),
                getString(R.string.activity_running_desc), 1));
        activities.add(new SportActivity(getString(R.string.activity_yoga),
                getString(R.string.activity_yoga_desc), 3));
        activities.add(new SportActivity(getString(R.string.activity_cycling),
                getString(R.string.activity_cycling_desc), 1));
        activities.add(new SportActivity(getString(R.string.activity_weights),
                getString(R.string.activity_weights_desc), 0));
        activities.add(new SportActivity(getString(R.string.activity_football),
                getString(R.string.activity_football_desc), 2));

        TextView count = findViewById(R.id.activityCount);
        count.setText(getString(R.string.activity_count, activities.size()));
        ListView list = findViewById(R.id.activityList);
        list.setAdapter(new SportAdapter(this, activities));
        list.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, getString(R.string.activity_selected,
                        activities.get(position).name), Toast.LENGTH_SHORT).show());
        findViewById(R.id.backHome).setOnClickListener(v -> finish());
    }
}
