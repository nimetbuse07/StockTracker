package com.nimetatila.stocktracker;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.res.Configuration;
import android.os.Bundle;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class SilActivity extends AppCompatActivity {
    private ArrayList<Urun> urunArrayList;
    private SilAdapter silAdapter;
    private FirebaseFirestore db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sil);

        db = FirebaseFirestore.getInstance();

        urunArrayList = new ArrayList<>();
        silAdapter = new SilAdapter(urunArrayList);

        androidx.recyclerview.widget.RecyclerView recyclerView = findViewById(R.id.silRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(silAdapter);

        // Firestore'dan ürünleri dinle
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
            silAdapter.notifyDataSetChanged();
            
        });



    }
}