package com.nimetatila.stocktracker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.nimetatila.stocktracker.databinding.ActivityMainBinding;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Urun> urunArrayList;
    private FirebaseFirestore db;
    private MainAdapter mainAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        db = FirebaseFirestore.getInstance();
        urunArrayList = new ArrayList<>();
        mainAdapter = new MainAdapter(urunArrayList);
        RecyclerView recyclerView = findViewById(R.id.recyclerView); // activity_main.xml içinde olmalı
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(mainAdapter);

        // Firestore'dan ürünleri sürekli dinle
        db.collection("Urunler").addSnapshotListener((QuerySnapshot value, com.google.firebase.firestore.FirebaseFirestoreException error) -> {
            if (error != null) {
                return;
            }
            urunArrayList.clear();
            for (DocumentSnapshot doc : value.getDocuments()) {
                Urun urun = doc.toObject(Urun.class);
                urun.setId(doc.getId());
                urunArrayList.add(urun);
            }
            mainAdapter.notifyDataSetChanged();
        });


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater=getMenuInflater();
        menuInflater.inflate(R.menu.stok_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.ekle_ürün){
            Intent intent=new Intent(this, DetailsActivity.class);
            startActivity(intent);
        } else if(item.getItemId()==R.id.sil_ürün){
            Intent intent=new Intent(this, SilActivity.class);
            startActivity(intent);
        }else if (item.getItemId()==R.id.güncelle_ürün){
            Intent intent=new Intent(this, GuncelleActivity.class);
            startActivity(intent);
        }
        return true;
    }

}