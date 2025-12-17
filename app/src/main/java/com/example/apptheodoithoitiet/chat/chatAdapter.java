package com.example.apptheodoithoitiet.chat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.Model.chat;
import com.example.apptheodoithoitiet.R;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class chatAdapter extends RecyclerView.Adapter<chatAdapter.chatViewHolder> {
    private Context context;
    private List<chat> mlistchat;
    private chatAdapter.OnItemClickListener mListener; // Sử dụng OnItemClickListener thay vì AdapterView.OnItemClickListener

    public chatAdapter(Context context, chatAdapter.OnItemClickListener listener) { // Thêm listener vào constructor
        this.context = context;
        this.mListener = listener; // Gán listener
    }

    public void setData(List<chat> list) {
        this.mlistchat = list;
        notifyDataSetChanged();  // QUAN TRỌNG!
    }


    @NonNull
    @Override
    public chatAdapter.chatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat, parent, false);
        return new chatAdapter.chatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull chatAdapter.chatViewHolder holder, int position) {
        chat ct = mlistchat.get(position);
        if (ct == null) return;
        try {
            holder.username.setText(ct.getUsername());
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
            Date date = inputFormat.parse(ct.getTime());
            String outputTime = outputFormat.format(date);


            holder.time.setText(outputTime);
            holder.lastmessage.setText(ct.getLastmessage());

            Glide.with(holder.userAvat.getContext())
                    .load(ct.getUserAvata()) // Giả sử getHinhanh() trả về String URL
                    .circleCrop() // Cắt hình ảnh thành hình tròn
                    .into(holder.userAvat);

            //sự kiện click Item chat
            holder.itemView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onItemClick(ct);
                }
            });
        }
        catch (Exception e){

        }

    }

    @Override
    public int getItemCount() {
        return mlistchat != null ? mlistchat.size() : 0;
    }

    public class chatViewHolder extends RecyclerView.ViewHolder {
        private ImageView userAvat;
        private TextView username, time, lastmessage;

        public chatViewHolder(@NonNull View itemView) {
            super(itemView);

            username = itemView.findViewById(R.id.username);
            userAvat = itemView.findViewById(R.id.userAvat);
            time = itemView.findViewById(R.id.time);
            lastmessage = itemView.findViewById(R.id.lastmessage);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(chat ct); // Khi một item được click

    }
}
