package com.uas.padhilahsabiraaz_zahra.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.uas.padhilahsabiraaz_zahra.R;
import com.uas.padhilahsabiraaz_zahra.database.DatabaseHelper;
import com.uas.padhilahsabiraaz_zahra.model.Salad;

public class FormSaladActivity extends AppCompatActivity {
    private EditText etNama, etHarga, etDesc, etKomp;
    private ImageView ivFormGambar;
    private DatabaseHelper dbHelper;
    private String selectedImageUri = "";
    private Salad editSalad = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_salad);

        dbHelper = new DatabaseHelper(this);

        TextView tvTitle = findViewById(R.id.tvFormTitle);
        etNama = findViewById(R.id.etFormNama);
        etHarga = findViewById(R.id.etFormHarga);
        etDesc = findViewById(R.id.etFormDesc);
        etKomp = findViewById(R.id.etFormKomp);
        ivFormGambar = findViewById(R.id.ivFormGambar);
        Button btnSimpan = findViewById(R.id.btnFormSimpan);

        // Cek jika aksi berupa EDIT DATA
        if (getIntent().hasExtra("EDIT_DATA")) {
            editSalad = (Salad) getIntent().getSerializableExtra("EDIT_DATA");
            if (editSalad != null) {
                tvTitle.setText("Edit Menu Salad");
                etNama.setText(editSalad.getNama());
                etHarga.setText(String.valueOf((int) editSalad.getHarga()));
                etDesc.setText(editSalad.getDeskripsi());
                etKomp.setText(editSalad.getKomposisi());
                if (editSalad.getGambar() != null && !editSalad.getGambar().isEmpty()) {
                    selectedImageUri = editSalad.getGambar();
                    ivFormGambar.setImageURI(Uri.parse(selectedImageUri));
                }
            }
        }

        // Klik pada gambar untuk memilih foto dari galeri
        ivFormGambar.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            startActivityForResult(intent, 101);
        });

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String hargaStr = etHarga.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String komp = etKomp.getText().toString().trim();

            if (nama.isEmpty() || hargaStr.isEmpty()) {
                Toast.makeText(this, "Nama dan Harga wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            double harga = Double.parseDouble(hargaStr);
            boolean sukses;

            if (editSalad == null) {
                sukses = dbHelper.insertSalad(nama, harga, desc, komp, selectedImageUri);
            } else {
                sukses = dbHelper.updateSalad(editSalad.getId(), nama, harga, desc, komp, selectedImageUri);
            }

            if (sukses) {
                Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101 && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            if (imageUri != null) {
                // Berikan hak akses persistable agar gambar tidak hilang saat aplikasi direstart
                try {
                    getContentResolver().takePersistableUriPermission(imageUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } catch (SecurityException e) {
                    e.printStackTrace();
                }
                selectedImageUri = imageUri.toString();
                ivFormGambar.setImageURI(imageUri);
                ivFormGambar.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
    }
}