package com.example.apptheodoithoitiet.baidangthucte;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;

import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.Model.baidang;
import com.example.apptheodoithoitiet.R;
import com.example.apptheodoithoitiet.apiService.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link bai_dang_thuc_te_Fragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class bai_dang_thuc_te_Fragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    baidangAdapter mbaidangadapter;
    List<baidang> listbd;


    public bai_dang_thuc_te_Fragment() {
        // Required empty public constructor
    }

    public static bai_dang_thuc_te_Fragment newInstance(String param1, String param2) {
        bai_dang_thuc_te_Fragment fragment = new bai_dang_thuc_te_Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bai_dang_thuc_te, container, false);


        mbaidangadapter = new baidangAdapter(getContext(),
                bd -> {
            // Xử lý khi một item được click
            //Intent intent = new Intent(getContext(), Chitieu.class); // Thay đổi activity theo nhu cầu
            //intent.putExtra("key_text", bd.get); // Gửi tên danh mục
            //intent.putExtra("key_text_id", bd.getIdkhoangthuchi());
            //startActivity(intent);
                }
        );
        listbd = new ArrayList<>();
        getbaidang();
        RecyclerView rcvbd = view.findViewById(R.id.rcvbaidang);

        rcvbd.setLayoutManager(new GridLayoutManager(getContext(), 1));
        rcvbd.setAdapter(mbaidangadapter);

        //click bắt đầu đăng bài
        LinearLayout post = view.findViewById(R.id.post);
        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getContext(), PostActivity.class);
                startActivity(intent);
            }
        });

        return view; // Trả về view đã cấu hình
    }
    public void getbaidang() {
        SharedPreferences sharedPreferences;
        sharedPreferences= getActivity().getSharedPreferences("data", MODE_PRIVATE);

        ApiService.apiService.getBaiDang(sharedPreferences.getString("sdt", "")).enqueue(new Callback<List<baidang>>() {
            @Override
            public void onResponse(Call<List<baidang>> call, Response<List<baidang>> response) {
                if (response.isSuccessful()) {
                    List<baidang> baidangs = response.body();
                    if (baidangs != null && !baidangs.isEmpty()) {
                        listbd.clear();
                        listbd.addAll(baidangs);
                        mbaidangadapter.notifyDataSetChanged(); // Cập nhật giao diện sau khi thay đổi dữ liệu
                        //Toast.makeText(getContext(), "Thành công gọi API", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), "Dữ liệu trống", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Lỗi từ server: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<baidang>> call, Throwable t) {


                Toast.makeText(getContext(), "Lỗi  kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        mbaidangadapter.setData(listbd); // Cập nhật dữ liệu cho adapter

    }
    private void startNewActivity(Class<?> cls) {
        Intent intent = new Intent(getActivity(), cls);
        startActivity(intent);
    }

    private void startNewActivity(Class<?> cls, String keyText) {
        Intent intent = new Intent(getActivity(), cls);
        intent.putExtra("key_text", keyText);
        startActivity(intent);
    }
}