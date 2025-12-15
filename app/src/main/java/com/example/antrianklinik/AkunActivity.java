package com.example.antrianklinik;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AkunActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_akun);

        TextView txtNama = findViewById(R.id.txtNamaAkun);
        TextView txtNoKartu = findViewById(R.id.txtNoKartuAkun);
        TextView txtEmail = findViewById(R.id.txtEmailAkun);
        Button btnLogout = findViewById(R.id.btnLogout);

        // ambil data user dari SharedPreferences yang di-set saat login / register
        SharedPreferences sp = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        String nama = sp.getString("NAMA_PASIEN", "-");
        String noKartu = sp.getString("NO_KARTU", "-");
        String email = sp.getString("EMAIL", "-");

        txtNama.setText(nama);
        txtNoKartu.setText("No. Rekam Medis: " + noKartu);
        txtEmail.setText("Email: " + email);

        btnLogout.setOnClickListener(v -> {
            sp.edit().clear().apply();

            Intent i = new Intent(AkunActivity.this, LandingActivity.class); // ganti LoginActivity
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
        });
    }
}
