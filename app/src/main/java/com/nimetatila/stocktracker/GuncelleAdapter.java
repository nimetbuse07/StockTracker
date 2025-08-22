package com.nimetatila.stocktracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class GuncelleAdapter extends RecyclerView.Adapter<GuncelleAdapter.GuncelleViewHolder> {

    private ArrayList<Urun> urunList;
    private FirebaseFirestore db;

    public GuncelleAdapter (ArrayList<Urun> urunList) {
        this.urunList = urunList;
        db = FirebaseFirestore.getInstance();
    }
    @NonNull
    @Override
    public GuncelleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_guncelle, parent, false);
        return new GuncelleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GuncelleViewHolder holder, int position) {
        Urun urun = urunList.get(position);

        // Firestore'dan gelen mevcut değerleri EditText'e yaz
        holder.editUrunAdi.setText(urun.getUrunAdi());
        holder.editStok.setText(String.valueOf(urun.getStok()));

        holder.guncelleButton.setOnClickListener(v -> {
            if (urun.getId() != null) {
                String yeniUrunAdi = holder.editUrunAdi.getText().toString().trim();
                String yeniStokStr = holder.editStok.getText().toString().trim();

                if (yeniUrunAdi.isEmpty() || yeniStokStr.isEmpty()) {
                    Toast.makeText(v.getContext(), "Alanlar boş olamaz!", Toast.LENGTH_SHORT).show();
                    return;
                }

                int yeniStok = Integer.parseInt(yeniStokStr);

                db.collection("Urunler").document(urun.getId())
                        .update("urunAdi", yeniUrunAdi, "stok", yeniStok)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(v.getContext(), "Güncellendi: " + yeniUrunAdi, Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(v.getContext(), "Hata: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }
        });
    }


    @Override
    public int getItemCount() {
        return urunList.size();
    }

    public static class GuncelleViewHolder extends RecyclerView.ViewHolder {
        EditText editUrunAdi, editStok;
        Button guncelleButton;

        public GuncelleViewHolder(@NonNull View itemView) {
            super(itemView);
            editUrunAdi = itemView.findViewById(R.id.editUrunAdi);
            editStok = itemView.findViewById(R.id.editStok);
            guncelleButton = itemView.findViewById(R.id.guncelleButton);
        }
    }
}
