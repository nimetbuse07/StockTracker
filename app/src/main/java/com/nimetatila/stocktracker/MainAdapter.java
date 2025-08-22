package com.nimetatila.stocktracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class MainAdapter extends RecyclerView.Adapter<MainAdapter.MainViewHolder> {

    private ArrayList<Urun> urunList;

    public MainAdapter(ArrayList<Urun> urunList) {
        this.urunList = urunList;
    }

    @NonNull
    @Override
    public MainViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_item, parent, false);
        return new MainViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MainViewHolder holder, int position) {
        Urun urun = urunList.get(position);
        holder.txtUrunAdi.setText(urun.getUrunAdi());
        holder.txtStok.setText("Stok: " + urun.getStok());
    }

    @Override
    public int getItemCount() {
        return urunList.size();
    }

    public static class MainViewHolder extends RecyclerView.ViewHolder {
        TextView txtUrunAdi, txtStok;

        public MainViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUrunAdi = itemView.findViewById(R.id.txtUrunAdi);
            txtStok = itemView.findViewById(R.id.txtStok);
        }
    }
}
