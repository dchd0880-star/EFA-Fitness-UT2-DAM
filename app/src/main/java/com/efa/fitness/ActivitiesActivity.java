package com.efa.fitness;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

public class ActivitiesActivity extends Activity {
    private static final String PREFS = "sports";
    private static final String SAVED = "custom_activities";
    private final ArrayList<SportActivity> activities = new ArrayList<>();
    private SportAdapter adapter;
    private EditText nameInput;
    private EditText descriptionInput;
    private Spinner categoryInput;
    private TextView count;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_activities);
        count = findViewById(R.id.activityCount);
        nameInput = findViewById(R.id.activityName);
        descriptionInput = findViewById(R.id.activityDescription);
        categoryInput = findViewById(R.id.activityCategory);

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
        loadCustomActivities();

        adapter = new SportAdapter(this, activities);
        ListView list = findViewById(R.id.activityList);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, getString(R.string.activity_selected,
                        activities.get(position).name), Toast.LENGTH_SHORT).show());
        updateCount();

        String[] categories = {
                getString(R.string.category_prompt), getString(R.string.category_strength),
                getString(R.string.category_endurance), getString(R.string.category_team),
                getString(R.string.category_wellness)
        };
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categoryInput.setAdapter(categoryAdapter);

        findViewById(R.id.addActivity).setOnClickListener(v -> addActivity());
        findViewById(R.id.backHome).setOnClickListener(v -> finish());
    }

    private void addActivity() {
        String name = nameInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        int category = categoryInput.getSelectedItemPosition() - 1;
        if (name.isEmpty() || description.isEmpty() || category < 0) {
            Toast.makeText(this, R.string.required_fields, Toast.LENGTH_SHORT).show();
            if (name.isEmpty()) nameInput.setError(getString(R.string.required_fields));
            else if (description.isEmpty()) descriptionInput.setError(getString(R.string.required_fields));
            return;
        }
        SportActivity activity = new SportActivity(name, description, category);
        activities.add(activity);
        adapter.notifyDataSetChanged();
        updateCount();
        saveCustomActivities();
        nameInput.setText("");
        descriptionInput.setText("");
        categoryInput.setSelection(0);
        Toast.makeText(this, getString(R.string.activity_added, name), Toast.LENGTH_SHORT).show();
        ((ListView) findViewById(R.id.activityList)).smoothScrollToPosition(activities.size() - 1);
    }

    private void updateCount() {
        count.setText(getString(R.string.activity_count, activities.size()));
    }

    private void loadCustomActivities() {
        try {
            JSONArray saved = new JSONArray(getPreferences().getString(SAVED, "[]"));
            for (int i = 0; i < saved.length(); i++) {
                JSONObject item = saved.getJSONObject(i);
                int category = item.getInt("category");
                if (category >= 0 && category < 4) {
                    activities.add(new SportActivity(item.getString("name"),
                            item.getString("description"), category));
                }
            }
        } catch (JSONException ignored) {
            // Invalid stored data must not prevent the initial list from opening.
        }
    }

    private void saveCustomActivities() {
        JSONArray saved = new JSONArray();
        for (int i = 5; i < activities.size(); i++) {
            SportActivity activity = activities.get(i);
            JSONObject item = new JSONObject();
            try {
                item.put("name", activity.name);
                item.put("description", activity.description);
                item.put("category", activity.categoryIndex);
                saved.put(item);
            } catch (JSONException ignored) {
                // String and integer values are always serializable to JSON.
            }
        }
        getPreferences().edit().putString(SAVED, saved.toString()).apply();
    }

    private android.content.SharedPreferences getPreferences() {
        return getSharedPreferences(PREFS, MODE_PRIVATE);
    }
}
