package com.example.travelmate.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.travelmate.AboutActivity;
import com.example.travelmate.R;
import com.example.travelmate.SecurityActivity;
import com.example.travelmate.data.TravelApi; // 👉 ប្រើ API
import com.example.travelmate.databinding.FragmentSettingsBinding;
import com.example.travelmate.model.ApiResponse;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private SharedPreferences prefs;
    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private String currentUserEmail;
    private String PREF_IMAGE_KEY;

    @Inject
    TravelApi travelApi; // 👉 Inject API Service

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Init Data
        prefs = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String savedName = prefs.getString("userName", "Guest");
        currentUserEmail = prefs.getString("userEmail", "");
        PREF_IMAGE_KEY = "profile_image_" + currentUserEmail;

        binding.tvProfileName.setText(savedName);
        binding.tvProfileEmail.setText(currentUserEmail);
        loadProfileImage();

        // 2. Image Picker
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri imageUri = result.getData().getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), imageUri);
                            uploadImageToServer(bitmap);
                        } catch (IOException e) { e.printStackTrace(); }
                    }
                }
        );

        // 3. Events
        binding.ivEditPhoto.setOnClickListener(v -> openGallery());
        binding.cardProfile.setOnClickListener(v -> openGallery());

        binding.tvEditProfileLink.setOnClickListener(v -> startActivity(new Intent(getActivity(), EditProfileActivity.class)));
        binding.btnSecurity.setOnClickListener(v -> startActivity(new Intent(getActivity(), SecurityActivity.class)));
        binding.btnAbout.setOnClickListener(v -> startActivity(new Intent(getActivity(), AboutActivity.class)));
        binding.btnLogout.setOnClickListener(v -> performLogout());

        // 👉 4. Delete Account Event
        binding.btnDeleteAccount.setOnClickListener(v -> {
            new AlertDialog.Builder(getContext())
                    .setTitle("Delete Account ⚠️")
                    .setMessage("This will permanently delete your account. Are you sure?")
                    .setPositiveButton("DELETE", (dialog, which) -> deleteAccountPermanently())
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        binding.tvProfileName.setText(prefs.getString("userName", "User"));
    }

    // --- Helper Methods ---

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    private void uploadImageToServer(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] imageBytes = byteArrayOutputStream.toByteArray();
        String imageString = Base64.encodeToString(imageBytes, Base64.DEFAULT);
        String imageName = "user_" + System.currentTimeMillis() + ".jpg";

        travelApi.uploadImage(imageString, imageName, currentUserEmail).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().success) {
                    String newUrl = "http://10.0.2.2/travelmate_api/images/" + imageName;
                    prefs.edit().putString(PREF_IMAGE_KEY, newUrl).apply();
                    loadProfileImage();
                    Toast.makeText(getContext(), "Uploaded!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Failed", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {}
        });
    }

    private void loadProfileImage() {
        String url = prefs.getString(PREF_IMAGE_KEY, null);
        if (url != null) {
            Glide.with(this).load(url)
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(true)
                    .into(binding.ivProfile);
        } else {
            binding.ivProfile.setImageResource(R.drawable.img_user);
        }
    }

    // 👉 Function លុប Account (API)
    private void deleteAccountPermanently() {
        travelApi.deleteUser(currentUserEmail).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().success) {
                        // ✅ លុបជោគជ័យ
                        prefs.edit().remove(PREF_IMAGE_KEY).apply(); // លុប Cache រូប
                        performLogout(); // ចាកចេញ
                        Toast.makeText(getContext(), "Account Deleted!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), "Failed: " + response.body().message, Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void performLogout() {
        prefs.edit().clear().apply();
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}