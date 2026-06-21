package com.uas.padhilahsabiraaz_zahra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Import helper dan preference dari foldernya masing-masing
import com.uas.padhilahsabiraaz_zahra.database.DatabaseHelper;
import com.uas.padhilahsabiraaz_zahra.preference.SharedPrefManager;

// Tidak perlu import RegisterActivity dan DashboardActivity jika ketiganya sama-sama di folder utama

public class LoginActivity extends AppCompatActivity {
    private EditText etUser, etPass;
    private DatabaseHelper dbHelper;
    private SharedPrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);
        prefManager = new SharedPrefManager(this);

        etUser = findViewById(R.id.etLoginUser);
        etPass = findViewById(R.id.etLoginPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnGoToRegister);

        btnLogin.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show();
            } else if (dbHelper.checkLogin(user, pass)) {
                prefManager.setLogin(true);
                // Berpindah ke DashboardActivity
                startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Username atau Password salah", Toast.LENGTH_SHORT).show();
            }
        });

        // Mengarah ke halaman RegisterActivity dengan sukses
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }
}