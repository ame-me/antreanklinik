package com.example.antrianklinik;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DetailDokterActivity extends AppCompatActivity {

    private LinearLayout containerJadwal;
    private Button btnPesan;
    private JadwalDipilih jadwalDipilih = null;

    private String dokterId;
    private String dokterNama;
    private String poliNama; // terima dari intent jika mau dipakai di konfirmasi

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_dokter);

        TextView txtNamaDokter = findViewById(R.id.txtNamaDokter);
        containerJadwal = findViewById(R.id.containerJadwal);
        btnPesan = findViewById(R.id.btnPesanAntrean);

        dokterId = getIntent().getStringExtra("DOKTER_ID");
        dokterNama = getIntent().getStringExtra("DOKTER_NAMA");
        poliNama = getIntent().getStringExtra("POLI_NAMA");
        if (dokterNama == null) dokterNama = "-";
        if (poliNama == null) poliNama = "Poli Umum";

        txtNamaDokter.setText(dokterNama);

        // ambil jadwal dari SQLite, bukan hardcode lagi
        List<JadwalDipilih> listJadwal = getJadwalFromDb(dokterId);
        tampilkanJadwal(listJadwal);

        btnPesan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (jadwalDipilih == null) {
                    Toast.makeText(DetailDokterActivity.this,
                            "Pilih jadwal dulu", Toast.LENGTH_SHORT).show();
                    return;
                }
                bukaKonfirmasi(jadwalDipilih);
            }
        });
    }

    // Ambil jadwal dokter dari tabel JADWAL berdasarkan dokterId
    private List<JadwalDipilih> getJadwalFromDb(String dokterId) {
        List<JadwalDipilih> list = new ArrayList<>();

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String[] columns = {
                DatabaseHelper.COL_ID_JADWAL,
                DatabaseHelper.COL_HARI_JADWAL,
                DatabaseHelper.COL_JAM_JADWAL,
                DatabaseHelper.COL_KUOTA,
                DatabaseHelper.COL_TERISI
        };

        String selection = DatabaseHelper.COL_DOKTER_ID + " = ?";
        String[] selectionArgs = { dokterId };

        Cursor c = db.query(
                DatabaseHelper.TBL_JADWAL,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        if (c != null) {
            while (c.moveToNext()) {
                long idJadwal = c.getLong(c.getColumnIndexOrThrow(DatabaseHelper.COL_ID_JADWAL));
                String hari = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_HARI_JADWAL));
                String jamRange = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_JAM_JADWAL));
                int kuota = c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.COL_KUOTA));
                int terisi = c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.COL_TERISI));

                String jamMulai = jamRange;
                String jamSelesai = "";
                if (jamRange != null && jamRange.contains("-")) {
                    String[] parts = jamRange.split("-");
                    if (parts.length == 2) {
                        jamMulai = parts[0].trim();
                        jamSelesai = parts[1].trim();
                    }
                }

                list.add(new JadwalDipilih(idJadwal, hari, jamMulai, jamSelesai, kuota, terisi));
            }
            c.close();
        }

        db.close();
        return list;
    }

    private void tampilkanJadwal(List<JadwalDipilih> list) {
        containerJadwal.removeAllViews();

        for (JadwalDipilih j : list) {
            androidx.cardview.widget.CardView card = new androidx.cardview.widget.CardView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.topMargin = dp(8);
            card.setLayoutParams(params);
            card.setRadius(dp(16));
            card.setUseCompatPadding(true);
            card.setCardBackgroundColor(0xFFFFFFFF);
            card.setCardElevation(dp(2));

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(dp(12), dp(12), dp(12), dp(12));
            row.setGravity(android.view.Gravity.CENTER_VERTICAL);

            // icon jam
            ImageView icon = new ImageView(this);
            LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(32), dp(32));
            icon.setLayoutParams(iconParams);
            icon.setImageResource(android.R.drawable.ic_lock_idle_alarm);
            icon.setColorFilter(0xFF1E88E5);

            LinearLayout content = new LinearLayout(this);
            content.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams contentParams = new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            );
            contentParams.leftMargin = dp(12);
            content.setLayoutParams(contentParams);

            TextView txtHariJam = new TextView(this);
            txtHariJam.setText(j.hari + "   " + j.jamMulai + " - " + j.jamSelesai);
            txtHariJam.setTextSize(14);
            txtHariJam.setTypeface(txtHariJam.getTypeface(), android.graphics.Typeface.BOLD);
            txtHariJam.setTextColor(0xFF1A2233);

            TextView txtKuota = new TextView(this);
            if (j.sisa > 0) {
                txtKuota.setText("Kuota " + j.kuota + " • Terisi " + j.terisi + " • Sisa " + j.sisa);
                txtKuota.setTextColor(0xFF2E7D32);
            } else {
                txtKuota.setText("Kuota penuh");
                txtKuota.setTextColor(0xFFB00020);
            }
            txtKuota.setTextSize(12);

            content.addView(txtHariJam);
            content.addView(txtKuota);

            // badge status di kanan
            TextView txtStatus = new TextView(this);
            txtStatus.setText(j.sisa > 0 ? "Tersedia" : "Penuh");
            txtStatus.setTextSize(11);
            txtStatus.setPadding(dp(8), dp(4), dp(8), dp(4));
            txtStatus.setTextColor(0xFFFFFFFF);
            txtStatus.setBackgroundColor(j.sisa > 0 ? 0xFF2E7D32 : 0xFFB00020);

            row.addView(icon);
            row.addView(content);
            row.addView(txtStatus);

            card.addView(row);

            card.setOnClickListener(v -> {
                if (j.sisa > 0) {
                    jadwalDipilih = j;  // simpan jadwal yang dipilih
                    Toast.makeText(DetailDokterActivity.this,
                            "Jadwal " + j.hari + " " + j.jamMulai + " dipilih",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DetailDokterActivity.this,
                            "Kuota penuh", Toast.LENGTH_SHORT).show();
                }
            });

            containerJadwal.addView(card);
        }
    }

    private int dp(int value) {
        float scale = getResources().getDisplayMetrics().density;
        return (int) (value * scale);
    }

    private void bukaKonfirmasi(JadwalDipilih j) {
        if (j.sisa <= 0) {
            Toast.makeText(this, "Kuota penuh, tidak bisa pesan", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent i = new Intent(DetailDokterActivity.this, KonfirmasiAntreanActivity.class);
        i.putExtra("DOKTER_ID", dokterId);
        i.putExtra("DOKTER_NAMA", dokterNama);
        i.putExtra("POLI_NAMA", poliNama);
        i.putExtra("HARI", j.hari);
        i.putExtra("JAM_MULAI", j.jamMulai);
        i.putExtra("JAM_SELESAI", j.jamSelesai);
        i.putExtra("ID_JADWAL", j.idJadwal); // penting untuk update kuota
        startActivity(i);
    }

    // Kelas kecil untuk menampung jadwal
    static class JadwalDipilih {
        long idJadwal;
        String hari;
        String jamMulai;
        String jamSelesai;

        int kuota;
        int terisi;
        int sisa;

        JadwalDipilih(long idJadwal, String hari, String jamMulai, String jamSelesai, int kuota, int terisi) {
            this.idJadwal = idJadwal;
            this.hari = hari;
            this.jamMulai = jamMulai;
            this.jamSelesai = jamSelesai;
            this.kuota = kuota;
            this.terisi = terisi;
            this.sisa = kuota - terisi;
        }
    }
}
