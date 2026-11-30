package com.efa.fitness;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class LocationActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        TextView heading = new TextView(this);
        heading.setText(R.string.location_title);
        heading.setTextSize(28);
        heading.setPadding(32, 32, 32, 32);
        setContentView(heading);
    }
}
