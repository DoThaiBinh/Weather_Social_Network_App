package com.example.apptheodoithoitiet.chat;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.apptheodoithoitiet.Model.baidang;
import com.example.apptheodoithoitiet.Model.chat;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;
import com.example.apptheodoithoitiet.baidangthucte.baidangAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link chatFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class chatFragment extends Fragment {

    chatAdapter chatAdapter;
    List<chat> chatList= new ArrayList<>();
    SharedPreferences sharedPreferences;
    public chatFragment() {
        // Required empty public constructor
    }


    public static chatFragment newInstance(String param1, String param2) {
        chatFragment fragment = new chatFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);
         sharedPreferences = requireActivity().getSharedPreferences("data", MODE_PRIVATE);

        chatAdapter = new chatAdapter(getContext(), ct -> {

            Intent intent = new Intent(getContext(), ChatOneActivity.class); // Thay đổi activity theo nhu cầu
            intent.putExtra("key_id_chat_user", ct.getUserid()); // Gửi ìd
            intent.putExtra("key_avt_chat_user", ct.getUserAvata()); // Gửi ìd
            startActivity(intent);
        });
        getChatList();
        RecyclerView rcvbd = view.findViewById(R.id.rcvchatList);

        rcvbd.setLayoutManager(new GridLayoutManager(getContext(), 1));
        rcvbd.setAdapter(chatAdapter);

        // Inflate the layout for this fragment
        return view;
    }
    public void getChatList() {
        ApiService.apiService.getChatList(sharedPreferences.getString("sdt", "").toString()).enqueue(new Callback<List<chat>>() {
            @Override
            public void onResponse(Call<List<chat>> call, Response<List<chat>> response) {
                if (response.isSuccessful() && response.body() != null ) {
                    chatList=response.body() ;
                    chatAdapter.setData(chatList); // Cập nhật dữ liệu cho adapter
                //    Toast.makeText(getContext(), "Thành công gọi API", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Lỗi từ server: " + (response.body() != null ? response.body() : response.code()), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<chat>> call, Throwable t) {
                Toast.makeText(getContext(), "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
//        chat ct1= new chat("1","","Trần khang","21/5","Ok nha");
//        chat ct2= new chat("2","","Trần văn khải","21/5","Hello");
//        chat ct3= new chat("3","","Trần khang","21/5","Kệ bạn");
//        chatList.add(ct1);
//        chatList.add(ct2);
//        chatList.add(ct3);
//        chatAdapter.setData(chatList); // Cập nhật dữ liệu cho adapter

    }
}