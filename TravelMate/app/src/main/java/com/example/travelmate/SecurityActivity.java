package com.example.travelmate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.travelmate.data.TravelApi; // 👉 ប្រើ API
import com.example.travelmate.databinding.ActivitySecurityBinding;
import com.example.travelmate.model.ApiResponse;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class SecurityActivity extends AppCompatActivity {

    private ActivitySecurityBinding binding;

    @Inject
    TravelApi travelApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySecurityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());

        binding.btnUpdate.setOnClickListener(v -> verifyAndChangePassword());
    }

    private void verifyAndChangePassword() {
        String oldPass = binding.etOldPass.getText().toString().trim();
        String newPass = binding.etNewPass.getText().toString().trim();
        String confirmPass = binding.etConfirmPass.getText().toString().trim();

        // 1. Validation
        if (oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(this, "New passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        int userId = prefs.getInt("userId", -1);
        String currentName = prefs.getString("userName", "User");

        if (userId == -1) {
            Toast.makeText(this, "Session Error! Please Login again.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 👉 2. ហៅ API ឆែក Password ចាស់សិន
        travelApi.checkOldPassword(userId, oldPass).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().success) {

                        // ✅ បើ Password ចាស់ត្រូវ -> ហៅ API ប្ដូរ Password ថ្មី
                        performUpdate(userId, currentName, newPass);

                    } else {
                        // ❌ បើខុស -> បង្ហាញ Error
                        Toast.makeText(SecurityActivity.this, "Incorrect Old Password!", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(SecurityActivity.this, "Connection Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Function សម្រាប់ Update ចូល Database
    private void performUpdate(int id, String name, String newPass) {
        travelApi.updateUser(id, name, newPass).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().success) {
                    Toast.makeText(SecurityActivity.this, "Password Changed Successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(SecurityActivity.this, "Update Failed!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(SecurityActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}