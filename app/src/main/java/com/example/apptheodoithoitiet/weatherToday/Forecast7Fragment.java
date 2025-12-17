package com.example.apptheodoithoitiet.weatherToday;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.apptheodoithoitiet.Model.forecastdayModel;
import com.example.apptheodoithoitiet.R;
import com.google.gson.Gson;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link Forecast7Fragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class Forecast7Fragment extends Fragment {

    public TextView day5,nhietdo5,doam5,mua5, thoitiet5;
    public TextView day1,nhietdo1,doam1,mua1, thoitiet1;
    public TextView day2,nhietdo2,doam2,mua2, thoitiet2;
    public TextView day3,nhietdo3,doam3,mua3, thoitiet3;
    public TextView day4,nhietdo4,doam4,mua4, thoitiet4;
    public Forecast7Fragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static Forecast7Fragment newInstance(String param1, String param2) {
        Forecast7Fragment fragment = new Forecast7Fragment();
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
        View view=inflater.inflate(R.layout.fragment_forecast7, container, false);
        day1=view.findViewById(R.id.day1);
        nhietdo1=view.findViewById(R.id.temp1);
        doam1=view.findViewById(R.id.humidity1);
        mua1=view.findViewById(R.id.rain1);
        thoitiet1=view.findViewById(R.id.weather1);

        day2=view.findViewById(R.id.day2);
        nhietdo2=view.findViewById(R.id.temp2);
        doam2=view.findViewById(R.id.humidity2);
        mua2=view.findViewById(R.id.rain2);
        thoitiet2=view.findViewById(R.id.weather2);

        day3=view.findViewById(R.id.day3);
        nhietdo3=view.findViewById(R.id.temp3);
        doam3=view.findViewById(R.id.humidity3);
        mua3=view.findViewById(R.id.rain3);
        thoitiet3=view.findViewById(R.id.weather3);

        day4=view.findViewById(R.id.day4);
        nhietdo4=view.findViewById(R.id.temp4);
        doam4=view.findViewById(R.id.humidity4);
        mua4=view.findViewById(R.id.rain4);
        thoitiet4=view.findViewById(R.id.weather4);

        day5=view.findViewById(R.id.day5);
        nhietdo5=view.findViewById(R.id.temp5);
        doam5=view.findViewById(R.id.humidity5);
        mua5=view.findViewById(R.id.rain5);
        thoitiet5=view.findViewById(R.id.weather5);

        SharedPreferences sharedPreferences3 = requireContext().getSharedPreferences("dataWeatherForecast", MODE_PRIVATE);
        String ngay1 = sharedPreferences3.getString("forecastday0", null);
        Gson gson1 = new Gson();
        forecastdayModel obj1 = gson1.fromJson(ngay1, forecastdayModel.class);
        day1.setText(obj1.getDay().replace(" 7:00:00 AM",""));
        nhietdo1.setText("T:"+obj1.getNhietDoNgay()+"℃");
        doam1.setText("T:"+obj1.getNhietDoDem()+"℃");
        mua1.setText("Rain:"+obj1.getKhaNangMua()+"%");
        thoitiet1.setText(obj1.getThoiTiet());

        String ngay2 = sharedPreferences3.getString("forecastday1", null);
        Gson gson2 = new Gson();
        forecastdayModel obj2 = gson2.fromJson(ngay2, forecastdayModel.class);
        day2.setText(obj2.getDay().replace(" 7:00:00 AM",""));
        nhietdo2.setText("T:"+obj2.getNhietDoNgay()+"℃");
        doam2.setText("T:"+obj2.getNhietDoDem()+"℃");
        mua2.setText("Rain:"+obj2.getKhaNangMua()+"%");
        thoitiet2.setText(obj2.getThoiTiet());

        String ngay3 = sharedPreferences3.getString("forecastday2", null);
        Gson gson3 = new Gson();
        forecastdayModel obj3 = gson3.fromJson(ngay3, forecastdayModel.class);
        day3.setText(obj3.getDay().replace(" 7:00:00 AM",""));
        nhietdo3.setText("T:"+obj3.getNhietDoNgay()+"℃");
        doam3.setText("T:"+obj3.getNhietDoDem()+"℃");
        mua3.setText("Rain:"+obj3.getKhaNangMua()+"%");
        thoitiet3.setText(obj3.getThoiTiet());

        String ngay4 = sharedPreferences3.getString("forecastday3", null);
        Gson gson4 = new Gson();
        forecastdayModel obj4 = gson4.fromJson(ngay4, forecastdayModel.class);
        day4.setText(obj4.getDay().replace(" 7:00:00 AM",""));
        nhietdo4.setText("T:"+obj4.getNhietDoNgay()+"℃");
        doam4.setText("T:"+obj4.getNhietDoDem()+"℃");
        mua4.setText("Rain:"+obj4.getKhaNangMua()+"%");
        thoitiet4.setText(obj4.getThoiTiet());

        String ngay5 = sharedPreferences3.getString("forecastday4", null);
        Gson gson5 = new Gson();
        forecastdayModel obj5 = gson5.fromJson(ngay5, forecastdayModel.class);
        day5.setText(obj5.getDay().replace(" 7:00:00 AM",""));
        nhietdo5.setText("T:"+obj5.getNhietDoNgay()+"℃");
        doam5.setText("T:"+obj5.getNhietDoDem()+"℃");
        mua5.setText("Rain:"+obj5.getKhaNangMua()+"%");
        thoitiet5.setText(obj5.getThoiTiet());


        return view;
    }
}