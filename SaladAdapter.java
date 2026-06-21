package com.uas.padhilahsabiraaz_zahra;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.uas.padhilahsabiraaz_zahra.R;
import com.uas.padhilahsabiraaz_zahra.activity.DetailActivity; // Import karena DetailActivity di sub-folder
import com.uas.padhilahsabiraaz_zahra.model.Salad;

import java.util.ArrayList;

public class SaladAdapter extends RecyclerView.Adapter<SaladAdapter.ViewHolder> {
    private Context context;
    private ArrayList<Salad> saladList;

    public SaladAdapter(Context context, ArrayList<Salad> saladList) {
        this.context = context;
        this.saladList = saladList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_salad, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Salad salad = saladList.get(position);
        holder.tvNama.setText(salad.getNama());
        holder.tvHarga.setText("Rp " + salad.getHarga());

        // Logika menampilkan gambar dari galeri jika ada
        if (salad.getGambar() != null && !salad.getGambar().isEmpty()) {
            holder.ivGambar.setImageURI(Uri.parse(salad.getGambar()));
            holder.ivGambar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            holder.ivGambar.setImageResource(android.R.drawable.ic_menu_gallery);
            holder.ivGambar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }

        holder.btnDetail.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("SALAD_DATA", salad);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return saladList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHarga;
        ImageView ivGambar;
        Button btnDetail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvItemNama);
            tvHarga = itemView.findViewById(R.id.tvItemHarga);
            ivGambar = itemView.findViewById(R.id.ivItemGambar);
            btnDetail = itemView.findViewById(R.id.btnItemDetail);
        }
    }
}