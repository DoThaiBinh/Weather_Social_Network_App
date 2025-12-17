package com.example.apptheodoithoitiet.chat;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.Model.chat;
import com.example.apptheodoithoitiet.Model.message;
import com.example.apptheodoithoitiet.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class chatOneAdapter extends RecyclerView.Adapter<chatOneAdapter.chatOneViewHolder>{
    private Context context;
    private List<message> mlistmessage;
    private chatOneAdapter.OnItemClickListener mListener; // Sử dụng OnItemClickListener thay vì AdapterView.OnItemClickListener

    public chatOneAdapter(Context context, chatOneAdapter.OnItemClickListener listener) { // Thêm listener vào constructor
        this.context = context;
        this.mListener = listener; // Gán listener
    }

    public void setData(List<message> list) {
        this.mlistmessage = list;
        notifyDataSetChanged();  // QUAN TRỌNG!
    }


    @NonNull
    @Override
    public chatOneAdapter.chatOneViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message, parent, false);
        return new chatOneAdapter.chatOneViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull chatOneAdapter.chatOneViewHolder holder, int position) {
        message ms = mlistmessage.get(position);
        if (ms == null) return;
        try {
            holder.message.setText(ms.getMessage());
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault());
            Date date = inputFormat.parse(ms.getTime());
            String outputTime = outputFormat.format(date);

            holder.time.setText(outputTime);
            if(ms.getFrom().equals("1")){
                //chuyển vij tr
                holder.messageContainer.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); //set thứ tự thành phần con từ Right to Left
                holder.messageContainer.setGravity(android.view.Gravity.RIGHT);

            }

        }
        catch (Exception e){

        }

    }

    @Override
    public int getItemCount() {
        return mlistmessage != null ? mlistmessage.size() : 0;
    }

    public class chatOneViewHolder extends RecyclerView.ViewHolder {

        private TextView message, time;
        private LinearLayout messageContainer;

        public chatOneViewHolder(@NonNull View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.message);
            time = itemView.findViewById(R.id.time);
            messageContainer = itemView.findViewById(R.id.messageContainer);

        }
    }

    public interface OnItemClickListener {
        void onItemClick(chat ct); // Khi một item được click

    }
}
