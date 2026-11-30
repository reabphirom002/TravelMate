package com.example.travelmate.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.travelmate.databinding.ActivityAllPlacesBinding;
import com.example.travelmate.model.PopularDomain;

import java.util.ArrayList;

public class AllPlacesActivity extends AppCompatActivity {

    private ActivityAllPlacesBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAllPlacesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 1. ប៊ូតុង Back (ត្រឡប់ទៅ Home)
        binding.btnBack.setOnClickListener(v -> finish());

        // 2. ទទួលទិន្នន័យពី Intent (ដែលផ្ញើពី HomeFragment)
        // getSerializableExtra("all_data") ត្រូវតែប្រើ key ដូចគ្នា
        ArrayList<PopularDomain> allPlaces = (ArrayList<PopularDomain>) getIntent().getSerializableExtra("all_data");

        // 3. បង្ហាញក្នុង RecyclerView
        if (allPlaces != null && !allPlaces.isEmpty()) {
            binding.rvAllPlaces.setLayoutManager(new LinearLayoutManager(this));

            // ប្រើ PopularAdapter ដដែល (Reusability)
            PopularAdapter adapter = new PopularAdapter(allPlaces);
            binding.rvAllPlaces.setAdapter(adapter);
        }
    }
}