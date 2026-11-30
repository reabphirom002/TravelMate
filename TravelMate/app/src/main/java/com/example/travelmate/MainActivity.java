package com.example.travelmate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.travelmate.databinding.ActivityMainBinding;
import com.example.travelmate.ui.HomeFragment;
import com.example.travelmate.ui.ProfileFragment;
import com.example.travelmate.ui.SavedFragment; // 👉 Import ឱ្យគ្រប់

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ១. បង្ហាញ HomeFragment ជាដំបូងពេលចូល App
        loadFragment(new HomeFragment());

        // ២. ធ្វើឱ្យ Icon បង្ហាញពណ៌ដើម (មិនមាន Tint) - Optional
        binding.bottomNavigation.setItemIconTintList(null);

        // ៣. ចាប់ Event ពេលចុច Menu ខាងក្រោម
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.nav_saved) {
                selectedFragment = new SavedFragment();
            } else if (itemId == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
            return true;
        });
    }

    // Function ប្ដូរផ្ទាំង
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}