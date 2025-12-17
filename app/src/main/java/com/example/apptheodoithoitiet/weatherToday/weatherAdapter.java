package com.example.apptheodoithoitiet.weatherToday;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class weatherAdapter extends FragmentStatePagerAdapter {
    public int getCount() {
        return 3;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position){
            case 0: return new History7Fragment();
            case 1: return new WeatherTodayFragment();
            case 2: return new Forecast7Fragment();
            default: return new WeatherTodayFragment();
        }

    }

    public weatherAdapter(@NonNull FragmentManager fm, int behavior) {
        super(fm, behavior);
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        switch (position){
            case 0: return "History";
            case 1: return "Weather";
            case 2: return "Forecast";
            default: return "Weather";

        }
    }
}
