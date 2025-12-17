package com.example.apptheodoithoitiet.weatherToday;

import static android.content.Context.MODE_PRIVATE;

import static com.example.apptheodoithoitiet.apiService.ApiService.gson;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.example.apptheodoithoitiet.Model.pastHoursWeather;
import com.example.apptheodoithoitiet.R;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class History7Fragment extends Fragment {

    public ArrayList<pastHoursWeather> listWeather=new ArrayList<>();
    HistoryWeatherAdapter historyWeatherAdapter;
    public History7Fragment() {
        // Required empty public constructor

    }

    public static History7Fragment newInstance(String param1, String param2) {
        History7Fragment fragment = new History7Fragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_history7, container, false);

        SharedPreferences sharedPreferences3 =requireContext().getSharedPreferences("dataHistoryWeather", MODE_PRIVATE);
        String json = sharedPreferences3.getString("dataHistoryWeather24h", null);
        Type type = new TypeToken<ArrayList<pastHoursWeather>>() {}.getType();
        listWeather = gson.fromJson(json, type);
        Log.d("TAG", "số phần tử tring list 24h là:"+listWeather.size());

        historyWeatherAdapter= new HistoryWeatherAdapter(getContext(),listWeather);
        ListView listView= view.findViewById(R.id.history24h);
        listView.setAdapter(historyWeatherAdapter);
        historyWeatherAdapter.notifyDataSetChanged(); // cách 1
        //historyWeatherAdapter.setData(listWeather);  //cách 3


        return view;
    }
}