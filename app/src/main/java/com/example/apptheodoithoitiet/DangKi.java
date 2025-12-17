package com.example.apptheodoithoitiet;


import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.apptheodoithoitiet.Model.requestResgister;
import com.example.apptheodoithoitiet.Model.responseLogin;
import com.example.apptheodoithoitiet.Model.responseMessage;
import com.example.apptheodoithoitiet.Model.urlUploadImage;
import com.example.apptheodoithoitiet.apiService.ApiService;
import com.example.apptheodoithoitiet.baidangthucte.PostActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DangKi extends AppCompatActivity {

    public EditText sdt, ten, username, pass, email,ma;
    public Button btnDangKy, uploadAvata;
    public TextView dangnhap,canhbao, guilai;
    public ImageView avt;
    String macode="";
    private static final int PICK_IMAGE_REQUEST = 102;
    private static final int REQUEST_CODE_PERMISSIONS = 101;
    private static final String[] REQUIRED_PERMISSIONS = new String[]{
            android.Manifest.permission.CAMERA,
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_EXTERNAL_STORAGE
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_ki);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sdt= findViewById(R.id.sdt);
        ten= findViewById(R.id.ten);

        pass= findViewById(R.id.etPassword);
        email= findViewById(R.id.etEmail);
        btnDangKy= findViewById(R.id.btndangki);
        dangnhap= findViewById(R.id.dangnhap);
        ma= findViewById(R.id.maXacThuc);
        canhbao= findViewById(R.id.canhbao);
        guilai= findViewById(R.id.guilai);
        uploadAvata= findViewById(R.id.btnUploadAvat);
        avt= findViewById(R.id.avat);
        // Kiểm tra và yêu cầu quyền
        if (!allPermissionsGranted()) {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS);
        }
        uploadAvata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });
        dangnhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(DangKi.this, MainActivity.class);
                startActivity(intent);
            }
        });

        btnDangKy.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                guilai.setText("Gửi lại");
                if(btnDangKy.getText().toString().equals("Register")){
                    // goi API xac thuc gmail
                    macode="";
                    ApiService.apiService.sendCodeEmail(email.getText().toString()).enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, Response<String> response) {
                            if (response.isSuccessful() && response.body() != null ) {
                                Toast.makeText(DangKi.this, "The code was sent to your email", Toast.LENGTH_SHORT).show();
                                macode = response.body();
                                //hiện ô nhaap ma
                                ma.setVisibility(View.VISIBLE);
                                //chuyển text button dang ki
                                btnDangKy.setText("Tiếp tục");
                            } else {
                                Toast.makeText(DangKi.this, "Let's type other email!", Toast.LENGTH_SHORT).show();

                            }
                        }

                        @Override
                        public void onFailure(Call<String> call, Throwable t) {
                            Toast.makeText(DangKi.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });


                }
                else {
                    if (ma.getText().toString().equals(macode)) {
                        // Gọi API đăng ký
                        requestResgister rs = new requestResgister();
                        rs.sdt = sdt.getText().toString();
                        rs.fullname = ten.getText().toString();
                        rs.email = email.getText().toString();
                        rs.password = pass.getText().toString();

                        // Gọi API upload ảnh lên internet
                        Bitmap bitmap = ((BitmapDrawable) avt.getDrawable()).getBitmap();
                        File fileAnh = new File(getCacheDir(), "upload_image.jpg");
                        try (FileOutputStream out = new FileOutputStream(fileAnh)) {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out);
                        } catch (IOException e) {
                            e.printStackTrace();
                            Toast.makeText(DangKi.this, "Lỗi lưu ảnh: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                            return; // Thoát nếu lưu ảnh thất bại
                        }

                        RequestBody fileBody = RequestBody.create(fileAnh, MediaType.parse("image/jpeg"));
                        MultipartBody requestBody = new MultipartBody.Builder()
                                .setType(MultipartBody.FORM)
                                .addFormDataPart("file", fileAnh.getName(), fileBody)
                                .build();

                        ApiService.apiService.UploadImageToCloud(requestBody).enqueue(new Callback<urlUploadImage>() {
                            @Override
                            public void onResponse(Call<urlUploadImage> call, Response<urlUploadImage> response) {
                                if (response.isSuccessful() && response.body() != null) {
                                    Toast.makeText(DangKi.this, "Đã upload ảnh thành công", Toast.LENGTH_SHORT).show();
                                    urlUploadImage linkanh = response.body();
                                    rs.link = linkanh.url;

                                    // Gọi API đăng ký vào DB
                                    ApiService.apiService.resgister(rs).enqueue(new Callback<responseMessage>() {
                                        @Override
                                        public void onResponse(Call<responseMessage> call, Response<responseMessage> response) {
                                            if (response.isSuccessful() && response.body() != null) {
                                                Toast.makeText(DangKi.this, "Đã đăng ký tài khoản thành công, vui lòng đăng nhập", Toast.LENGTH_SHORT).show();

                                                SharedPreferences sharedPreferences = getSharedPreferences("data", MODE_PRIVATE);
                                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                                editor.putString("sdt", rs.sdt);
                                                editor.putString("password", "");
                                                editor.apply(); // Sử dụng apply() thay vì commit() để tối ưu

                                                Intent intent = new Intent(DangKi.this, MainActivity.class);
                                                startActivity(intent);
                                                finish(); // Kết thúc Activity hiện tại để tránh quay lại
                                            } else {
                                                Toast.makeText(DangKi.this, "Lỗi đăng ký: " + response.code(), Toast.LENGTH_SHORT).show();
                                            }
                                        }

                                        @Override
                                        public void onFailure(Call<responseMessage> call, Throwable t) {
                                            Toast.makeText(DangKi.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                } else {
                                    Toast.makeText(DangKi.this, "Lỗi từ server upload: " + response.code(), Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<urlUploadImage> call, Throwable t) {
                                Toast.makeText(DangKi.this, "Lỗi kết nối upload: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    } else {
                        canhbao.setText("Mã xác thực không đúng");
                        guilai.setVisibility(View.VISIBLE);
                    }
                }
            }
        });

        guilai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //gui lai ma xac thuc
                ApiService.apiService.sendCodeEmail(email.getText().toString()).enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {
                        if (response.isSuccessful() && response.body() != null ) {
                            Toast.makeText(DangKi.this, "The code was sent to your email", Toast.LENGTH_SHORT).show();
                            macode = response.body();
                            //hiện ô nhaap ma
                            ma.setVisibility(View.VISIBLE);
                            //chuyển text button dang ki
                            btnDangKy.setText("Tiếp tục");
                        } else {
                            Toast.makeText(DangKi.this, "We have some error, try it later!", Toast.LENGTH_SHORT).show();

                        }
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {
                        Toast.makeText(DangKi.this, "Lỗi kết nối từ máy chủ: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
                guilai.setText("Đã gửi");
            }
        });



    }

    //upload anrh
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        } else {
            Toast.makeText(this, "No gallery app available", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();
            if (selectedImageUri != null) {
                try {
                    Bitmap bitmap = getBitmapFromUri(selectedImageUri);
                    if (bitmap != null) {
                        //bitmap = rotateBitmapIfNeeded(selectedImageUri, bitmap);
                        avt.setImageBitmap(bitmap);
                    } else {
                        Log.e("PostActivity", "Failed to decode selected image");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("PostActivity", "Error loading selected image: " + e.getMessage());
                }
            }
        }
    }

    private boolean allPermissionsGranted() {
        for (String permission : REQUIRED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_PERMISSIONS) {
            if (allPermissionsGranted()) {
                // Quyền đã được cấp, có thể mở gallery nếu cần
            } else {
                Toast.makeText(this, "Permissions not granted. Some features may not work.", Toast.LENGTH_SHORT).show();
            }
        }
    }
    private Bitmap getBitmapFromUri(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream != null) {
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                return bitmap;
            }
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("Activity", "Error opening input stream: " + e.getMessage());
        }
        return null;
    }

}