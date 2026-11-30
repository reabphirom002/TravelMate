package com.example.travelmate.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelmate.data.TravelApi; // 👉 ប្រើ API
import com.example.travelmate.databinding.ActivityRegisterBinding;
import com.example.travelmate.model.ApiResponse;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Inject
    TravelApi travelApi; // 👉 Inject API Service

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Event ចុចប៊ូតុង Register
        binding.btnRegister.setOnClickListener(v -> registerUser());

        // Event ចុច Login (Back)
        binding.tvLogin.setOnClickListener(v -> finish());
    }

    private void registerUser() {
        String name = binding.etName.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        // Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // 👉 ហៅ API Register (register.php)
        travelApi.register(name, email, password).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();

                    if (apiResponse.success) {
                        // --- ចុះឈ្មោះជោគជ័យ ---
                        Toast.makeText(RegisterActivity.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                        finish(); // បិទផ្ទាំងនេះ ដើម្បីត្រឡប់ទៅ Login វិញ
                    } else {
                        // --- បរាជ័យ (ឧ. Email មានគេប្រើហើយ) ---
                        Toast.makeText(RegisterActivity.this, apiResponse.message, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(RegisterActivity.this, "Server Error!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(RegisterActivity.this, "Connection Failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}