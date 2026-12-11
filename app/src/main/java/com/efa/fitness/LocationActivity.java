package com.efa.fitness;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

public class LocationActivity extends Activity {
    private static final int PERMISSION_REQUEST = 42;
    private static final long TIMEOUT_MS = 20000;
    private LocationManager locationManager;
    private LocationListener gpsListener;
    private LocationListener networkListener;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private TextView latitude;
    private TextView longitude;
    private TextView status;
    private Button getLocationButton;
    private final Runnable timeout = () -> {
        stopListening();
        status.setText(R.string.location_timeout);
        getLocationButton.setEnabled(true);
    };

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_location);
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        latitude = findViewById(R.id.latitude);
        longitude = findViewById(R.id.longitude);
        status = findViewById(R.id.locationStatus);
        getLocationButton = findViewById(R.id.getLocation);
        getLocationButton.setOnClickListener(v -> requestLocation());
        findViewById(R.id.backHome).setOnClickListener(v -> finish());
    }

    private void requestLocation() {
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION}, PERMISSION_REQUEST);
            return;
        }
        boolean gps = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        boolean network = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
        if (!gps && !network) {
            status.setText(R.string.location_disabled);
            return;
        }
        boolean fineGranted = checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
        boolean coarseGranted = checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
        if ((!gps || !fineGranted) && (!network || (!fineGranted && !coarseGranted))) {
            status.setText(R.string.location_disabled);
            return;
        }
        getLocationButton.setEnabled(false);
        status.setText(R.string.location_searching);
        latitude.setText(R.string.coordinate_unavailable);
        longitude.setText(R.string.coordinate_unavailable);
        try {
            if (gps && fineGranted) {
                gpsListener = createListener(LocationManager.GPS_PROVIDER);
                locationManager.requestSingleUpdate(LocationManager.GPS_PROVIDER,
                        gpsListener, Looper.getMainLooper());
            }
            if (network && (fineGranted || coarseGranted)) {
                networkListener = createListener(LocationManager.NETWORK_PROVIDER);
                locationManager.requestSingleUpdate(LocationManager.NETWORK_PROVIDER,
                        networkListener, Looper.getMainLooper());
            }
            handler.postDelayed(timeout, TIMEOUT_MS);
        } catch (SecurityException exception) {
            stopListening();
            status.setText(R.string.location_permission_denied);
            getLocationButton.setEnabled(true);
        } catch (IllegalArgumentException exception) {
            stopListening();
            status.setText(R.string.location_error);
            getLocationButton.setEnabled(true);
        }
    }

    private LocationListener createListener(String provider) {
        return new LocationListener() {
            @Override
            public void onLocationChanged(Location location) {
                stopListening();
                latitude.setText(getString(R.string.latitude, location.getLatitude()));
                longitude.setText(getString(R.string.longitude, location.getLongitude()));
                status.setText(R.string.location_success);
                getLocationButton.setEnabled(true);
            }

            @Override
            public void onProviderDisabled(String disabledProvider) {
                if (!provider.equals(disabledProvider)) return;
                locationManager.removeUpdates(this);
                if (LocationManager.GPS_PROVIDER.equals(provider)) gpsListener = null;
                else networkListener = null;
                if (gpsListener == null && networkListener == null) {
                    handler.removeCallbacks(timeout);
                    status.setText(R.string.location_disabled);
                    getLocationButton.setEnabled(true);
                }
            }
        };
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions,
                                           int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode != PERMISSION_REQUEST) return;
        boolean granted = false;
        for (int result : results) {
            if (result == PackageManager.PERMISSION_GRANTED) granted = true;
        }
        if (granted) requestLocation();
        else status.setText(R.string.location_permission_denied);
    }

    private void stopListening() {
        handler.removeCallbacks(timeout);
        if (gpsListener != null) {
            locationManager.removeUpdates(gpsListener);
            gpsListener = null;
        }
        if (networkListener != null) {
            locationManager.removeUpdates(networkListener);
            networkListener = null;
        }
    }

    @Override
    protected void onDestroy() {
        stopListening();
        super.onDestroy();
    }
}
