package com.example.apptheodoithoitiet.Model;

public class weatherTodayModel {
    public String thoiGian;
    public String nhietDoNgay;
    public String nhietDoDem;
    public String doAm;
    public String thoiTietNgay;
    public String thoiTietDem;
    public String mayChePhu;
    public String khaNangMua;
    public String chiSoUV;

    public weatherTodayModel() {
    }

    public weatherTodayModel(String thoiGian, String nhietDoNgay, String nhietDoDem, String doAm, String thoiTietNgay, String thoiTietDem, String mayChePhu, String khaNangMua, String chiSoUV) {
        this.thoiGian = thoiGian;
        this.nhietDoNgay = nhietDoNgay;
        this.nhietDoDem = nhietDoDem;
        this.doAm = doAm;
        this.thoiTietNgay = thoiTietNgay;
        this.thoiTietDem = thoiTietDem;
        this.mayChePhu = mayChePhu;
        this.khaNangMua = khaNangMua;
        this.chiSoUV = chiSoUV;
    }

    public String getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(String thoiGian) {
        this.thoiGian = thoiGian;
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

    public String getDoAm() {
        return doAm;
    }

    public void setDoAm(String doAm) {
        this.doAm = doAm;
    }

    public String getThoiTietNgay() {
        return thoiTietNgay;
    }

    public void setThoiTietNgay(String thoiTietNgay) {
        this.thoiTietNgay = thoiTietNgay;
    }

    public String getThoiTietDem() {
        return thoiTietDem;
    }

    public void setThoiTietDem(String thoiTietDem) {
        this.thoiTietDem = thoiTietDem;
    }

    public String getMayChePhu() {
        return mayChePhu;
    }

    public void setMayChePhu(String mayChePhu) {
        this.mayChePhu = mayChePhu;
    }

    public String getKhaNangMua() {
        return khaNangMua;
    }

    public void setKhaNangMua(String khaNangMua) {
        this.khaNangMua = khaNangMua;
    }

    public String getChiSoUV() {
        return chiSoUV;
    }

    public void setChiSoUV(String chiSoUV) {
        this.chiSoUV = chiSoUV;
    }
}
