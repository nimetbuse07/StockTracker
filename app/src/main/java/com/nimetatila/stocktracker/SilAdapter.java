package com.nimetatila.stocktracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SilAdapter extends RecyclerView.Adapter<SilAdapter.SilViewHolder> {

    private ArrayList<Urun> urunList;
    private FirebaseFirestore db;

    public SilAdapter (ArrayList<Urun> urunList) {
        this.urunList = urunList;
        db = FirebaseFirestore.getInstance();
    }
    @NonNull
    @Override
    public SilViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sil, parent, false);
        return new SilViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SilViewHolder holder, int position) {
        Urun urun = urunList.get(position);

        holder.txtUrunAdi.setText(urun.getUrunAdi());
        holder.txtStok.setText("Stok: " + urun.getStok());

        holder.silButton.setOnClickListener(v -> {
            if (urun.getId() != null) {
                db.collection("Urunler").document(urun.getId())
                        .delete()
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(v.getContext(), "Silindi: " + urun.getUrunAdi(), Toast.LENGTH_SHORT).show();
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

    public static class SilViewHolder extends RecyclerView.ViewHolder {
        TextView txtUrunAdi, txtStok;
        Button silButton;

        public SilViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUrunAdi = itemView.findViewById(R.id.txtUrunAdi);
            txtStok = itemView.findViewById(R.id.txtStok);
            silButton = itemView.findViewById(R.id.silButton);
        }
    }
}
