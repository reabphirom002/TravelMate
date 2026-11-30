package com.example.travelmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.travelmate.data.TravelApi;
import com.example.travelmate.databinding.FragmentHomeBinding;
import com.example.travelmate.model.CategoryDomain;
import com.example.travelmate.model.PopularDomain;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private CategoryAdapter adapterCat;
    private PopularAdapter adapterPop;

    @Inject
    TravelApi travelApi;

    // 👉 1. បង្កើត List ជា Global Variable ដើម្បីទុកទិន្នន័យពី API
    private ArrayList<PopularDomain> popularList = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initCategories();
        loadPopularPlacesFromApi();

        // 👉 3. Event "See All" (យកទិន្នន័យដែលចាប់បានមកផ្ញើ)
        binding.tvSeeAll.setOnClickListener(v -> {
            if (popularList.isEmpty()) {
                Toast.makeText(getContext(), "Data is loading...", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(getActivity(), AllPlacesActivity.class);
                intent.putExtra("all_data", popularList); // ផ្ញើ List ទៅ
                startActivity(intent);
            }
        });
    }

    private void initCategories() {
        ArrayList<CategoryDomain> cats = new ArrayList<>();
        cats.add(new CategoryDomain("Beaches", "cat_beach"));
        cats.add(new CategoryDomain("Mountains", "cat_mountain"));
        cats.add(new CategoryDomain("Cities", "cat_city"));
        cats.add(new CategoryDomain("Nature", "cat_nature"));
        cats.add(new CategoryDomain("History", "cat_history"));

        binding.rvCategories.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        adapterCat = new CategoryAdapter(cats);
        binding.rvCategories.setAdapter(adapterCat);
    }

    private void loadPopularPlacesFromApi() {
        binding.rvPopular.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

        travelApi.getPlaces().enqueue(new Callback<List<PopularDomain>>() {
            @Override
            public void onResponse(Call<List<PopularDomain>> call, Response<List<PopularDomain>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    // 👉 2. ចាប់យកទិន្នន័យពី API មកដាក់ចូល Global List
                    popularList.clear();
                    popularList.addAll(response.body());

                    // បង្ហាញក្នុង RecyclerView
                    adapterPop = new PopularAdapter(popularList);
                    binding.rvPopular.setAdapter(adapterPop);

                } else {
                    Toast.makeText(getContext(), "Failed to load data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<PopularDomain>> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}