package com.efa.fitness;

import android.app.Activity;
import android.os.Bundle;

public class AboutActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_about);
        findViewById(R.id.backHome).setOnClickListener(v -> finish());
    }
}
