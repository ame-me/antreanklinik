package com.example.antrianklinik;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class KonfirmasiAntreanActivity extends AppCompatActivity {

    private String dokterNama;
    private String hari;
    private String jamMulai;
    private String jamSelesai;
    private String poli;
    private long idJadwal;   // id jadwal dari tabel JADWAL

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konfirmasi_antrean);

        TextView txtDokter = findViewById(R.id.txtDokter);
        TextView txtHari = findViewById(R.id.txtHari);
        TextView txtJam = findViewById(R.id.txtJam);
        TextView txtPoli = findViewById(R.id.txtPoli);
        Button btnBatal = findViewById(R.id.btnBatal);
        Button btnKonfirmasi = findViewById(R.id.btnKonfirmasi);

        // Ambil data dari Intent
        dokterNama = getIntent().getStringExtra("DOKTER_NAMA");
        hari = getIntent().getStringExtra("HARI");
        jamMulai = getIntent().getStringExtra("JAM_MULAI");
        jamSelesai = getIntent().getStringExtra("JAM_SELESAI");
        poli = getIntent().getStringExtra("POLI");
        if (poli == null) {
            poli = getIntent().getStringExtra("POLI_NAMA");
        }
        if (poli == null) poli = "Poli Umum";

        // ambil ID_JADWAL yang dikirim dari DetailDokterActivity
        idJadwal = getIntent().getLongExtra("ID_JADWAL", -1);

        // Tampilkan ke UI
        txtDokter.setText("Dokter: " + dokterNama);
        txtHari.setText("Hari: " + hari);
        txtJam.setText("Jam: " + jamMulai + " - " + jamSelesai);
        txtPoli.setText("Poli: " + poli);

        btnBatal.setOnClickListener(v -> finish());

        btnKonfirmasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 1. Generate nomor antrean
                String noAntrean = "A-" + (int) (Math.random() * 50 + 1);
                String jam = jamMulai + " - " + jamSelesai;

                // 2. Ambil no rekam dari SharedPreferences login (sesuaikan key)
                SharedPreferences loginPrefs = getSharedPreferences("login_prefs", MODE_PRIVATE);
                String noRekamMedis = loginPrefs.getString("NO_KARTU", "-");

                // 3. Simpan ke SQLite (tabel antrean)
                DatabaseHelper db = new DatabaseHelper(KonfirmasiAntreanActivity.this);
                long id = db.insertAntrean(noAntrean, noRekamMedis, poli, hari, jam, dokterNama);

                if (id == -1) {
                    Toast.makeText(KonfirmasiAntreanActivity.this,
                            "Gagal menyimpan antrean ke database",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                // 4. Update kolom TERISI di tabel jadwal (kuota berkurang 1)
                if (idJadwal != -1) {
                    db.tambahTerisiJadwal(idJadwal);
                }

                // 5. Simpan antrean aktif di SharedPreferences (untuk tampilan home)
                SharedPreferences prefs = getSharedPreferences("antrean_prefs", MODE_PRIVATE);
                prefs.edit()
                        .putString("NO_ANTREAN_AKTIF", noAntrean)
                        .putString("POLI_AKTIF", poli)
                        .putString("ESTIMASI_AKTIF", "~ 35 Menit")
                        .apply();

                // 6. (Opsional) Simpan juga string riwayat lama jika masih dipakai
                String satuRiwayat = noAntrean + "|" + poli + "|" + hari + "|" + jam + "|" + dokterNama;
                String lama = prefs.getString("RIWAYAT_LIST", "");
                String baru = lama.isEmpty() ? satuRiwayat : lama + ";" + satuRiwayat;
                prefs.edit()
                        .putString("RIWAYAT_LIST", baru)
                        .apply();

                Toast.makeText(KonfirmasiAntreanActivity.this,
                        "Antrean dikonfirmasi. Nomor: " + noAntrean,
                        Toast.LENGTH_LONG).show();

                finish();
            }
        });
    }
}
