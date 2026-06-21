package com.uas.padhilahsabiraaz_zahra.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.uas.padhilahsabiraaz_zahra.model.Salad;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "salad_db";
    private static final int DATABASE_VERSION = 2; // Naikkan versi menjadi 2 karena ada perubahan tabel

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)");
        db.execSQL("CREATE TABLE salad (id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, harga REAL, deskripsi TEXT, komposisi TEXT, gambar TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE salad ADD COLUMN gambar TEXT");
        }
    }

    // Metode untuk User Auth
    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("password", password);
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Operasi CRUD Salad
    public boolean insertSalad(String nama, double harga, String desc, String komp, String gambar) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("harga", harga);
        cv.put("deskripsi", desc);
        cv.put("komposisi", komp);
        cv.put("gambar", gambar);
        return db.insert("salad", null, cv) != -1;
    }

    public boolean updateSalad(int id, String nama, double harga, String desc, String komp, String gambar) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("harga", harga);
        cv.put("deskripsi", desc);
        cv.put("komposisi", komp);
        cv.put("gambar", gambar);
        return db.update("salad", cv, "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    public void deleteSalad(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("salad", "id=?", new String[]{String.valueOf(id)});
    }

    public ArrayList<Salad> getAllSalads() {
        ArrayList<Salad> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM salad", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new Salad(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getDouble(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}