package com.example.apptheodoithoitiet.me;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.apptheodoithoitiet.MainActivity;
import com.example.apptheodoithoitiet.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MeFragment extends Fragment {
    SharedPreferences sharedPreferences;
    TextView fullname, tvsdt, tvemail;
    Button dangxuat, changeinf, changepass;
    ImageView avt;
    public MeFragment() {
        // Required empty public constructor
    }
    public static MeFragment newInstance(String param1, String param2) {
        MeFragment fragment = new MeFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_me, container, false);
         sharedPreferences = requireActivity().getSharedPreferences("data", MODE_PRIVATE);
        String sdt= sharedPreferences.getString("sdt", "");
        String name= sharedPreferences.getString("fullname", "");
        String avat= sharedPreferences.getString("avat", "");
        String email= sharedPreferences.getString("email", "");
        fullname= view.findViewById(R.id.ten);
        tvsdt= view.findViewById(R.id.sdt);
        tvemail= view.findViewById(R.id.email);
        dangxuat= view.findViewById(R.id.dangxuat);
        avt= view.findViewById(R.id.avat);
        changeinf= view.findViewById(R.id.thaydoiinf);
        changepass= view.findViewById(R.id.thaydoimk);

        fullname.setText("Full name: "+name.toString());
        tvsdt.setText("Phone number: "+sdt.toString());
        tvemail.setText("Email: "+email.toString());

        Glide.with(avt)
                .load(avat) // Giả sử getHinhanh() trả về String URL
                // .circleCrop() // Cắt hình ảnh thành hình tròn
                .into(avt);

        dangxuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getContext(), MainActivity.class);
                startActivity(intent);
            }
        });

        changeinf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getContext(), changeInformationActivity.class);
                startActivity(intent);
            }
        });
        changepass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getContext(), changePassActivity.class);
                startActivity(intent);
            }
        });
        return view;
    }
}