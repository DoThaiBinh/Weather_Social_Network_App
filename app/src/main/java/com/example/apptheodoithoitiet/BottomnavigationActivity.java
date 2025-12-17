package com.example.apptheodoithoitiet;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.baidangthucte.bai_dang_thuc_te_Fragment;
import com.example.apptheodoithoitiet.chat.chatFragment;
import com.example.apptheodoithoitiet.chup.chupNhanhFragment;
import com.example.apptheodoithoitiet.databinding.ActivityBottomnavigationBinding;
import com.example.apptheodoithoitiet.me.MeFragment;
import com.example.apptheodoithoitiet.weatherToday.WeatherFragment;
import com.example.apptheodoithoitiet.weatherToday.WeatherTodayFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class BottomnavigationActivity extends AppCompatActivity {
    ActivityBottomnavigationBinding binding;
    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBottomnavigationBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        binding.bottomNavigationView.setItemIconTintList(null);   // Bỏ tint để giữ màu gốc của icon
        //đặt padding cho bottom navigation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottomNavigationView), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            return insets;
        });

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);



        Intent intent = getIntent(); // nhận dữ liệu truyền từ intent
        if (intent != null && intent.hasExtra("fragment_to_show")) {
            String fragmentToShow = intent.getStringExtra("fragment_to_show");
            if ("bai_dang_thuc_te".equals(fragmentToShow)) {
                replaceFragment(new bai_dang_thuc_te_Fragment());
            } else if ("chat".equals(fragmentToShow)) {
                replaceFragment(new chatFragment());
            }else if ("meFragment".equals(fragmentToShow)) {
                replaceFragment(new MeFragment());
            }else if ("weatherToday".equals(fragmentToShow)) {
                replaceFragment(new WeatherTodayFragment());
            }
        } else {
            replaceFragment(new WeatherFragment()); // Fragment mặc định
        }
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.todayweather) {
                replaceFragment(new WeatherFragment());
            } else if (id == R.id.post) {
                replaceFragment(new bai_dang_thuc_te_Fragment());
            } else if (id == R.id.takepicture) {
                replaceFragment(new chupNhanhFragment());
            }else if (id == R.id.me) {
                replaceFragment(new MeFragment());
            }else if (id == R.id.chat) {
                replaceFragment(new chatFragment());
            }
            return true;
        });

    }
    private void replaceFragment(Fragment fragment){
        FragmentManager fragmentManager= getSupportFragmentManager();
        FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.contentMain,fragment);
        fragmentTransaction.commit();
    }
}