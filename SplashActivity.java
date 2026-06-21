package com.uas.padhilahsabiraaz_zahra;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.uas.padhilahsabiraaz_zahra.preference.SharedPrefManager;

// PERHATIKAN: Tidak ada lagi import untuk DashboardActivity maupun LoginActivity
// karena ketiganya berada di folder yang sama (folder utama).

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Inisialisasi SharedPreferences untuk mengecek status login
        SharedPrefManager prefManager = new SharedPrefManager(this);

        // Menambahkan delay 2.5 detik (2500 ms) sebelum pindah halaman
        new Handler().postDelayed(() -> {

            // Logika pengecekan: Jika sudah login masuk Dashboard, jika belum masuk Login
            if (prefManager.isLoggedIn()) {
                startActivity(new Intent(SplashActivity.this, DashboardActivity.class));
            } else {
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }

            finish(); // Menutup SplashActivity agar tidak bisa di-back

        }, 2500);
    }
}