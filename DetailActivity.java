package com.uas.padhilahsabiraaz_zahra.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.uas.padhilahsabiraaz_zahra.R;
import com.uas.padhilahsabiraaz_zahra.database.DatabaseHelper;
import com.uas.padhilahsabiraaz_zahra.model.Salad;

public class DetailActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private Salad salad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        dbHelper = new DatabaseHelper(this);
        salad = (Salad) getIntent().getSerializableExtra("SALAD_DATA");

        ImageView ivGambar = findViewById(R.id.ivDetailGambar);
        TextView tvNama = findViewById(R.id.tvDetailNama);
        TextView tvHarga = findViewById(R.id.tvDetailHarga);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);
        TextView tvKomp = findViewById(R.id.tvDetailKomp);

        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnHapus = findViewById(R.id.btnHapus);
        Button btnKembali = findViewById(R.id.btnKembali);

        if (salad != null) {
            tvNama.setText(salad.getNama());
            tvHarga.setText("Rp " + salad.getHarga());
            tvDesc.setText(salad.getDeskripsi());
            tvKomp.setText(salad.getKomposisi());

            if (salad.getGambar() != null && !salad.getGambar().isEmpty()) {
                ivGambar.setImageURI(Uri.parse(salad.getGambar()));
            } else {
                ivGambar.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, FormSaladActivity.class);
            intent.putExtra("EDIT_DATA", salad);
            startActivity(intent);
            finish();
        });

        btnHapus.setOnClickListener(v -> {
            dbHelper.deleteSalad(salad.getId());
            Toast.makeText(this, "Menu berhasil dihapus", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnKembali.setOnClickListener(v -> finish());
    }
}