package com.example.travelmate.ui;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.travelmate.R;
import com.example.travelmate.data.TravelApi; // 👉 ប្រើ API
import com.example.travelmate.databinding.ActivityEditProfileBinding;
import com.example.travelmate.model.ApiResponse;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class EditProfileActivity extends AppCompatActivity {

    private ActivityEditProfileBinding binding;
    private SharedPreferences prefs;

    @Inject
    TravelApi travelApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        prefs = getSharedPreferences("UserSession", MODE_PRIVATE);

        // 1. Show current info
        String currentName = prefs.getString("userName", "");
        String userEmail = prefs.getString("userEmail", "");
        binding.etName.setText(currentName);

        // Show Image
        String profileKey = "profile_image_" + userEmail;
        String imageUrl = prefs.getString(profileKey, null);
        if (imageUrl != null) {
            Glide.with(this).load(Uri.parse(imageUrl))
                    .placeholder(R.drawable.img_user)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(binding.ivProfileEdit);
        }

        binding.btnBack.setOnClickListener(v -> finish());

        // 2. SAVE BUTTON
        binding.btnSave.setOnClickListener(v -> {
            String newName = binding.etName.getText().toString().trim();
            String newPass = binding.etPassword.getText().toString().trim();
            int userId = prefs.getInt("userId", -1);

            if (newName.isEmpty() || newPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (userId != -1) {
                // 👉 ហៅ API Update
                travelApi.updateUser(userId, newName, newPass).enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            ApiResponse apiResponse = response.body();

                            if (apiResponse.success) {
                                // ✅ ជោគជ័យ -> Update Session
                                prefs.edit().putString("userName", newName).apply();

                                Toast.makeText(EditProfileActivity.this, "Updated Successfully!", Toast.LENGTH_SHORT).show();
                                finish(); // បិទផ្ទាំងនេះ
                            } else {
                                Toast.makeText(EditProfileActivity.this, "Failed: " + apiResponse.message, Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(EditProfileActivity.this, "Server Error!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        Toast.makeText(EditProfileActivity.this, "Connection Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(this, "Session Error! Please Login again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}