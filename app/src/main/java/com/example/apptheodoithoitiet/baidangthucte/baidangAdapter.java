package com.example.apptheodoithoitiet.baidangthucte;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.util.LocalePreferences;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;

import com.example.apptheodoithoitiet.Model.baidang;
import com.example.apptheodoithoitiet.Model.comment;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class baidangAdapter extends RecyclerView.Adapter<baidangAdapter.baidangViewHolder> {
    private Context context;
    private List<baidang> mlistbd;
    private OnItemClickListener mListener; // Sử dụng OnItemClickListener thay vì AdapterView.OnItemClickListener
    private itemCmtAdapter itemCmtAdapter;

    SharedPreferences sharedPreferences;
    public baidangAdapter(Context context, OnItemClickListener listener) { // Thêm listener vào constructor
        this.context = context;
        this.mListener = listener;
    }

    public void setData(List<baidang> list) {
        this.mlistbd = list;
    }

    @NonNull
    @Override
    public baidangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bai_dang, parent, false);
        return new baidangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull baidangAdapter.baidangViewHolder holder, int position) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("data", Context.MODE_PRIVATE);

        baidang bd = mlistbd.get(position);
        if (bd == null) return;
        try {
            holder.tvname.setText(bd.getTen());

            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
            Date date = inputFormat.parse(bd.getThoigian());
            String outputTime = outputFormat.format(date);

            holder.thoigian.setText(outputTime);
            holder.noidung.setText(bd.getNoiDung());
            holder.diachi.setText(bd.getDiachi());
            holder.like.setText(String.valueOf(bd.getLike()));
            holder.dislike.setText(String.valueOf(bd.getDislike()));
            holder.cmt.setText(String.valueOf(bd.getCmt()));
            Glide.with(holder.imgavt.getContext())
                    .load(bd.getAvata()) // Giả sử getHinhanh() trả về String URL
                   // .circleCrop() // Cắt hình ảnh thành hình tròn
                    .into(holder.imgavt);

            Glide.with(holder.imgthoitiet.getContext())
                    .load(bd.getHinhanh()) // Giả sử getHinhanh() trả về String URL
                   // .circleCrop() // Cắt hình ảnh thành hình tròn
                    .into(holder.imgthoitiet);

            // Khởi tạo itemCmtAdapter cho từng ViewHolder
            itemCmtAdapter adapter = new itemCmtAdapter(context, bd.getComments()); // Sử dụng danh sách comment của baidang
            holder.listcmt.setAdapter(adapter);
            //mở cửa sổ comment
            holder.commentbox.setVisibility(View.GONE);
            holder.editcmt.setText("");
            holder.cmt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (holder.commentbox.getVisibility()==View.VISIBLE){
                        holder.commentbox.setVisibility(View.GONE);
                    }
                    else{
                        holder.commentbox.setVisibility(View.VISIBLE);
                        adapter.setData(bd.getComments());
                    }
                }
            });
            holder.imvcmt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (holder.commentbox.getVisibility()==View.VISIBLE){
                        holder.commentbox.setVisibility(View.GONE);
                    }
                    else{
                        holder.commentbox.setVisibility(View.VISIBLE);
                        //gọi api lấy danh sách cmt
                         //commentList= new ArrayList<>();
                        ApiService.apiService.getCmt(String.valueOf(bd.getId())).enqueue(new Callback<List<comment>>() {
                            @Override
                            public void onResponse(Call<List<comment>> call, Response<List<comment>> response) {
                                if (response.isSuccessful() && response.body() != null ) {
                                    List<comment> commentList=response.body() ;
                                    bd.setComments(commentList);
                                    adapter.setData(commentList);
                                    //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<List<comment>> call, Throwable t) {
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });

//                        comment cmt1= new comment("avt", "Phan vân", "089889978","idcmt1","21:20 21/1/2025","Đẹp quá");
//                        comment cmt2= new comment("avt", "Phan vân", "089889978","idcmt1","21:20 21/1/2025","Đẹp quá, gút chopps");
//                        commentList.add(cmt1);
//                        commentList.add(cmt2);


                    }
                }
            });

            //nhấn nút gửi bình luận
            holder.sendcmt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //gọi api gửi bình luận
                    if(holder.editcmt.getText().toString().length()>0){
                            String tg = java.time.LocalDateTime.now()
                                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()));
                        //Toast.makeText(context, "Thời gian:"+ tg, Toast.LENGTH_SHORT).show();
                            comment newComment = new comment(sharedPreferences.getString("avat", ""), sharedPreferences.getString("fullname", ""), sharedPreferences.getString("sdt", ""), bd.getId(), tg,holder.editcmt.getText().toString());
                          //  comment newComment1 = new comment("avt", "User", "0839976113", 1, "tg","");
                            bd.getComments().add(newComment); // Thêm comment vào danh sách của baidang// đang lỗi không add
                            adapter.setData(bd.getComments()); // Cập nhật adapter
                        //gọi api

                        Call<String> call = ApiService.apiService.postCmt(newComment);
                        call.enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {
                                if (response.isSuccessful() && response.body() != null)  {
                                    String phanhoi = response.body();
                                    Toast.makeText(context, "Đã đăng bình luận của bạn", Toast.LENGTH_SHORT).show();
                                } else if (response.code() == 401) {
                                    Toast.makeText(context, "Thông tin không đúng", Toast.LENGTH_SHORT).show();
                                }else {
                                    // Các lỗi khác
                                    Toast.makeText(context, "Đã xảy ra lỗi! Vui lòng thử lại.", Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });


                        holder.editcmt.setText("");
                    }
                    else {
                        Toast.makeText(context, "Vui lòng nhập bình luận trước khi gửi", Toast.LENGTH_SHORT).show();
                    }


                }
            });
            // nếu đã like đổi màu
            if(bd.ttlike==1){
                Drawable drawable = context.getDrawable(R.drawable.boderradius50);
                if (drawable != null) {
                    holder.imvlike.setBackground(drawable);
                }
                holder.imvlike.setColorFilter(Color.parseColor("#FF039AFF"), PorterDuff.Mode.SRC_IN);
            }
            // nếu đã dislike
            if(bd.ttlike==2){
                // Thay đổi icon hoặc màu
                Drawable drawable = context.getDrawable(R.drawable.boderradius50);
                if (drawable != null) {
                    holder.imvdislike.setBackground(drawable);
                }
                holder.imvdislike.setColorFilter(Color.parseColor("#FF039AFF"), PorterDuff.Mode.SRC_IN);

            }

            holder.imvlike.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (ApiService.apiService == null) {
                        Toast.makeText(context, "API service not initialized", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (bd.getTtlike()!=1) {

                        //nếu đang chọn dislike thì hủy dislike
                        if(bd.getTtlike()==2){
                            ApiService.apiService.putUndislike(String.valueOf(bd.getId()),sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                                @Override
                                public void onResponse(Call<String> call, Response<String> response) {
                                    if (response.isSuccessful() && response.body() != null ) {
                                        bd.setDislike(bd.getDislike() - 1); // Cập nhật dữ liệu
                                        holder.dislike.setText(String.valueOf(bd.getDislike()));
                                        bd.setTtlike(0);
                                        // Khôi phục icon hoặc màu ban đầu
                                        holder.imvdislike.setBackground(null);
                                        holder.imvdislike.clearColorFilter();
                                        //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<String> call, Throwable t) {
                                    Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                        ApiService.apiService.putLike(String.valueOf(bd.getId()),sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {
                                String json = response.body();
                                if (json.equals("ok")) {
                                    bd.setLike(bd.getLike() + 1); // Cập nhật dữ liệu
                                    holder.like.setText(String.valueOf(bd.getLike()));
                                    bd.setTtlike(1);
                                    // Thay đổi icon hoặc màu
                                    Drawable drawable = context.getDrawable(R.drawable.boderradius50);
                                    if (drawable != null) {
                                        holder.imvlike.setBackground(drawable);
                                    }
                                    holder.imvlike.setColorFilter(Color.parseColor("#FF039AFF"), PorterDuff.Mode.SRC_IN);
                                    //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                t.printStackTrace();
                                Log.e("ApiError", "Lỗi kết nối: " + t.getMessage());
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });


                    } else { // nếu đang like
                        ApiService.apiService.putUnlike(String.valueOf(bd.getId()),sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {
                                if (response.isSuccessful() && response.body() != null ) {
                                    bd.setLike(bd.getLike() - 1); // Cập nhật dữ liệu
                                    holder.like.setText(String.valueOf(bd.getLike()));
                                    bd.setTtlike(0);
                                    // Khôi phục icon hoặc màu ban đầu
                                    holder.imvlike.setBackground(null);
                                    holder.imvlike.clearColorFilter();
                                    //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                }
            });
            holder.imvdislike.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (ApiService.apiService == null) {
                        Toast.makeText(context, "API service not initialized", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (bd.getTtlike()!=2) {

                        if(bd.getTtlike()==1){// nếu đang like thì unlike
                            ApiService.apiService.putUnlike(String.valueOf(bd.getId()), sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                                @Override
                                public void onResponse(Call<String> call, Response<String> response) {
                                    if (response.isSuccessful() && response.body() != null ) {
                                        bd.setLike(bd.getLike() - 1); // Cập nhật dữ liệu
                                        holder.like.setText(String.valueOf(bd.getLike()));
                                        bd.setTtlike(0);
                                        // Khôi phục icon hoặc màu ban đầu
                                        holder.imvlike.setBackground(null);
                                        holder.imvlike.clearColorFilter();
                                        //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<String> call, Throwable t) {
                                    Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        }

                        ApiService.apiService.putDislike(String.valueOf(bd.getId()), sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {
                                String json = response.body();
                                if (json.equals("ok")) {
                                    bd.setDislike(bd.getDislike() + 1); // Cập nhật dữ liệu
                                    holder.dislike.setText(String.valueOf(bd.getDislike()));
                                    bd.setTtlike(2);
                                    // Thay đổi icon hoặc màu
                                    Drawable drawable = context.getDrawable(R.drawable.boderradius50);
                                    if (drawable != null) {
                                        holder.imvdislike.setBackground(drawable);
                                    }
                                    holder.imvdislike.setColorFilter(Color.parseColor("#FF039AFF"), PorterDuff.Mode.SRC_IN);
                                    //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                t.printStackTrace();
                                Log.e("ApiError", "Lỗi kết nối: " + t.getMessage());
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });

                    } else  {
                        // đang chọn dislike thì bỏ dislike
                        ApiService.apiService.putUndislike(String.valueOf(bd.getId()), sharedPreferences.getString("sdt", "")).enqueue(new Callback<String>() {
                            @Override
                            public void onResponse(Call<String> call, Response<String> response) {
                                if (response.isSuccessful() && response.body() != null ) {
                                    bd.setDislike(bd.getDislike() - 1); // Cập nhật dữ liệu
                                    holder.dislike.setText(String.valueOf(bd.getDislike()));
                                    bd.setTtlike(0);
                                    // Khôi phục icon hoặc màu ban đầu
                                    holder.imvdislike.setBackground(null);
                                    holder.imvdislike.clearColorFilter();
                                    //Toast.makeText(context, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(context, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<String> call, Throwable t) {
                                Toast.makeText(context, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                }
            });



            holder.mapView.onCreate(null);
            holder.mapView.getMapAsync(googleMap -> {
                LatLng pos = new LatLng(bd.latitude, bd.longitude   );
                googleMap.addMarker(new MarkerOptions().position(pos).title("Vị trí"));
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15));
            });


            holder.mapView.setVisibility(View.GONE);
            holder.imvmap.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (holder.mapView.getVisibility()==View.VISIBLE){
                        holder.mapView.setVisibility(View.GONE);
                    }
                    else{
                        holder.mapView.setVisibility(View.VISIBLE);
                    }
                }
            });
        }
        catch (Exception e){

        }




    }


    @Override
    public int getItemCount() {
        return mlistbd != null ? mlistbd.size() : 0;
    }

    public class baidangViewHolder extends RecyclerView.ViewHolder {
        private ImageView imgthoitiet,imgavt,imvcmt,imvlike,imvdislike,imvmap;
        private TextView tvname, thoigian, noidung,like, dislike, cmt,diachi;
        private ConstraintLayout commentbox;
        private Button sendcmt;
        private EditText editcmt;
        private ListView listcmt;
        private MapView mapView;

        public baidangViewHolder(@NonNull View itemView) {
            super(itemView);
            imgthoitiet = itemView.findViewById(R.id.img_thoitiet);
            imgavt = itemView.findViewById(R.id.avata);
            tvname = itemView.findViewById(R.id.ten);
            thoigian = itemView.findViewById(R.id.thoigian);
            noidung = itemView.findViewById(R.id.noidung);
            diachi = itemView.findViewById(R.id.diachi);
            like = itemView.findViewById(R.id.like);
            dislike = itemView.findViewById(R.id.dislike);
            cmt = itemView.findViewById(R.id.cmt);
            commentbox = itemView.findViewById(R.id.commentLayout);
            imvcmt = itemView.findViewById(R.id.imageViewcmt);
            sendcmt = itemView.findViewById(R.id.sendcmt);
            editcmt = itemView.findViewById(R.id.editTextcmt);
            listcmt = itemView.findViewById(R.id.listcmt);
            imvlike = itemView.findViewById(R.id.imvlike);
            imvdislike = itemView.findViewById(R.id.imvdislike);
            mapView = itemView.findViewById(R.id.map_view);
            imvmap = itemView.findViewById(R.id.imvMap);

        }
    }

    public interface OnItemClickListener {
        void onItemClick(baidang db); // Khi một item được click

    }


}

