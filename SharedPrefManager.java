package com.uas.padhilahsabiraaz_zahra.preference;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {
    // Nama file penyimpanan (bebas, biasanya disesuaikan dengan nama aplikasi)
    private static final String PREF_NAME = "SaladAppPref";

    // Kunci untuk mengecek status login
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    // Constructor
    public SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    // Fungsi untuk menyimpan status login (True = sedang login, False = logout)
    public void setLogin(boolean isLoggedIn) {
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn);
        editor.apply();
    }

    // Fungsi untuk mengecek apakah user saat ini sedang login
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
}