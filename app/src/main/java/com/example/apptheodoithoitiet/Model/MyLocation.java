package com.example.apptheodoithoitiet.Model;

import com.google.android.gms.maps.model.LatLng;

public class MyLocation {
    private String id;
    private String name;
    private LatLng latLng;

    public MyLocation(String id, String name, LatLng latLng) {
        this.id = id;
        this.name = name;
        this.latLng = latLng;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LatLng getLatLng() { return latLng; }
}
