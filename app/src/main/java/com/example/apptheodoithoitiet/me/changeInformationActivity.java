package com.example.apptheodoithoitiet.me;


import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.Model.responseMessage;
import com.example.apptheodoithoitiet.Model.updateInfModel;
import com.example.apptheodoithoitiet.Model.urlUploadImage;
import com.example.apptheodoithoitiet.R;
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

public class changeInformationActivity extends AppCompatActivity {

    Button cancel, save, changeAvt;
    EditText name, email;
    ImageView avata;
    TextView phone;
    SharedPreferences sharedPreferences;
    private static final int PICK_IMAGE_REQUEST = 102;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_change_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPreferences = getSharedPreferences("data", MODE_PRIVATE);
        String strsdt= sharedPreferences.getString("sdt", "");
        String strname= sharedPreferences.getString("fullname", "");
        String stravat= sharedPreferences.getString("avat", "");
        String stremail= sharedPreferences.getString("email", "");
        cancel= findViewById(R.id.btncancel);
        name= findViewById(R.id.name);
        phone= findViewById(R.id.phone);
        avata= findViewById(R.id.imageViewavt);
        email= findViewById(R.id.gmail);
        changeAvt= findViewById(R.id.btnchangeavt);
        save= findViewById(R.id.btnsave);


        name.setText(strname);
        phone.setText(strsdt);
        email.setText(stremail);
        Glide.with(avata)
                .load(stravat) // Giả sử getHinhanh() trả về String URL
                // .circleCrop() // Cắt hình ảnh thành hình tròn
                .into(avata);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(changeInformationActivity.this, BottomnavigationActivity.class);
                intent.putExtra("fragment_to_show", "meFragment");
                startActivity(intent);
                finish();
            }
        });
        changeAvt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //call api upload
                Bitmap bitmap = ((BitmapDrawable) avata.getDrawable()).getBitmap();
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

                updateInfModel newinf= new updateInfModel();
                newinf.sdtOld=strsdt;
                newinf.email= email.getText().toString();
                newinf.name= name.getText().toString();
                ApiService.apiService.UploadImageToCloud(requestBody).enqueue(new Callback<urlUploadImage>() {
                    @Override
                    public void onResponse(Call<urlUploadImage> call, Response<urlUploadImage> response) {
                        if (response.isSuccessful() && response.body() != null ) {
                            Toast.makeText(changeInformationActivity.this, "Đã upload ảnh thành công", Toast.LENGTH_SHORT).show();
                            urlUploadImage linkanh= response.body();
                            newinf.newUrl=linkanh.url;



                            ApiService.apiService.updateInf(newinf).enqueue(new Callback<responseMessage>() {
                                @Override
                                public void onResponse(Call<responseMessage> call, Response<responseMessage> response) {
                                    if (response.isSuccessful() && response.body() != null ) {
                                        responseMessage mesage= response.body();
                                        SharedPreferences.Editor editor1 = sharedPreferences.edit();
                                        editor1.putString("avat",linkanh.url);
                                        editor1.putString("fullname",newinf.name);
                                        editor1.putString("email", newinf.email);
                                        editor1.commit();
                                        Toast.makeText(changeInformationActivity.this, mesage.message, Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(changeInformationActivity.this, BottomnavigationActivity.class);
                                        intent.putExtra("fragment_to_show", "meFragment");
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Toast.makeText(changeInformationActivity.this, "Lỗi từ server db: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<responseMessage> call, Throwable t) {
                                    Toast.makeText(changeInformationActivity.this, "Lỗi kết nối db: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });




                        } else {
                            Toast.makeText(changeInformationActivity.this, "Lỗi từ server upload: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<urlUploadImage> call, Throwable t) {
                        Toast.makeText(changeInformationActivity.this, "Lỗi kết nối upload: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });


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
                        avata.setImageBitmap(bitmap);
                    } else {
                        Log.e("changeinf", "Failed to decode selected image");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("changeinf", "Error loading selected image: " + e.getMessage());
                }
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
}