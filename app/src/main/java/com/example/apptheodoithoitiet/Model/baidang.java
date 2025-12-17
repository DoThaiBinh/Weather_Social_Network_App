package com.example.apptheodoithoitiet.Model;

import java.util.ArrayList;
import java.util.List;

public class baidang {
    public int id;
    public String ten;
    public String sdt;
    public String thoigian;
    public String noiDung;
    public String thoiTiet;
    public int like;
    public int dislike;
    public String hinhanh;
    public String avata;
    public int cmt;
    public double latitude;
    public double longitude;
    public String diachi;
    public double nhietdo;
    public double doam;
    public int ttlike;
    private List<comment> comments = new ArrayList<>();


    public String getAvata() {
        return avata;
    }

    public void setAvata(String avata) {
        this.avata = avata;
    }


    public baidang(int id, String ten, String sdt, String thoigian, String noiDung, String thoiTiet, int like, int dislike, String hinhanh, String avata, int cmt, double latitude, double longitude, String diachi, double nhietdo, double doam, int ttlike) {
        this.id = id;
        this.ten = ten;
        this.sdt = sdt;
        this.thoigian = thoigian;
        this.noiDung = noiDung;
        this.thoiTiet = thoiTiet;
        this.like = like;
        this.dislike = dislike;
        this.hinhanh = hinhanh;
        this.avata = avata;
        this.cmt = cmt;
        this.latitude = latitude;
        this.longitude = longitude;
        this.diachi = diachi;
        this.nhietdo = nhietdo;
        this.doam = doam;
        this.ttlike = ttlike;
    }



    public baidang() {
    }

    public int getTtlike() {
        return ttlike;
    }

    public void setTtlike(int ttlike) {
        this.ttlike = ttlike;
    }


    public String getThoiTiet() {
        return thoiTiet;
    }

    public void setThoiTiet(String thoiTiet) {
        this.thoiTiet = thoiTiet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getThoigian() {
        return thoigian;
    }

    public void setThoigian(String thoigian) {
        this.thoigian = thoigian;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public int getLike() {
        return (like);
    }

    public void setLike(int like) {
        this.like = like;
    }

    public int getDislike() {
        return (dislike);
    }

    public void setDislike(int dislike) {
        this.dislike = dislike;
    }

    public String getHinhanh() {
        return hinhanh;
    }

    public void setHinhanh(String hinhanh) {
        this.hinhanh = hinhanh;
    }

    public int getCmt() {
        return (cmt);
    }

    public void setCmt(int cmt) {
        this.cmt = cmt;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public double getNhietdo() {
        return nhietdo;
    }

    public void setNhietdo(double nhietdo) {
        this.nhietdo = nhietdo;
    }

    public double getDoam() {
        return doam;
    }

    public void setDoam(double doam) {
        this.doam = doam;
    }
    public List<comment> getComments() { return comments; }
    public void setComments(List<comment> comments) { this.comments = comments; }
}
