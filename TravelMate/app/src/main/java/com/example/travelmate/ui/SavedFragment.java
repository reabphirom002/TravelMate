package com.example.travelmate.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.travelmate.databinding.FragmentSavedBinding;
import com.example.travelmate.model.PopularDomain;

import java.util.ArrayList;

public class SavedFragment extends Fragment {

    private FragmentSavedBinding binding;
    private PopularAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSavedBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initSavedList();
    }

    private void initSavedList() {
        // ១. បង្កើតទិន្នន័យក្លែងក្លាយ (Mock Data)
        ArrayList<PopularDomain> savedList = new ArrayList<>();

        // 👉 ត្រូវប្រាកដថាឈ្មោះរូប (angkor, koh_rong...) មានក្នុង drawable
        savedList.add(new PopularDomain("Angkor Wat", "Siem Reap", "Historical Temple", 25, 4.9, "angkor"));
        savedList.add(new PopularDomain("Koh Rong", "Sihanoukville", "Beautiful Beach", 50, 4.8, "koh_rong"));
        savedList.add(new PopularDomain("Kirirom", "Kampong Speu", "Pine forest mountain", 10, 4.5, "cat_mountain"));

        // ២. ឆែកមើលទិន្នន័យ
        if (savedList.isEmpty()) {
            binding.tvEmpty.setVisibility(View.VISIBLE);
            binding.rvSaved.setVisibility(View.GONE);
        } else {
            binding.tvEmpty.setVisibility(View.GONE);
            binding.rvSaved.setVisibility(View.VISIBLE);

            // ៣. បង្ហាញក្នុង RecyclerView
            binding.rvSaved.setLayoutManager(new LinearLayoutManager(getContext()));
            adapter = new PopularAdapter(savedList);
            binding.rvSaved.setAdapter(adapter);
        }
    }
}