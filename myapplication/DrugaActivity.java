package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DrugaActivity extends AppCompatActivity {

    TextView tvOdebrane;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_druga);

        tvOdebrane = findViewById(R.id.tvOdebrane);

        String dane = getIntent().getStringExtra("klucz");
        tvOdebrane.setText(dane);
    }
}
