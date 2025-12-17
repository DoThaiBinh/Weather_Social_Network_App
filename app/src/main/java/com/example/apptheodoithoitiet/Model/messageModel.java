package com.example.apptheodoithoitiet.Model;

public class messageModel {
    public String ThoiGian;
    public String IdTinNhan ;

    public String IdNguoiGui ;

    public String IdNguoiNhan ;

    public String NoiDung ;

    public int TrangThai ;

    public messageModel() {
    }

    public messageModel(String thoiGian, String idTinNhan, String idNguoiGui, String idNguoiNhan, String noiDung, int trangThai) {
        ThoiGian = thoiGian;
        IdTinNhan = idTinNhan;
        IdNguoiGui = idNguoiGui;
        IdNguoiNhan = idNguoiNhan;
        NoiDung = noiDung;
        TrangThai = trangThai;
    }

    public String getThoiGian() {
        return ThoiGian;
    }

    public void setThoiGian(String thoiGian) {
        ThoiGian = thoiGian;
    }

    public String getIdTinNhan() {
        return IdTinNhan;
    }

    public void setIdTinNhan(String idTinNhan) {
        IdTinNhan = idTinNhan;
    }

    public String getIdNguoiGui() {
        return IdNguoiGui;
    }

    public void setIdNguoiGui(String idNguoiGui) {
        IdNguoiGui = idNguoiGui;
    }

    public String getIdNguoiNhan() {
        return IdNguoiNhan;
    }

    public void setIdNguoiNhan(String idNguoiNhan) {
        IdNguoiNhan = idNguoiNhan;
    }

    public String getNoiDung() {
        return NoiDung;
    }

    public void setNoiDung(String noiDung) {
        NoiDung = noiDung;
    }

    public int getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(int trangThai) {
        TrangThai = trangThai;
    }
}
