package com.example.apptheodoithoitiet.chat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.Model.message;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.OkHttpClient;
import okhttp3.WebSocket;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChatOneActivity extends AppCompatActivity {
    public ImageView back, avt;
    public TextView name;
    public Button send;
    public EditText edmessage;
    chatOneAdapter adapter;
    List<message> messageList= new ArrayList<>();
    String idtn="";
    String id="";
    //mqtt
    private static final String TAG = "MainActivity";
    private MqttHelper mqttHelper;
    private  String TOPIC_CHAT = "";

    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat_one);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        back = findViewById(R.id.back);
        name = findViewById(R.id.username);
        send = findViewById(R.id.btnsend);
        edmessage = findViewById(R.id.message);
        avt = findViewById(R.id.userAvt);
        sharedPreferences= getSharedPreferences("data", MODE_PRIVATE);
        String sdt=sharedPreferences.getString("sdt", "");

        String avtUser="";
        Intent intent = getIntent();
        if(intent!= null){
            id=intent.getStringExtra("key_id_chat_user");
            avtUser=intent.getStringExtra("key_avt_chat_user");
            if(Integer.parseInt(sdt)< Integer.parseInt(id.toString())){
                idtn=sdt+id;
            }else{
                idtn=id+sdt;
            }
        }
        TOPIC_CHAT="chat/"+idtn;
        Glide.with(avt)
                .load(avtUser) // Giả sử getHinhanh() trả về String URL
                 .circleCrop() // Cắt hình ảnh thành hình tròn
                .into(avt);

        mqttHelper = new MqttHelper(
                "tcp://192.168.1.10:1884", // broker giống ESP32
                "AndroidClient-" + System.currentTimeMillis(),
                "admin",
                "password123"
        );

        mqttHelper.connect(new MqttCallback() {
            @Override
            public void connectionLost(Throwable cause) {
                Log.e(TAG, "MQTT connection lost", cause);
            }

            @Override
            public void messageArrived(String topic, MqttMessage message) {
                runOnUiThread(() -> {
                   // chatView.append("\nFriend: " + message.toString());
                    // nhận tin nhắn
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                    String currentTime = sdf.format(new Date());
                    message mssend= new message(message.toString(), currentTime,"0");
                    messageList.add(mssend);
                    adapter.setData(messageList); // Cập nhật dữ liệu cho adapter

                });
            }

            @Override
            public void deliveryComplete(IMqttDeliveryToken token) { }
        });

        // subscribe ngay khi kết nối xong
        new android.os.Handler().postDelayed(() -> mqttHelper.subscribe(TOPIC_CHAT+sdt), 2000);







        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(ChatOneActivity.this, BottomnavigationActivity.class);
                intent.putExtra("fragment_to_show", "chat");
                startActivity(intent);
                finish();
            }
        });


        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mqttHelper.publish(TOPIC_CHAT+id, edmessage.getText().toString());
                ApiService.apiService.postMessageChat(sdt,idtn,edmessage.getText().toString() ).enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {
                        if (response.isSuccessful() && response.body() != null ) {
                            //add vào list
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                            String currentTime = sdf.format(new Date());
                            message mssend= new message(edmessage.getText().toString(), currentTime,"1");
                            edmessage.setText("");
                            messageList.add(mssend);
                            adapter.setData(messageList); // Cập nhật dữ liệu cho adapter
                            //Toast.makeText(ChatOneActivity.this, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(ChatOneActivity.this, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {
                        Toast.makeText(ChatOneActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

            }
        });


        adapter = new chatOneAdapter(ChatOneActivity.this, ct -> {

//            Intent intent = new Intent(ChatOneActivity.this, ChatOneActivity.class); // Thay đổi activity theo nhu cầu
//            intent.putExtra("key_text_id", ct.getUserid()); // Gửi ìd
//            startActivity(intent);
        });


        getChatList();
        RecyclerView rcvbd = findViewById(R.id.messageList);

        rcvbd.setLayoutManager(new GridLayoutManager(ChatOneActivity.this, 1));
        rcvbd.setAdapter(adapter);





    }
    public void getChatList() {
//       message ms1= new message("Chào bạn", "21:11 21/11/2004","0");
//       message ms2= new message("Có chuyện gì không vậy", "21:12 21/11/2004","1");
//        messageList.add(ms1);
//        messageList.add(ms2);
        //gọi api lấy danh sách lịch sử tin nhắn
        ApiService.apiService.getHistoryChatOne(sharedPreferences.getString("sdt", ""),idtn).enqueue(new Callback<List<message>>() {
            @Override
            public void onResponse(Call<List<message>> call, Response<List<message>> response) {
                if (response.isSuccessful() && response.body() != null ) {
                    messageList=response.body() ;
                    adapter.setData(messageList); // Cập nhật dữ liệu cho adapter
                    //Toast.makeText(ChatOneActivity.this, "Thành công gọi API", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ChatOneActivity.this, "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<message>> call, Throwable t) {
                Toast.makeText(ChatOneActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });





    }
}