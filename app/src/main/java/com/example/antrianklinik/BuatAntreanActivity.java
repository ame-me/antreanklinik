package com.example.antrianklinik;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class BuatAntreanActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buat_antrean);

        CardView cardUmum = findViewById(R.id.cardPoliUmum);
        CardView cardGigi = findViewById(R.id.cardPoliGigi);
        CardView cardAnak = findViewById(R.id.cardPoliAnak);
        CardView cardKandungan = findViewById(R.id.cardPoliKandungan);
        CardView cardSaraf = findViewById(R.id.cardPoliSaraf);
        CardView cardJantung = findViewById(R.id.cardPoliJantung);

        View.OnClickListener listener = v -> {
            String poliId;
            String poliNama;

            int id = v.getId();
            if (id == R.id.cardPoliUmum) {
                poliId = "umum";
                poliNama = "Poli Umum";
            } else if (id == R.id.cardPoliGigi) {
                poliId = "gigi";
                poliNama = "Poli Gigi";
            } else if (id == R.id.cardPoliAnak) {
                poliId = "anak";
                poliNama = "Poli Anak";
            } else if (id == R.id.cardPoliKandungan) {
                poliId = "kandungan";
                poliNama = "Poli Kandungan";
            } else if (id == R.id.cardPoliSaraf) {
                poliId = "saraf";
                poliNama = "Poli Saraf";
            } else { // jantung
                poliId = "jantung";
                poliNama = "Poli Jantung";
            }

            Intent i = new Intent(BuatAntreanActivity.this, PilihDokterActivity.class);
            i.putExtra("POLI_ID", poliId);
            i.putExtra("POLI_NAMA", poliNama);
            startActivity(i);
        };

        cardUmum.setOnClickListener(listener);
        cardGigi.setOnClickListener(listener);
        cardAnak.setOnClickListener(listener);
        cardKandungan.setOnClickListener(listener);
        cardSaraf.setOnClickListener(listener);
        cardJantung.setOnClickListener(listener);
    }
}
