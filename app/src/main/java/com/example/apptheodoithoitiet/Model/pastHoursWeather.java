package com.example.apptheodoithoitiet.Model;

public class pastHoursWeather {
    public String thoiGian;
    public String nhietDo;
    public String doAm;
    public String mayChePhu;
    public String thoiTiet;

    public pastHoursWeather() {
    }

    public pastHoursWeather(String thoiGian, String nhietDo, String doAm, String mayChePhu, String thoiTiet) {
        this.thoiGian = thoiGian;
        this.nhietDo = nhietDo;
        this.doAm = doAm;
        this.mayChePhu = mayChePhu;
        this.thoiTiet = thoiTiet;
    }

    public String getThoiTiet() {
        return thoiTiet;
    }

    public void setThoiTiet(String thoiTiet) {
        this.thoiTiet = thoiTiet;
    }

    public String getMayChePhu() {
        return mayChePhu;
    }

    public void setMayChePhu(String mayChePhu) {
        this.mayChePhu = mayChePhu;
    }

    public String getDoAm() {
        return doAm;
    }

    public void setDoAm(String doAm) {
        this.doAm = doAm;
    }

    public String getNhietDo() {
        return nhietDo;
    }

    public void setNhietDo(String nhietDo) {
        this.nhietDo = nhietDo;
    }

    public String getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(String thoiGian) {
        this.thoiGian = thoiGian;
    }
}
