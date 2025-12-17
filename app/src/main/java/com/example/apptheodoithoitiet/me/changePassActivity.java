package com.example.apptheodoithoitiet.me;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.MainActivity;
import com.example.apptheodoithoitiet.Model.changePassModel;
import com.example.apptheodoithoitiet.Model.responseMessage;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class changePassActivity extends AppCompatActivity {

    private Button btncancel, btnsubmit;
    private EditText oldpass, newpass, confirmpass;
    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_change_pass);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btncancel=findViewById(R.id.btncancel);
        btnsubmit=findViewById(R.id.btnsubmit);
        oldpass=findViewById(R.id.oldpass);
        newpass=findViewById(R.id.newpass);
        confirmpass=findViewById(R.id.confirmpass);
        sharedPreferences = getSharedPreferences("data", MODE_PRIVATE);
        String strsdt= sharedPreferences.getString("sdt", "");
        btncancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(changePassActivity.this, BottomnavigationActivity.class);
                intent.putExtra("fragment_to_show", "meFragment");
                startActivity(intent);
                finish();
            }
        });

        btnsubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(newpass.getText().toString().equals(confirmpass.getText().toString())){
                    changePassModel inf= new changePassModel();
                    inf.sdt=strsdt;
                    inf.oldpass=oldpass.getText().toString();
                    inf.newpass=newpass.getText().toString();
                    //call API
                    ApiService.apiService.changePass(inf).enqueue(new Callback<responseMessage>() {
                        @Override
                        public void onResponse(Call<responseMessage> call, Response<responseMessage> response) {
                            if (response.isSuccessful() && response.body() != null ) {
                                responseMessage mesage= response.body();
                                SharedPreferences.Editor editor1 = sharedPreferences.edit();
                                editor1.putString("password","" );
                                editor1.commit();
                                Toast.makeText(changePassActivity.this, mesage.message, Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(changePassActivity.this, MainActivity.class);
                                startActivity(intent);
                                finish();
                            } else {
                                Toast.makeText(changePassActivity.this, "Lỗi không đúng mật khẩu cũ " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<responseMessage> call, Throwable t) {
                            Toast.makeText(changePassActivity.this, "Lỗi kết nối db: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });


                }
                else {
                    Toast.makeText(changePassActivity.this, "Incorrect confirm password." , Toast.LENGTH_SHORT).show();
                    confirmpass.setText("");
                    newpass.setText("");
                    oldpass.setText("");
                }
            }
        });

    }
}