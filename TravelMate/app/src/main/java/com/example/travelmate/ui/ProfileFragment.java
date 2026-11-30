package com.example.travelmate.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.travelmate.R;
import com.example.travelmate.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private SharedPreferences prefs;
    private String currentUserEmail;
    private String PREF_IMAGE_KEY;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Init Prefs
        prefs = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        currentUserEmail = prefs.getString("userEmail", "No Email");

        // 👉 Key នេះត្រូវតែដូចគ្នាជាមួយ LoginActivity & SettingsFragment
        PREF_IMAGE_KEY = "profile_image_" + currentUserEmail;

        updateUI(); // Load ទិន្នន័យមកបង្ហាញ

        // Events...
        binding.tvEditProfile.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), EditProfileActivity.class));
        });

        binding.tvSettings.setOnClickListener(v -> {
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new SettingsFragment());
            transaction.addToBackStack(null);
            transaction.commit();
        });

        binding.btnLogout.setOnClickListener(v -> {
            // Clear Session តែមិនលុបរូបភាពចេញពី Prefs (ទុកឱ្យ Login ក្រោយឃើញវិញ)
            SharedPreferences.Editor editor = prefs.edit();
            editor.remove("isLoggedIn");
            editor.remove("userId"); // លុប ID
            editor.apply();

            startActivity(new Intent(getActivity(), LoginActivity.class));
            getActivity().finish();
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        updateUI();
    }

    private void updateUI() {
        String name = prefs.getString("userName", "Traveler");
        String email = prefs.getString("userEmail", "");
        binding.tvName.setText(name);
        binding.tvEmail.setText(email);

        // 👉 ទាញ URL រូបភាពពី Session
        String imageUriString = prefs.getString(PREF_IMAGE_KEY, null);

        if (imageUriString != null) {
            // មានរូប -> បង្ហាញ
            Glide.with(this)
                    .load(imageUriString) // អាចជា Local URI ឬ URL ពី Server
                    .diskCacheStrategy(DiskCacheStrategy.ALL) // ប្រើ Cache ឱ្យលឿន
                    .placeholder(R.drawable.img_user)
                    .error(R.drawable.img_user)
                    .into(binding.ivProfile);
        } else {
            // អត់រូប -> ដាក់ Default
            binding.ivProfile.setImageResource(R.drawable.img_user);
        }
    }
}