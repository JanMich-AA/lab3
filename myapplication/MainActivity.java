package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText etDane;
    Button btnWyslij;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etDane = findViewById(R.id.etDane);
        btnWyslij = findViewById(R.id.btnWyslij);

        btnWyslij.setOnClickListener(v -> {
            String tekst = etDane.getText().toString();
            Intent intent = new Intent(MainActivity.this, DrugaActivity.class);
            intent.putExtra("klucz", tekst);
            startActivity(intent);
        });
    }
}
