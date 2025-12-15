package com.example.antrianklinik;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText edtNokartu = findViewById(R.id.edtNokartu);
        EditText edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String noKartu = edtNokartu.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();

            if (noKartu.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Isi no rekam medis dan password", Toast.LENGTH_SHORT).show();
                return;
            }

            // cek ke SQLite
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            SQLiteDatabase db = dbHelper.getReadableDatabase();

            // untuk contoh ini, password belum disimpan di DB, jadi cek berdasarkan no rekam saja
            Cursor c = db.query(
                    DatabaseHelper.TBL_PASIEN,
                    null,
                    DatabaseHelper.COL_NO_REKAM + " = ?",
                    new String[]{noKartu},
                    null, null, null
            );

            if (c.moveToFirst()) {
                String nama = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA));
                String email = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EMAIL));

                // TODO: kalau nanti password juga disimpan, cek di sini

                // simpan session ke SharedPreferences
                SharedPreferences sp = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
                sp.edit()
                        .putBoolean("LOGGED_IN", true)
                        .putString("NAMA_PASIEN", nama)
                        .putString("NO_KARTU", noKartu)
                        .putString("EMAIL", email)
                        .apply();

                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(LoginActivity.this, MainActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            } else {
                Toast.makeText(this, "Akun tidak ditemukan. Cek no rekam medis atau daftar dulu.",
                        Toast.LENGTH_SHORT).show();
            }

            c.close();
            db.close();
        });
    }
}
