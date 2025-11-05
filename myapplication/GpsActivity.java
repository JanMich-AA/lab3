package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.content.Context;
import android.widget.TextView;

public class GpsActivity extends AppCompatActivity implements LocationListener {

    TextView tvGps;
    LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gps);

        tvGps = findViewById(R.id.tvGps);
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        try {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 1, this);
        } catch (SecurityException e) {
            tvGps.setText("Brak uprawnień GPS");
        }
    }

    @Override
    public void onLocationChanged(Location location) {
        String tekst = "Lat: " + location.getLatitude() + "\nLng: " + location.getLongitude();
        tvGps.setText(tekst);
    }
}
