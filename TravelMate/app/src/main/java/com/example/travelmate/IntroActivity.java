package com.example.travelmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelmate.databinding.ActivityIntroBinding;
import com.example.travelmate.ui.LoginActivity; // 👉 Import LoginActivity

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class IntroActivity extends AppCompatActivity {

    private ActivityIntroBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityIntroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Event ចុច Get Started
        binding.btnGetStarted.setOnClickListener(v -> {

            // ឆែកមើលថាធ្លាប់ Login នៅ?
            SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
            boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);

            Intent intent;
            if (isLoggedIn) {
                // បើធ្លាប់ -> ទៅ Home
                intent = new Intent(IntroActivity.this, MainActivity.class);
            } else {
                // បើអត់ -> ទៅ Login
                intent = new Intent(IntroActivity.this, LoginActivity.class);
            }

            startActivity(intent);
            finish();
        });
    }
}