package com.efa.fitness;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        findViewById(R.id.openActivities).setOnClickListener(v ->
                startActivity(new Intent(this, ActivitiesActivity.class)));
        findViewById(R.id.openLocation).setOnClickListener(v ->
                startActivity(new Intent(this, LocationActivity.class)));
        findViewById(R.id.openAbout).setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));
    }
}
