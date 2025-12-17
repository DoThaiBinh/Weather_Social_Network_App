package com.example.apptheodoithoitiet;

import static android.app.PendingIntent.getActivity;
import android.Manifest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.TextView;
import android.widget.Toast;

import com.example.apptheodoithoitiet.Model.forecastdayModel;
import com.example.apptheodoithoitiet.Model.pastHoursWeather;
import com.example.apptheodoithoitiet.Model.requestLogin;
import com.example.apptheodoithoitiet.Model.responseLogin;
import com.example.apptheodoithoitiet.Model.weatherTodayModel;
import com.example.apptheodoithoitiet.apiService.ApiService;
import com.example.apptheodoithoitiet.baidangthucte.PostActivity;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    public EditText username, pass;
    public Button btnDangNhap, btndangky;
    public TextView canhbao;
    private static final int NOTIFICATION_PERMISSION_CODE = 100;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //cấp quyền thông báo
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(MainActivity.this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE);
            }
        }
        sharedPreferences= getSharedPreferences("data", MODE_PRIVATE);
        username=findViewById(R.id.etUsername);
        pass=findViewById(R.id.etPassword);
        btnDangNhap=findViewById(R.id.btnLogin);
        btndangky=findViewById(R.id.btnDangKy);
        canhbao=findViewById(R.id.canhbao);

        username.setText(sharedPreferences.getString("sdt", ""));
        pass.setText(sharedPreferences.getString("password", ""));

        SharedPreferences sharedPreferences1= getSharedPreferences("dataWeatherToday", MODE_PRIVATE);
        ApiService.apiService.getWeatherToday().enqueue(new Callback<weatherTodayModel>() {
            @Override
            public void onResponse(Call<weatherTodayModel> call, Response<weatherTodayModel> response) {
                if (response.isSuccessful() && response.body() != null ) {
                    weatherTodayModel wt= response.body();
                    SharedPreferences.Editor editor1 = sharedPreferences1.edit();
                    editor1.putString("thoiGian", wt.thoiGian);
                    editor1.putString("nhietdongay", wt.nhietDoNgay);
                    editor1.putString("nhietdodem", wt.nhietDoDem);
                    editor1.putString("doam", wt.doAm);
                    editor1.putString("thoitietngay", wt.thoiTietNgay);
                    editor1.putString("thoitietdem", wt.thoiTietDem);
                    editor1.putString("maychephu", wt.mayChePhu);
                    editor1.putString("chisouv", wt.chiSoUV);
                    editor1.commit();
                } else {
                    Toast.makeText(MainActivity.this, "Không thể lấy dữ liệu từ AccuWeather", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<weatherTodayModel> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        SharedPreferences sharedPreferences2 = getSharedPreferences("dataWeatherForecast", MODE_PRIVATE);
        ApiService.apiService.Get5DayForecast().enqueue(new Callback<List<forecastdayModel>>() {
            @Override
            public void onResponse(Call<List<forecastdayModel>> call, Response<List<forecastdayModel>> response) {
                if (response.isSuccessful() && response.body() != null ) {
                    List<forecastdayModel> list= response.body();
                    ArrayList<forecastdayModel> aList = new ArrayList<>(list);
                    SharedPreferences.Editor editor2 = sharedPreferences2.edit();
                    for(int i=0;i<5;i++){
                        //chuyển thành json để lưu forecastday0,...
                        Gson gson = new Gson();
                        String json = gson.toJson(aList.get(i));
                        editor2.putString("forecastday"+i, json);
                    }
                    editor2.commit();
                } else {
                    Toast.makeText(MainActivity.this, "Không thể lấy dữ liệu từ AccuWeather", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<List<forecastdayModel>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });


         SharedPreferences sharedPreferences3 = getSharedPreferences("dataHistoryWeather", MODE_PRIVATE);
        ApiService.apiService.GetPast24Hours().enqueue(new Callback<List<pastHoursWeather>>() {
            @Override
            public void onResponse(Call<List<pastHoursWeather>> call, Response<List<pastHoursWeather>> response) {
                if (response.isSuccessful() && response.body() != null ) {
                    List<pastHoursWeather> list= response.body();
                    ArrayList<pastHoursWeather> aList = new ArrayList<>(list);
                    SharedPreferences.Editor editor3 = sharedPreferences3.edit();
                    Gson gson = new Gson();
                    String json = gson.toJson(aList);   // Chuyển ArrayList thành JSON
                    editor3.putString("dataHistoryWeather24h", json); // Lưu vào SharedPreferences với 1 khóa duy nhất
                    editor3.commit();
                } else {
                    Toast.makeText(MainActivity.this, "Không thể lấy dữ liệu từ AccuWeather", Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<List<pastHoursWeather>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });











        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user= username.getText().toString();
                String pas= pass.getText().toString();
                requestLogin lg = new requestLogin(user,pas);
                ApiService.apiService.login(lg).enqueue(new Callback<responseLogin>() {
                    @Override
                    public void onResponse(Call<responseLogin> call, Response<responseLogin> response) {
                        if (response.isSuccessful() && response.body() != null ) {
                            Toast.makeText(MainActivity.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                            responseLogin rp= response.body();
                            Intent intent= new Intent(MainActivity.this, BottomnavigationActivity.class);
                            startActivity(intent);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            //editor.putString("username", username.getText().toString());
                            editor.putString("password", pass.getText().toString());
                            editor.putString("sdt", rp.sdt);
                            editor.putString("fullname", rp.fullname);
                            editor.putString("avat", rp.avat);
                            editor.putString("email", rp.email);
                            editor.commit();
                        } else {
                            try {
                                canhbao.setText(response.errorBody().string());
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<responseLogin> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });


            }
        });

        btndangky.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(MainActivity.this, DangKi.class);
                startActivity(intent);
            }
        });


    }



    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Quyền được cấp, có thể gửi thông báo
            } else {
                // Quyền bị từ chối, thông báo cho người dùng
                Toast.makeText(MainActivity.this, "Notification permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}