package com.example.antrianklinik;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText edtNama = findViewById(R.id.edtNama);
        EditText edtNoRekam = findViewById(R.id.edtNoRekam);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPassword = findViewById(R.id.edtPasswordReg);
        EditText edtTanggalLahir = findViewById(R.id.edtTanggalLahir);
        EditText edtAlamat = findViewById(R.id.edtAlamat);
        Button btnDaftar = findViewById(R.id.btnDaftar);

        btnDaftar.setOnClickListener(v -> {
            String nama = edtNama.getText().toString().trim();
            String noRekam = edtNoRekam.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();
            String tgl = edtTanggalLahir.getText().toString().trim();
            String alamat = edtAlamat.getText().toString().trim();

            if (nama.isEmpty() || noRekam.isEmpty() || pass.isEmpty()
                    || tgl.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data", Toast.LENGTH_SHORT).show();
                return;
            }

            // simpan ke SQLite
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COL_NAMA, nama);
            values.put(DatabaseHelper.COL_NO_REKAM, noRekam);
            values.put(DatabaseHelper.COL_EMAIL, email);
            values.put(DatabaseHelper.COL_TANGGAL_LAHIR, tgl);
            values.put(DatabaseHelper.COL_ALAMAT, alamat);
            long id = db.insert(DatabaseHelper.TBL_PASIEN, null, values);
            db.close();

            if (id == -1) {
                Toast.makeText(this, "Gagal menyimpan ke database", Toast.LENGTH_SHORT).show();
                return;
            }

            // simpan data dasar ke SharedPreferences (tanpa LOGGED_IN)
            SharedPreferences sp = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
            sp.edit()
                    .putString("NAMA_PASIEN", nama)
                    .putString("NO_KARTU", noRekam)
                    .putString("EMAIL", email)
                    .putString("TANGGAL_LAHIR", tgl)
                    .putString("ALAMAT", alamat)
                    .apply();

            Toast.makeText(this, "Registrasi berhasil, silakan login", Toast.LENGTH_SHORT).show();

            // arahkan ke halaman Login
            Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });
    }
}
