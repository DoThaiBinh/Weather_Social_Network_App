package com.example.apptheodoithoitiet.Model;

public class infPictureModel {
    public String time;
    public String url;
    public float temp;
    public float hmi;

    public infPictureModel() {
    }

    public infPictureModel(String time, String url, float temp, float hmi) {
        this.time = time;
        this.url = url;
        this.temp = temp;
        this.hmi = hmi;
    }
}
