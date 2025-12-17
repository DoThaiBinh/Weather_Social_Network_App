package com.example.apptheodoithoitiet.weatherToday;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;

import com.example.apptheodoithoitiet.BottomnavigationActivity;
import com.example.apptheodoithoitiet.Model.MyLocation;
import com.example.apptheodoithoitiet.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class cameraAnotherPlaceActivity extends FragmentActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ArrayList<MyLocation> locations;
    private TextView back;
    private FusedLocationProviderClient fusedLocationClient;
    public double toadox = 0.0, toadoy = 0.0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera_another_place);

// Load map fragment
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);



        back= findViewById(R.id.tvBack);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(cameraAnotherPlaceActivity.this, BottomnavigationActivity.class);
                intent.putExtra("fragment_to_show", "weatherToday");
                startActivity(intent);
            }
        });
        // Khởi tạo danh sách vị trí
        locations = new ArrayList<>();
        locations.add(new MyLocation("1", "Bảo tàng điêu khắc Chăm", new LatLng(16.059178, 108.2216886)));
        locations.add(new MyLocation("2", "Công viên biển Đông", new LatLng(16.0695228, 108.2378403)));
        locations.add(new MyLocation("3", "Biển Mỹ Khê", new LatLng(16.0525957, 108.221534)));


    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        // Bật zoom
        mMap.getUiSettings().setZoomControlsEnabled(true);
        mMap.getUiSettings().setZoomGesturesEnabled(true);
        getLastLocation();
        // Tâm Hà Nội
        LatLng myLoca = new LatLng( toadox, toadoy);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(myLoca, 13));
        // Thêm marker màu xanh cho vị trí tâm
        mMap.addMarker(new MarkerOptions()
                .position(myLoca)
                .title("Bản đồ")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));

        // Thêm marker từ danh sách
        for (MyLocation loc : locations) {
            Marker marker = mMap.addMarker(new MarkerOptions()
                    .position(loc.getLatLng())
                    .title(loc.getName()));
            if (marker != null) {
                marker.setTag(loc.getId()); // gắn id
            }
        }

        // Sự kiện click marker
        mMap.setOnMarkerClickListener(marker -> {
            String locationId = (String) marker.getTag();
            String title = marker.getTitle();

            Intent intent = new Intent(cameraAnotherPlaceActivity.this, detailCameraActivity.class);
            intent.putExtra("LOCATION_ID", locationId);
            intent.putExtra("LOCATION_NAME", title);
            startActivity(intent);
            return true; // không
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
                        toadox = location.getLatitude();
                        toadoy = location.getLongitude();
                        Log.d("x:", String.valueOf(toadox));
                        Log.d("y:", String.valueOf(toadoy));

                        if (mMap != null) {
                            LatLng current = new LatLng(toadox, toadoy);
                            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(current, 13));
                            mMap.addMarker(new MarkerOptions()
                                    .position(current)
                                    .title("Vị trí hiện tại")
                                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
                        }
                    } else {
                        Toast.makeText(this, "Cannot get location", Toast.LENGTH_SHORT).show();
                    }
                });
    }

}