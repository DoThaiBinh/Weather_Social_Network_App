package com.example.apptheodoithoitiet.baidangthucte;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ListAdapter;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.Model.baidang;
import com.example.apptheodoithoitiet.Model.comment;
import com.example.apptheodoithoitiet.R;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class itemCmtAdapter extends ArrayAdapter<comment> {
    private Context context;
    private List<comment> commentList;

    public itemCmtAdapter(Context context, List<comment> commentList) {
        super(context, 0, commentList);
        this.context = context;
        this.commentList = commentList;
    }
    public void setData(List<comment> newList) {
        this.commentList.clear();
        this.commentList.addAll(newList);
        notifyDataSetChanged();
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_cmt, parent, false);
        }

        comment cmt = commentList.get(position);
        ImageView imgAvt = convertView.findViewById(R.id.avtUser);
        TextView tvName = convertView.findViewById(R.id.name);
        TextView tvTime = convertView.findViewById(R.id.time);
        TextView tvContent = convertView.findViewById(R.id.content);

        //Glide.with(context).load(cmt.getAvt()).into(imgAvt);
        Glide.with(imgAvt.getContext())
                .load(cmt.getAvt()) // Giả sử getHinhanh() trả về String URL
                .circleCrop() // Cắt hình ảnh thành hình tròn
                .into(imgAvt);
        tvName.setText(cmt.getName());

        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
        Date date = null;
        try {
            date = inputFormat.parse(cmt.getTime().toString());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        String outputTime = outputFormat.format(date);

        tvTime.setText(outputTime);
        tvContent.setText(cmt.getContent());

        return convertView;
    }
    public static class ViewHolder {
        TextView name, time, content;
         ImageView avtuser;
    }
}
