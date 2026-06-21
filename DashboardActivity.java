package com.uas.padhilahsabiraaz_zahra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

// Import dari folder masing-masing yang berada di sub-folder berbeda
import com.uas.padhilahsabiraaz_zahra.database.DatabaseHelper;
import com.uas.padhilahsabiraaz_zahra.preference.SharedPrefManager;

// Import FormSaladActivity karena file ini posisinya ada di dalam sub-folder activity
import com.uas.padhilahsabiraaz_zahra.activity.FormSaladActivity;

// PERHATIKAN: Tidak ada import untuk SaladAdapter dan LoginActivity
// karena keduanya sudah satu rumah (satu folder) dengan DashboardActivity!

public class DashboardActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private SaladAdapter adapter;
    private DatabaseHelper dbHelper;
    private SharedPrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dbHelper = new DatabaseHelper(this);
        prefManager = new SharedPrefManager(this);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ImageView btnLogout = findViewById(R.id.btnLogout);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        btnLogout.setOnClickListener(v -> {
            prefManager.setLogin(false);
            // Langsung memanggil LoginActivity tanpa perlu import
            startActivity(new Intent(DashboardActivity.this, LoginActivity.class));
            finish();
        });

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, FormSaladActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        // Langsung memanggil SaladAdapter tanpa perlu import
        adapter = new SaladAdapter(this, dbHelper.getAllSalads());
        recyclerView.setAdapter(adapter);
    }
}