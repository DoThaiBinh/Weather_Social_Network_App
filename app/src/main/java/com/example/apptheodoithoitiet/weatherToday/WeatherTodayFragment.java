package com.example.apptheodoithoitiet.weatherToday;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.apptheodoithoitiet.R;

/**
 API from AccuWeather

 */
public class WeatherTodayFragment extends Fragment {

    public TextView thoiGian, tngay, tdem, doam, ttngay, ttdem, mayche, mua,uv;
    public Button viewCamera;

    public WeatherTodayFragment() {
        // Required empty public constructor
    }


    public static WeatherTodayFragment newInstance(String param1, String param2) {
        WeatherTodayFragment fragment = new WeatherTodayFragment();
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
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_weather_today, container, false);

        SharedPreferences sharedPreferences1= requireContext().getSharedPreferences("dataWeatherToday", MODE_PRIVATE);
        thoiGian= view.findViewById(R.id.day);
        tngay= view.findViewById(R.id.tngay);
        tdem= view.findViewById(R.id.tdem);
        doam= view.findViewById(R.id.humi);
        ttngay= view.findViewById(R.id.ttietngay);
        ttdem= view.findViewById(R.id.ttietdem);
        mayche= view.findViewById(R.id.mayChe);
        uv= view.findViewById(R.id.uv);
        viewCamera= view.findViewById(R.id.btnview);

        thoiGian.setText(sharedPreferences1.getString("thoiGian", "").replace(" 7:00:00 AM",""));
        tngay.setText(sharedPreferences1.getString("nhietdongay", "")+"℃");
        tdem.setText(sharedPreferences1.getString("nhietdodem", "")+"℃");
        doam.setText("Humidity: "+sharedPreferences1.getString("doam", "")+"%");
        ttngay.setText(sharedPreferences1.getString("thoitietngay", ""));
        ttdem.setText(sharedPreferences1.getString("thoitietdem", ""));
        mayche.setText("Cloudy cover: "+sharedPreferences1.getString("maychephu", "")+"%");
        uv.setText("UV: "+sharedPreferences1.getString("chisouv", ""));

        viewCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(),cameraAnotherPlaceActivity.class);
                startActivity(intent);
                
            }
        });


        return view;
    }
}