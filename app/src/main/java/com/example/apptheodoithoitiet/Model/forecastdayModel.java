package com.example.apptheodoithoitiet.Model;

public class forecastdayModel {
    public String day;
    public String nhietDoNgay;
    public String nhietDoDem;
    public String khaNangMua ;
    public String thoiTiet ;

    public forecastdayModel() {
    }

    public forecastdayModel(String day, String nhietDoNgay, String nhietDoDem, String khaNangMua, String thoiTiet) {
        this.day = day;
        this.nhietDoNgay = nhietDoNgay;
        this.nhietDoDem = nhietDoDem;
        this.khaNangMua = khaNangMua;
        this.thoiTiet = thoiTiet;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getNhietDoNgay() {
        return nhietDoNgay;
    }

    public void setNhietDoNgay(String nhietDoNgay) {
        this.nhietDoNgay = nhietDoNgay;
    }

    public String getNhietDoDem() {
        return nhietDoDem;
    }

    public void setNhietDoDem(String nhietDoDem) {
        this.nhietDoDem = nhietDoDem;
    }

    public String getKhaNangMua() {
        return khaNangMua;
    }

    public void setKhaNangMua(String khaNangMua) {
        this.khaNangMua = khaNangMua;
    }

    public String getThoiTiet() {
        return thoiTiet;
    }

    public void setThoiTiet(String thoiTiet) {
        this.thoiTiet = thoiTiet;
    }
}
