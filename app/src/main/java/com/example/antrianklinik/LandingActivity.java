package com.example.antrianklinik;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        Button btnSudah = findViewById(R.id.btnSudahAkun);
        Button btnBelum = findViewById(R.id.btnBelumAkun);

        btnSudah.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, LoginActivity.class)));

        btnBelum.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, RegisterActivity.class)));
    }
}
