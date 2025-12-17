package com.example.apptheodoithoitiet.baidangthucte;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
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

import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.Model.message;
import com.example.apptheodoithoitiet.Model.postBaiDangModel;
import com.example.apptheodoithoitiet.Model.urlUploadImage;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;
import com.example.apptheodoithoitiet.chat.ChatOneActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PostActivity extends AppCompatActivity {
    public Button cancel, post, change;
    public Spinner spinnerweather;
    public TextView adr;
    private FusedLocationProviderClient fusedLocationClient;
    private String address = "111";
    public EditText noidung;
    public double toadox = 0.0, toadoy = 0.0;
    SharedPreferences sharedPreferences;

    private static final int REQUEST_CODE_PERMISSIONS = 101;
    private static final String[] REQUIRED_PERMISSIONS = new String[]{
            Manifest.permission.CAMERA,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_EXTERNAL_STORAGE
    };
    private static final int PICK_IMAGE_REQUEST = 102;
    private ImageView imvPost;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_post);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Khởi tạo các thành phần
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        cancel = findViewById(R.id.cancel);
        post = findViewById(R.id.post);
        change = findViewById(R.id.btnchangepicture);
        adr = findViewById(R.id.address);
        imvPost = findViewById(R.id.imvPost);
        spinnerweather = findViewById(R.id.weather);
        noidung = findViewById(R.id.editTextTextMultiLine);
        sharedPreferences= getSharedPreferences("data", MODE_PRIVATE);
        // Kiểm tra và yêu cầu quyền
        if (!allPermissionsGranted()) {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS);
        }

        // Lấy dữ liệu từ Intent (ảnh và thông tin khác)
        String photoPath = getIntent().getStringExtra("photoPath");
        String nhietdo = getIntent().getStringExtra("nhietdo");
        String doam = getIntent().getStringExtra("doam");

        // Hiển thị ảnh ban đầu nếu có
        if (photoPath != null) {
            try {
                Uri uri = Uri.parse(photoPath);
                Bitmap bitmap = getBitmapFromUri(uri);
                if (bitmap != null) {
                    bitmap = rotateBitmapIfNeeded(uri, bitmap);
                    imvPost.setImageBitmap(bitmap);

                } else {
                    Log.e("PostActivity", "Failed to decode bitmap from URI: " + photoPath);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Log.e("PostActivity", "Error loading image: " + e.getMessage());
            }
        }

        // Hiển thị nhiệt độ và độ ẩm (nếu có)
        if (nhietdo != null) {
            Toast.makeText(this, "Nhiệt độ: " + nhietdo + "°C", Toast.LENGTH_SHORT).show();
        }
        if (doam != null) {
            Toast.makeText(this, "Độ ẩm: " + doam + "%", Toast.LENGTH_SHORT).show();
        }

        // Cài đặt Spinner
        ArrayAdapter<String> adapterthoitiet = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Âm u", "Nắng", "Mưa", "Sương mù"}
        );
        adapterthoitiet.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerweather.setAdapter(adapterthoitiet);
        spinnerweather.setSelection(1);

        // Lấy vị trí cuối cùng
        getLastLocation();

        // Xử lý nút Change
        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });

        // Xử lý nút Cancel
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PostActivity.this, BottomnavigationActivity.class);
                intent.putExtra("fragment_to_show", "bai_dang_thuc_te");
                startActivity(intent);
                finish();
            }
        });

        // Xử lý nút Post
        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //đăng hình lên internet lưu trữ lấy url

                //call api
                postBaiDangModel bd= new postBaiDangModel();

                bd.ThoiGian="";
                bd.Link="";
                bd.Mota="";
                bd.LoaiThoiTiet=spinnerweather.getSelectedItemPosition();
                bd.NhietDo=1;
                bd.DoAm=1;
                bd.ToaDoX= String.valueOf(toadox);
                bd.ToaDoY= String.valueOf(toadoy);
                bd.Sdt=sharedPreferences.getString("sdt", "");
                bd.NoiDung=noidung.getText().toString();
                bd.DiaChi= address;
                bd.TrangThai=1;
                //gọi api upload ảnh lên internet
                Bitmap bitmap = ((BitmapDrawable) imvPost.getDrawable()).getBitmap();
                // Lưu bitmap thành file tạm
                File fileAnh = new File(getCacheDir(), "upload_image.jpg");
                try (FileOutputStream out = new FileOutputStream(fileAnh)) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out); // 100 = chất lượng gốc
                } catch (IOException e) {
                    e.printStackTrace();
                }
// Tạo RequestBody cho file
                RequestBody fileBody = RequestBody.create(fileAnh, MediaType.parse("image/jpeg"));
                MultipartBody requestBody = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("file", fileAnh.getName(), fileBody) // "file" phải trùng tên tham số IFormFile trong API
                        .build();


                ApiService.apiService.UploadImageToCloud(requestBody).enqueue(new Callback<urlUploadImage>() {
                    @Override
                    public void onResponse(Call<urlUploadImage> call, Response<urlUploadImage> response) {
                        if (response.isSuccessful() && response.body() != null ) {
                            Toast.makeText(PostActivity.this, "Đã upload ảnh thành công", Toast.LENGTH_SHORT).show();
                            urlUploadImage linkanh= response.body();

                            bd.Link=linkanh.url;
                            //gọi api add  vào db
                            ApiService.apiService.postBaiDang( bd).enqueue(new Callback<String>() {
                                @Override
                                public void onResponse(Call<String> call, Response<String> response) {
                                    if (response.isSuccessful() && response.body() != null ) {
                                        Toast.makeText(PostActivity.this, "Đã đăng bài thành công", Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(PostActivity.this, BottomnavigationActivity.class);
                                        intent.putExtra("fragment_to_show", "bai_dang_thuc_te");
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Toast.makeText(PostActivity.this, "Lỗi từ server insert : " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<String> call, Throwable t) {
                                    Toast.makeText(PostActivity.this, "Lỗi kết nối insert: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            Toast.makeText(PostActivity.this, "Lỗi từ server upload: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<urlUploadImage> call, Throwable t) {
                        Toast.makeText(PostActivity.this, "Lỗi kết nối upload: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });






            }
        });
    }

    private void getLastLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        String msg = String.format(Locale.US,
                                "Latitude: %.6f\nLongitude: %.6f",
                                location.getLatitude(), location.getLongitude());
                        toadox = location.getLatitude();
                        toadoy = location.getLongitude();
                        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                        List<Address> addresses = null;
                        try {
                            addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        if (!addresses.isEmpty()) {
                            address = addresses.get(0).getAddressLine(0);
                            Log.d("địa chỉ 1:", address);
                            adr.setText("Address: " + address);
                        }
                        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
                        Log.d("GPS", msg);
                        Log.d("x:", String.valueOf(toadox));
                        Log.d("y:", String.valueOf(toadoy));
                    } else {
                        Toast.makeText(this, "Cannot get location", Toast.LENGTH_SHORT).show();
                    }
                });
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
            Log.e("PostActivity", "Error opening input stream: " + e.getMessage());
        }
        return null;
    }

    private Bitmap rotateBitmapIfNeeded(Uri uri, Bitmap bitmap) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream != null) {
                ExifInterface exif = new ExifInterface(inputStream);
                inputStream.close();

                int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
                int rotationDegrees = 0;

                switch (orientation) {
                    case ExifInterface.ORIENTATION_ROTATE_90:
                        rotationDegrees = 90;
                        break;
                    case ExifInterface.ORIENTATION_ROTATE_180:
                        rotationDegrees = 180;
                        break;
                    case ExifInterface.ORIENTATION_ROTATE_270:
                        rotationDegrees = 270;
                        break;
                }

                if (rotationDegrees != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(rotationDegrees);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("PostActivity", "Error reading EXIF: " + e.getMessage());
        }
        return bitmap; // Trả về bitmap gốc nếu không cần xoay
    }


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
                        bitmap = rotateBitmapIfNeeded(selectedImageUri, bitmap);
                        imvPost.setImageBitmap(bitmap);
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







}
