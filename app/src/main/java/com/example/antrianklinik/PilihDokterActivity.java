package com.example.antrianklinik;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class PilihDokterActivity extends AppCompatActivity {

    private LinearLayout containerDokter;
    private String poliNama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pilih_dokter);

        TextView txtJudul = findViewById(R.id.txtJudulDokter);
        containerDokter = findViewById(R.id.containerDokter);

        String poliId = getIntent().getStringExtra("POLI_ID");
        poliNama = getIntent().getStringExtra("POLI_NAMA");
        if (poliId == null) poliId = "umum";
        if (poliNama == null) poliNama = "Poli";

        if (poliId.equals("umum")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d1", "dr. Andi", "Senin–Rabu 08.00–12.00");
            tambahDokterCard("d2", "dr. Budi", "Kamis–Sabtu 13.00–17.00");
            tambahDokterCard("d12", "dr. Caca", "Senin–Jumat 18.00–21.00");
        } else if (poliId.equals("gigi")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d3", "drg. Citra", "Senin–Jumat 09.00–13.00");
            tambahDokterCard("d6", "drg. Fajar", "Sabtu 09.00–12.00");
        } else if (poliId.equals("anak")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d4", "dr. Dini Sp.A", "Senin–Kamis 08.00–11.00");
            tambahDokterCard("d5", "dr. Edo Sp.A", "Jumat–Sabtu 13.00–16.00");
        } else if (poliId.equals("kandungan")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d7", "dr. Gina Sp.OG", "Senin–Rabu 09.00–13.00");
            tambahDokterCard("d8", "dr. Hendra Sp.OG", "Kamis–Sabtu 14.00–18.00");
        } else if (poliId.equals("saraf")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d9", "dr. Irfan Sp.S", "Senin–Kamis 10.00–13.00");
            tambahDokterCard("d13", "dr. Lala Sp.S", "Jumat 10.00–13.00");
        } else if (poliId.equals("jantung")) {
            txtJudul.setText("Pilih Dokter - " + poliNama);
            tambahDokterCard("d10", "dr. Joko Sp.JP", "Selasa–Jumat 09.00–12.00");
            tambahDokterCard("d11", "dr. Kiki Sp.JP", "Sabtu 08.00–11.00");
        }
    }

    private void tambahDokterCard(String dokterId, String nama, String jadwalRingkas) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(8);
        card.setLayoutParams(params);
        card.setRadius(dp(12));
        card.setUseCompatPadding(true);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(16), dp(16), dp(16), dp(16));

        TextView txtNama = new TextView(this);
        txtNama.setText(nama);
        txtNama.setTextSize(16);
        txtNama.setTextColor(0xFF1A2233);
        txtNama.setTypeface(txtNama.getTypeface(), android.graphics.Typeface.BOLD);

        TextView txtJadwal = new TextView(this);
        txtJadwal.setText(jadwalRingkas);
        txtJadwal.setTextSize(13);
        txtJadwal.setTextColor(0xFF5C6275);

        content.addView(txtNama);
        content.addView(txtJadwal);
        card.addView(content);

        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(PilihDokterActivity.this, DetailDokterActivity.class);
                i.putExtra("DOKTER_ID", dokterId);
                i.putExtra("DOKTER_NAMA", nama);
                i.putExtra("POLI_NAMA", poliNama);
                startActivity(i);
            }
        });

        containerDokter.addView(card);
    }

    private int dp(int value) {
        float scale = getResources().getDisplayMetrics().density;
        return (int) (value * scale);
    }
}
