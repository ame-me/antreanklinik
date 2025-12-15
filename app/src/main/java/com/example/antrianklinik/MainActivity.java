package com.example.antrianklinik;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi SQLite: akan membuat file db & tabel kalau belum ada
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        dbHelper.getWritableDatabase().close();

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.menu_home) {
                return true;
            } else if (id == R.id.menu_history) {
                startActivity(new Intent(MainActivity.this, RiwayatActivity.class));
                return true;
            } else if (id == R.id.menu_profile) {
                startActivity(new Intent(MainActivity.this, ProfilActivity.class));
                return true;
            } else if (id == R.id.menu_account) {
                startActivity(new Intent(MainActivity.this, AkunActivity.class));
                return true;
            }
            return false;
        });

        TextView txtGreeting = findViewById(R.id.txtGreeting);
        TextView txtName = findViewById(R.id.txtName);
        Button btnBuatAntrean = findViewById(R.id.btnBuatAntrean);

        // ambil nama dari SharedPreferences (di-set saat login)
        SharedPreferences spLogin = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        String nama = spLogin.getString("NAMA_PASIEN", "Pasien");

        txtGreeting.setText("Selamat Pagi,");
        txtName.setText(nama);

        btnBuatAntrean.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BuatAntreanActivity.class);
            startActivity(intent);
        });

        CardView cardEdukasi = findViewById(R.id.cardEdukasi);
        cardEdukasi.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, EdukasiDetailActivity.class);
            startActivity(i);
        });

        TextView txtNoAntrean = findViewById(R.id.txtNoAntrean);
        TextView txtPoli = findViewById(R.id.txtPoli);
        TextView txtEstimasi = findViewById(R.id.txtEstimasi);

        SharedPreferences prefsAntrean = getSharedPreferences("antrean_prefs", MODE_PRIVATE);
        String noAntreanAktif = prefsAntrean.getString("NO_ANTREAN_AKTIF", null);
        String poliAktif = prefsAntrean.getString("POLI_AKTIF", null);
        String estimasiAktif = prefsAntrean.getString("ESTIMASI_AKTIF", null);

        if (noAntreanAktif != null) {
            txtNoAntrean.setText(noAntreanAktif);
            if (poliAktif != null) txtPoli.setText(poliAktif);
            if (estimasiAktif != null) txtEstimasi.setText(estimasiAktif);
        } else {
            txtNoAntrean.setText("-");
            txtPoli.setText("-");
            txtEstimasi.setText("-");
        }
    }
}
