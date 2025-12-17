package com.example.apptheodoithoitiet.weatherToday;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.example.apptheodoithoitiet.Model.infPictureModel;
import com.example.apptheodoithoitiet.R;

import java.util.ArrayList;

public class detailCameraActivity extends AppCompatActivity {
    TextView txtDetail, location, time, rtnow, temp, hmi;
    Button back, next, prev, play;
    ConstraintLayout tempChart, hmiChart;
    ImageView picture;
    int number=0;
    ArrayList<infPictureModel> listPicture= new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_camera);
         txtDetail = findViewById(R.id.txtDetail);
         back = findViewById(R.id.btnback);
         location = findViewById(R.id.txtlocation);
         time = findViewById(R.id.txtTime);
         picture = findViewById(R.id.picture);
         next = findViewById(R.id.btnnext);
         prev = findViewById(R.id.btnpre);
         play = findViewById(R.id.btnplay);
         rtnow = findViewById(R.id.txtnow);
         temp = findViewById(R.id.txtTemp);
         hmi = findViewById(R.id.txtHmi);
         hmiChart = findViewById(R.id.hmiChart);
         tempChart = findViewById(R.id.tempChart);

        String id = getIntent().getStringExtra("LOCATION_ID");
        String name = getIntent().getStringExtra("LOCATION_NAME");

        infPictureModel p1= new infPictureModel("20:10","https://res.cloudinary.com/dgrgcgmqi/image/upload/v1754794529/cld-sample-4.jpg",29,70);
        infPictureModel p2= new infPictureModel("20:20","https://res.cloudinary.com/dgrgcgmqi/image/upload/v1754794528/cld-sample-2.jpg",27,80);
        infPictureModel p3= new infPictureModel("20:30","https://res.cloudinary.com/dgrgcgmqi/image/upload/v1754794528/cld-sample-3.jpg",27,75);
        infPictureModel p4= new infPictureModel("20:40","https://res.cloudinary.com/dgrgcgmqi/image/upload/v1754794528/cld-sample-5.jpg",26,85);
        listPicture.add(p1);
        listPicture.add(p2);
        listPicture.add(p3);
        listPicture.add(p4);
        number=listPicture.size()-1;
        Glide.with(picture)
                .load(listPicture.get(number).url)
                .into(picture);
        time.setText(listPicture.get(number).time);
        temp.setText(String.valueOf(listPicture.get(number).temp) +"°C");
        hmi.setText(String.valueOf(listPicture.get(number).hmi) +" %");
        //đặt kích thước
        float scale = getResources().getDisplayMetrics().density;
        ConstraintLayout.LayoutParams params =(ConstraintLayout.LayoutParams) tempChart.getLayoutParams();
        int widthInPx = (int) (listPicture.get(number).temp * scale + 0.5f)*6;
        int heightInPx = (int) (20 * scale + 0.5f);
        params.width = widthInPx;
        params.height = heightInPx;
        tempChart.setLayoutParams(params);
        //đặt kích thước
        ConstraintLayout.LayoutParams params2 =(ConstraintLayout.LayoutParams) hmiChart.getLayoutParams();
        int widthInPx1 = (int) (listPicture.get(number).hmi * scale + 0.5f)*3;
        int heightInPx1 = (int) (20 * scale + 0.5f);
        params2.width = widthInPx1;
        params2.height = heightInPx1;
        hmiChart.setLayoutParams(params2);

        next.setEnabled(false);// khóa button
        prev.setEnabled(true);// khóa button

        rtnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                number=listPicture.size()-1;
                Glide.with(picture)
                        .load(listPicture.get(number).url)
                        .into(picture);
                time.setText(listPicture.get(number).time);
                temp.setText(String.valueOf(listPicture.get(number).temp) +"°C");
                hmi.setText(String.valueOf(listPicture.get(number).hmi) +" %");
                //đặt kích thước
                float scale = getResources().getDisplayMetrics().density;
                ConstraintLayout.LayoutParams params =(ConstraintLayout.LayoutParams) tempChart.getLayoutParams();
                int widthInPx = (int) (listPicture.get(number).temp * scale + 0.5f)*6;
                int heightInPx = (int) (20 * scale + 0.5f);
                params.width = widthInPx;
                params.height = heightInPx;
                tempChart.setLayoutParams(params);
                //đặt kích thước
                ConstraintLayout.LayoutParams params2 =(ConstraintLayout.LayoutParams) hmiChart.getLayoutParams();
                int widthInPx1 = (int) (listPicture.get(number).hmi * scale + 0.5f)*3;
                int heightInPx1 = (int) (20 * scale + 0.5f);
                params2.width = widthInPx1;
                params2.height = heightInPx1;
                hmiChart.setLayoutParams(params2);
                next.setEnabled(false);// khóa button
                prev.setEnabled(true);//
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(number<listPicture.size()-1){
                    number=number+1;
                    prev.setEnabled(true);//
                }
                else {
                    next.setEnabled(false);// khóa button
                }

                Glide.with(picture)
                        .load(listPicture.get(number).url)
                        .into(picture);
                time.setText(listPicture.get(number).time);
                temp.setText(String.valueOf(listPicture.get(number).temp) +"°C");
                hmi.setText(String.valueOf(listPicture.get(number).hmi) +" %");
                //đặt kích thước
                float scale = getResources().getDisplayMetrics().density;
                ConstraintLayout.LayoutParams params =(ConstraintLayout.LayoutParams) tempChart.getLayoutParams();
                int widthInPx = (int) (listPicture.get(number).temp * scale + 0.5f)*6;
                int heightInPx = (int) (20 * scale + 0.5f);
                params.width = widthInPx;
                params.height = heightInPx;
                tempChart.setLayoutParams(params);
                //đặt kích thước
                ConstraintLayout.LayoutParams params2 =(ConstraintLayout.LayoutParams) hmiChart.getLayoutParams();
                int widthInPx1 = (int) (listPicture.get(number).hmi * scale + 0.5f)*3;
                int heightInPx1 = (int) (20 * scale + 0.5f);
                params2.width = widthInPx1;
                params2.height = heightInPx1;
                hmiChart.setLayoutParams(params2);




            }
        });

        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(number>0){
                    number=number-1;
                    next.setEnabled(true);//
                }
                else {
                    prev.setEnabled(false);// khóa button
                }
                Glide.with(picture)
                        .load(listPicture.get(number).url)
                        .into(picture);
                time.setText(listPicture.get(number).time);
                temp.setText(String.valueOf(listPicture.get(number).temp)+"°C" );
                hmi.setText(String.valueOf(listPicture.get(number).hmi) +" %");
                //đặt kích thước
                float scale = getResources().getDisplayMetrics().density;
                ConstraintLayout.LayoutParams params =(ConstraintLayout.LayoutParams) tempChart.getLayoutParams();
                int widthInPx = (int) (listPicture.get(number).temp * scale + 0.5f)*6;
                int heightInPx = (int) (20 * scale + 0.5f);
                params.width = widthInPx;
                params.height = heightInPx;
                tempChart.setLayoutParams(params);
                //đặt kích thước
                ConstraintLayout.LayoutParams params2 =(ConstraintLayout.LayoutParams) hmiChart.getLayoutParams();
                int widthInPx1 = (int) (listPicture.get(number).hmi * scale + 0.5f)*3;
                int heightInPx1 = (int) (20 * scale + 0.5f);
                params2.width = widthInPx1;
                params2.height = heightInPx1;
                hmiChart.setLayoutParams(params2);
            }
        });
        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prev.setEnabled(false);
                next.setEnabled(false);
                Handler handler = new Handler();
                for(int i=number; i<= listPicture.size()-1;i++ ){
                    int index = i;
                    handler.postDelayed(() -> {
                        Glide.with(picture)
                                .load(listPicture.get(index).url)
                                .transition(DrawableTransitionOptions.withCrossFade(1000)) // hiệu ứng mờ dần 1 giây
                                .into(picture);
                        time.setText(listPicture.get(index).time);
                        temp.setText(String.valueOf(listPicture.get(index).temp) +"°C");
                        hmi.setText(String.valueOf(listPicture.get(index).hmi) +" %");
                        //đặt kích thước
                        float scale = getResources().getDisplayMetrics().density;
                        ConstraintLayout.LayoutParams params =(ConstraintLayout.LayoutParams) tempChart.getLayoutParams();
                        int widthInPx = (int) (listPicture.get(index).temp * scale + 0.5f)*6;
                        int heightInPx = (int) (20 * scale + 0.5f);
                        params.width = widthInPx;
                        params.height = heightInPx;
                        tempChart.setLayoutParams(params);
                        //đặt kích thước
                        ConstraintLayout.LayoutParams params2 =(ConstraintLayout.LayoutParams) hmiChart.getLayoutParams();
                        int widthInPx1 = (int) (listPicture.get(index).hmi * scale + 0.5f)*3;
                        int heightInPx1 = (int) (20 * scale + 0.5f);
                        params2.width = widthInPx1;
                        params2.height = heightInPx1;
                        hmiChart.setLayoutParams(params2);
                    }, (i - number) * 2000L); // delay mỗi ảnh 2 giây

                }
                next.setEnabled(false);// khóa button
                prev.setEnabled(true);// khóa button
            }
        });

        txtDetail.setText("ID: " + id + "\nTên địa điểm: " + name);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(detailCameraActivity.this, cameraAnotherPlaceActivity.class);
                startActivity(intent);
            }
        });

    }
}