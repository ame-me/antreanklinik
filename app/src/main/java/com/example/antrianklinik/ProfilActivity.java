package com.example.antrianklinik;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilActivity extends AppCompatActivity {

    private static final String PREF_LOGIN = "login_prefs";

    private TextView txtNama;
    private TextView txtNik;
    private TextView txtBpjs;
    private TextView txtTanggalLahir;
    private TextView txtAlamat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        txtNama = findViewById(R.id.txtNamaPasien);
        txtNik = findViewById(R.id.txtNik);
        txtBpjs = findViewById(R.id.txtBpjs);
        txtTanggalLahir = findViewById(R.id.txtTanggalLahir);
        txtAlamat = findViewById(R.id.txtAlamat);
        Button btnEdit = findViewById(R.id.btnEditProfil);

        // 1. Ambil data awal dari SharedPreferences
        SharedPreferences sp = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        String nama = sp.getString("NAMA_PASIEN", "-");
        String noRekam = sp.getString("NO_KARTU", "-");
        String email = sp.getString("EMAIL", "-");
        String tgl = sp.getString("TANGGAL_LAHIR", "-");
        String alamat = sp.getString("ALAMAT", "-");

        txtNama.setText(nama);
        txtNik.setText(noRekam);
        txtBpjs.setText(email);
        txtTanggalLahir.setText(tgl);
        txtAlamat.setText(alamat);

        // 2. Lengkapi dari SQLite jika ada data
        if (!noRekam.equals("-")) {
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            SQLiteDatabase db = dbHelper.getReadableDatabase();

            Cursor c = db.query(
                    DatabaseHelper.TBL_PASIEN,
                    null,
                    DatabaseHelper.COL_NO_REKAM + " = ?",
                    new String[]{noRekam},
                    null, null, null
            );

            if (c.moveToFirst()) {
                String namaDb = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA));
                String emailDb = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EMAIL));
                String tglDb = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_TANGGAL_LAHIR));
                String alamatDb = c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_ALAMAT));

                txtNama.setText(namaDb);
                txtBpjs.setText(emailDb);
                txtTanggalLahir.setText(tglDb);
                txtAlamat.setText(alamatDb);

                sp.edit()
                        .putString("NAMA_PASIEN", namaDb)
                        .putString("EMAIL", emailDb)
                        .putString("TANGGAL_LAHIR", tglDb)
                        .putString("ALAMAT", alamatDb)
                        .apply();
            }

            c.close();
            db.close();
        }

        // 3. Tombol Edit Profil
        btnEdit.setOnClickListener(v -> bukaDialogEditProfil());
    }

    private void bukaDialogEditProfil() {
        android.view.View view = getLayoutInflater().inflate(R.layout.dialog_edit_profil, null);

        EditText edtNama = view.findViewById(R.id.edtNamaEdit);
        EditText edtNoRekam = view.findViewById(R.id.edtNoRekamEdit);
        EditText edtEmail = view.findViewById(R.id.edtEmailEdit);
        EditText edtTgl = view.findViewById(R.id.edtTanggalLahirEdit);
        EditText edtAlamat = view.findViewById(R.id.edtAlamatEdit);

        // isi awal dari TextView
        edtNama.setText(txtNama.getText());
        edtNoRekam.setText(txtNik.getText());
        edtEmail.setText(txtBpjs.getText());
        edtTgl.setText(txtTanggalLahir.getText());
        edtAlamat.setText(txtAlamat.getText());

        new AlertDialog.Builder(this)
                .setTitle("Edit Profil")
                .setView(view)
                .setPositiveButton("Simpan", (d, which) -> {
                    String namaBaru = edtNama.getText().toString().trim();
                    String noRekamBaru = edtNoRekam.getText().toString().trim();
                    String emailBaru = edtEmail.getText().toString().trim();
                    String tglBaru = edtTgl.getText().toString().trim();
                    String alamatBaru = edtAlamat.getText().toString().trim();

                    if (namaBaru.isEmpty() || noRekamBaru.isEmpty()
                            || emailBaru.isEmpty() || tglBaru.isEmpty()
                            || alamatBaru.isEmpty()) {
                        return;
                    }

                    SharedPreferences sp = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
                    String noRekamLama = sp.getString("NO_KARTU", "-");

                    // 1. Update SQLite
                    DatabaseHelper dbHelper = new DatabaseHelper(this);
                    SQLiteDatabase db = dbHelper.getWritableDatabase();
                    ContentValues cv = new ContentValues();
                    cv.put(DatabaseHelper.COL_NAMA, namaBaru);
                    cv.put(DatabaseHelper.COL_NO_REKAM, noRekamBaru);
                    cv.put(DatabaseHelper.COL_EMAIL, emailBaru);
                    cv.put(DatabaseHelper.COL_TANGGAL_LAHIR, tglBaru);
                    cv.put(DatabaseHelper.COL_ALAMAT, alamatBaru);
                    db.update(
                            DatabaseHelper.TBL_PASIEN,
                            cv,
                            DatabaseHelper.COL_NO_REKAM + "=?",
                            new String[]{noRekamLama}
                    );
                    db.close();

                    // 2. Update SharedPreferences
                    sp.edit()
                            .putString("NAMA_PASIEN", namaBaru)
                            .putString("NO_KARTU", noRekamBaru)
                            .putString("EMAIL", emailBaru)
                            .putString("TANGGAL_LAHIR", tglBaru)
                            .putString("ALAMAT", alamatBaru)
                            .apply();

                    // 3. Update tampilan
                    txtNama.setText(namaBaru);
                    txtNik.setText(noRekamBaru);
                    txtBpjs.setText(emailBaru);
                    txtTanggalLahir.setText(tglBaru);
                    txtAlamat.setText(alamatBaru);
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
