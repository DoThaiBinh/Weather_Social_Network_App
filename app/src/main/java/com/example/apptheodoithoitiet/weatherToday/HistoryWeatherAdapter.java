package com.example.apptheodoithoitiet.weatherToday;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.Model.comment;
import com.example.apptheodoithoitiet.Model.pastHoursWeather;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.baidangthucte.itemCmtAdapter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryWeatherAdapter extends ArrayAdapter<pastHoursWeather> {
    private Context context;
    private List<pastHoursWeather> wList;

    public HistoryWeatherAdapter(Context context, List<pastHoursWeather> wList) {
        super(context, 0, wList);
        this.context = context;
        this.wList = wList;
    }
    public void setData(List<pastHoursWeather> newList) {
        this.wList.addAll(newList);
        notifyDataSetChanged();
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        itemCmtAdapter.ViewHolder viewHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_historyweather, parent, false);
        }

        pastHoursWeather pastw = wList.get(position);
        TextView tvDay = convertView.findViewById(R.id.day);
        TextView tvNhietdo = convertView.findViewById(R.id.nhietdo);
        TextView tvDoam = convertView.findViewById(R.id.doam);
        TextView tvMayche = convertView.findViewById(R.id.mayche);
        TextView tvThoitiet = convertView.findViewById(R.id.thoitiet);

        tvDay.setText(pastw.getThoiGian());
        tvDoam.setText(pastw.getDoAm());
        tvNhietdo.setText(pastw.getNhietDo());
        tvMayche.setText(pastw.getMayChePhu());
        tvThoitiet.setText(pastw.getThoiTiet());

        return convertView;
    }
    public static class ViewHolder {

    }
}
