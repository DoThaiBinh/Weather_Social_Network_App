package com.example.apptheodoithoitiet.weatherToday;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.apptheodoithoitiet.R;
import com.google.android.material.tabs.TabLayout;

public class WeatherFragment extends Fragment {

    TabLayout tabLayout;
    ViewPager viewPager;

    public WeatherFragment() {
        // Required empty public constructor
    }


    public static WeatherFragment newInstance(String param1, String param2) {
        WeatherFragment fragment = new WeatherFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_weather, container, false);
        // Inflate the layout for this fragment
        tabLayout= view.findViewById(R.id.taplayout);
        viewPager= view.findViewById(R.id.viewpager);
        weatherAdapter adapter= new weatherAdapter(getChildFragmentManager(), FragmentStatePagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        viewPager.setAdapter(adapter);
        tabLayout.setupWithViewPager(viewPager);
        // Đặt tab thứ 2 (vị trí 2) làm mặc định
        viewPager.setCurrentItem(1, false);
        return view;
    }
}