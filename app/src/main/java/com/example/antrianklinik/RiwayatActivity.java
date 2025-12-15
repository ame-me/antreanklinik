package com.example.antrianklinik;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.List;

public class RiwayatActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    private LinearLayout containerRiwayat;
    private TextView txtKosong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        containerRiwayat = findViewById(R.id.containerRiwayat);
        txtKosong = findViewById(R.id.txtRiwayatKosong);

        muatRiwayat();
    }

    private void muatRiwayat() {
        containerRiwayat.removeAllViews();

        // ambil no rekam dari akun login (samakan key dengan KonfirmasiAntreanActivity)
        SharedPreferences spLogin = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        String noRekam = spLogin.getString("NO_KARTU", null);

        if (noRekam == null) {
            txtKosong.setText("Belum ada riwayat antrean.");
            txtKosong.setVisibility(View.VISIBLE);
            return;
        }

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor c = db.query(
                DatabaseHelper.TBL_ANTREAN,
                null,
                DatabaseHelper.COL_NO_REKAM + " = ?",
                new String[]{noRekam},
                null,
                null,
                DatabaseHelper.COL_ID_ANTREAN + " DESC"  // paling baru di atas
        );

        if (c == null || c.getCount() == 0) {
            txtKosong.setText("Belum ada riwayat antrean.");
            txtKosong.setVisibility(View.VISIBLE);
            if (c != null) c.close();
            db.close();
            return;
        }

        txtKosong.setVisibility(View.GONE);

        List<RiwayatAntrean> list = new ArrayList<>();

        while (c.moveToNext()) {
            String no = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_NO_ANTREAN));
            String poli = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_POLI));
            String hari = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_HARI));
            String jam = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_JAM));
            String dokter = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_DOKTER));

            list.add(new RiwayatAntrean(no, poli, hari, jam, dokter));
        }

        c.close();
        db.close();

        for (RiwayatAntrean r : list) {
            tambahCardRiwayat(r);
        }
    }

    private void tambahCardRiwayat(RiwayatAntrean r) {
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

        TextView txtNo = new TextView(this);
        txtNo.setText("No. Antrean: " + r.noAntrean);
        txtNo.setTextSize(15);

        TextView txtPoli = new TextView(this);
        txtPoli.setText("Poli: " + r.poli);

        TextView txtDokter = new TextView(this);
        txtDokter.setText("Dokter: " + r.dokter);

        TextView txtWaktu = new TextView(this);
        txtWaktu.setText("Hari/Jam: " + r.hari + ", " + r.jam);

        content.addView(txtNo);
        content.addView(txtPoli);
        content.addView(txtDokter);
        content.addView(txtWaktu);
        card.addView(content);

        containerRiwayat.addView(card);
    }

    private int dp(int value) {
        float scale = getResources().getDisplayMetrics().density;
        return (int) (value * scale);
    }
}
