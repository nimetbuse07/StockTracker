package com.nimetatila.stocktracker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nimetatila.stocktracker.databinding.ActivityDetailsBinding;
import java.util.HashMap;
import java.util.Map;

public class DetailsActivity extends AppCompatActivity {


    private ActivityDetailsBinding binding;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        binding= ActivityDetailsBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);

        db = FirebaseFirestore.getInstance();
    }
    public void ekleButonClicked (View view){

        String urunAdi = binding.urunAdiEditText.getText().toString();
        String miktarStr = binding.urunMiktarEditText.getText().toString();

        if (urunAdi.isEmpty() || miktarStr.isEmpty()){
            String text = "Lutfen boş alanları doldurunuz";

            Toast.makeText(DetailsActivity.this, text, Toast.LENGTH_SHORT).show();
            return;
        }

        int urunMiktar = Integer.parseInt(miktarStr);

        Map<String, Object> urun = new HashMap<>();
        urun.put("urunAdi", urunAdi);
        urun.put("stok", urunMiktar);

        db.collection("Urunler")
                .add(urun)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(DetailsActivity.this, "Ürün eklendi", Toast.LENGTH_SHORT).show();

                    binding.urunAdiEditText.setText("");
                    binding.urunMiktarEditText.setText("");
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(DetailsActivity.this, "Hata: Ürün eklenemedi ", Toast.LENGTH_SHORT).show();
                });}
}