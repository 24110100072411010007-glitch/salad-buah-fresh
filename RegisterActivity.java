package com.uas.padhilahsabiraaz_zahra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Import database helper
import com.uas.padhilahsabiraaz_zahra.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {
    private EditText etUser, etPass;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper = new DatabaseHelper(this);
        etUser = findViewById(R.id.etRegUser);
        etPass = findViewById(R.id.etRegPass);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show();
            } else if (dbHelper.registerUser(user, pass)) {
                Toast.makeText(this, "Registrasi Berhasil! Silakan Login.", Toast.LENGTH_SHORT).show();
                finish(); // Menutup halaman register dan kembali ke LoginActivity
            } else {
                Toast.makeText(this, "Registrasi Gagal / Username sudah terdaftar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}