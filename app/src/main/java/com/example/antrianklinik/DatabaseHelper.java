package com.example.antrianklinik;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "antrianklinik.db";
    public static final int DB_VERSION = 6; // naikan versi setiap ubah struktur/seed

    // Tabel pasien
    public static final String TBL_PASIEN = "pasien";
    public static final String COL_ID = "id";
    public static final String COL_NAMA = "nama";
    public static final String COL_NO_REKAM = "no_rekam";
    public static final String COL_EMAIL = "email";
    public static final String COL_TANGGAL_LAHIR = "tanggal_lahir";
    public static final String COL_ALAMAT = "alamat";

    // Tabel antrean
    public static final String TBL_ANTREAN = "antrean";
    public static final String COL_ID_ANTREAN = "id_antrean";
    public static final String COL_NO_ANTREAN = "no_antrean";
    public static final String COL_POLI = "poli";
    public static final String COL_HARI = "hari";
    public static final String COL_JAM = "jam";
    public static final String COL_DOKTER = "dokter";

    // Tabel jadwal dokter
    public static final String TBL_JADWAL = "jadwal";
    public static final String COL_ID_JADWAL = "id_jadwal";
    public static final String COL_DOKTER_ID = "dokter_id";
    public static final String COL_HARI_JADWAL = "hari_jadwal";
    public static final String COL_JAM_JADWAL = "jam_jadwal";
    public static final String COL_KUOTA = "kuota";
    public static final String COL_TERISI = "terisi";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // tabel pasien
        String sqlPasien = "CREATE TABLE " + TBL_PASIEN + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAMA + " TEXT, " +
                COL_NO_REKAM + " TEXT, " +
                COL_EMAIL + " TEXT, " +
                COL_TANGGAL_LAHIR + " TEXT, " +
                COL_ALAMAT + " TEXT)";
        db.execSQL(sqlPasien);

        // tabel antrean
        String sqlAntrean = "CREATE TABLE " + TBL_ANTREAN + " (" +
                COL_ID_ANTREAN + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NO_ANTREAN + " TEXT, " +
                COL_NO_REKAM + " TEXT, " +
                COL_POLI + " TEXT, " +
                COL_HARI + " TEXT, " +
                COL_JAM + " TEXT, " +
                COL_DOKTER + " TEXT)";
        db.execSQL(sqlAntrean);

        // tabel jadwal
        String sqlJadwal = "CREATE TABLE " + TBL_JADWAL + " (" +
                COL_ID_JADWAL + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DOKTER_ID + " TEXT, " +
                COL_HARI_JADWAL + " TEXT, " +
                COL_JAM_JADWAL + " TEXT, " +
                COL_KUOTA + " INTEGER, " +
                COL_TERISI + " INTEGER)";
        db.execSQL(sqlJadwal);

        // ==== SEED DATA JADWAL SEMUA DOKTER ====
        ContentValues cv = new ContentValues();

        // Poli Umum
        // d1 - dr. Andi
        cv.put(COL_DOKTER_ID, "d1");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "08.00 - 12.00");
        cv.put(COL_KUOTA, 20);
        cv.put(COL_TERISI, 15);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d1");
        cv.put(COL_HARI_JADWAL, "Selasa");
        cv.put(COL_JAM_JADWAL, "08.00 - 12.00");
        cv.put(COL_KUOTA, 20);
        cv.put(COL_TERISI, 20);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d1");
        cv.put(COL_HARI_JADWAL, "Rabu");
        cv.put(COL_JAM_JADWAL, "08.00 - 12.00");
        cv.put(COL_KUOTA, 20);
        cv.put(COL_TERISI, 10);
        db.insert(TBL_JADWAL, null, cv);

        // d2 - dr. Budi
        cv.clear();
        cv.put(COL_DOKTER_ID, "d2");
        cv.put(COL_HARI_JADWAL, "Kamis");
        cv.put(COL_JAM_JADWAL, "13.00 - 17.00");
        cv.put(COL_KUOTA, 15);
        cv.put(COL_TERISI, 15);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d2");
        cv.put(COL_HARI_JADWAL, "Sabtu");
        cv.put(COL_JAM_JADWAL, "13.00 - 17.00");
        cv.put(COL_KUOTA, 15);
        cv.put(COL_TERISI, 5);
        db.insert(TBL_JADWAL, null, cv);

        // d12 - dr. Caca (umum malam)
        cv.clear();
        cv.put(COL_DOKTER_ID, "d12");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "18.00 - 21.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d12");
        cv.put(COL_HARI_JADWAL, "Jumat");
        cv.put(COL_JAM_JADWAL, "18.00 - 21.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // Poli Gigi
        // d3 - drg. Citra
        cv.clear();
        cv.put(COL_DOKTER_ID, "d3");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "09.00 - 13.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d3");
        cv.put(COL_HARI_JADWAL, "Rabu");
        cv.put(COL_JAM_JADWAL, "09.00 - 13.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // d6 - drg. Fajar
        cv.clear();
        cv.put(COL_DOKTER_ID, "d6");
        cv.put(COL_HARI_JADWAL, "Sabtu");
        cv.put(COL_JAM_JADWAL, "09.00 - 12.00");
        cv.put(COL_KUOTA, 8);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // Poli Anak
        // d4 - dr. Dini Sp.A
        cv.clear();
        cv.put(COL_DOKTER_ID, "d4");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "08.00 - 11.00");
        cv.put(COL_KUOTA, 12);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d4");
        cv.put(COL_HARI_JADWAL, "Kamis");
        cv.put(COL_JAM_JADWAL, "08.00 - 11.00");
        cv.put(COL_KUOTA, 12);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // d5 - dr. Edo Sp.A
        cv.clear();
        cv.put(COL_DOKTER_ID, "d5");
        cv.put(COL_HARI_JADWAL, "Jumat");
        cv.put(COL_JAM_JADWAL, "13.00 - 16.00");
        cv.put(COL_KUOTA, 12);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        cv.clear();
        cv.put(COL_DOKTER_ID, "d5");
        cv.put(COL_HARI_JADWAL, "Sabtu");
        cv.put(COL_JAM_JADWAL, "13.00 - 16.00");
        cv.put(COL_KUOTA, 12);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // Poli Kandungan
        // d7 - dr. Gina Sp.OG
        cv.clear();
        cv.put(COL_DOKTER_ID, "d7");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "09.00 - 13.00");
        cv.put(COL_KUOTA, 15);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // d8 - dr. Hendra Sp.OG
        cv.clear();
        cv.put(COL_DOKTER_ID, "d8");
        cv.put(COL_HARI_JADWAL, "Kamis");
        cv.put(COL_JAM_JADWAL, "14.00 - 18.00");
        cv.put(COL_KUOTA, 15);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // Poli Saraf
        // d9 - dr. Irfan Sp.S
        cv.clear();
        cv.put(COL_DOKTER_ID, "d9");
        cv.put(COL_HARI_JADWAL, "Senin");
        cv.put(COL_JAM_JADWAL, "10.00 - 13.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // d13 - dr. Lala Sp.S
        cv.clear();
        cv.put(COL_DOKTER_ID, "d13");
        cv.put(COL_HARI_JADWAL, "Jumat");
        cv.put(COL_JAM_JADWAL, "10.00 - 13.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // Poli Jantung
        // d10 - dr. Joko Sp.JP
        cv.clear();
        cv.put(COL_DOKTER_ID, "d10");
        cv.put(COL_HARI_JADWAL, "Selasa");
        cv.put(COL_JAM_JADWAL, "09.00 - 12.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);

        // d11 - dr. Kiki Sp.JP
        cv.clear();
        cv.put(COL_DOKTER_ID, "d11");
        cv.put(COL_HARI_JADWAL, "Sabtu");
        cv.put(COL_JAM_JADWAL, "08.00 - 11.00");
        cv.put(COL_KUOTA, 10);
        cv.put(COL_TERISI, 0);
        db.insert(TBL_JADWAL, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TBL_PASIEN);
        db.execSQL("DROP TABLE IF EXISTS " + TBL_ANTREAN);
        db.execSQL("DROP TABLE IF EXISTS " + TBL_JADWAL);
        onCreate(db);
    }

    public long insertAntrean(String noAntrean,
                              String noRekam,
                              String poli,
                              String hari,
                              String jam,
                              String dokter) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NO_ANTREAN, noAntrean);
        cv.put(COL_NO_REKAM, noRekam);
        cv.put(COL_POLI, poli);
        cv.put(COL_HARI, hari);
        cv.put(COL_JAM, jam);
        cv.put(COL_DOKTER, dokter);

        long id = db.insert(TBL_ANTREAN, null, cv);
        db.close();
        return id;
    }

    public void tambahTerisiJadwal(long idJadwal) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
                "UPDATE " + TBL_JADWAL +
                        " SET " + COL_TERISI + " = " + COL_TERISI + " + 1" +
                        " WHERE " + COL_ID_JADWAL + " = " + idJadwal
        );
        db.close();
    }
}
