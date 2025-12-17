package com.example.apptheodoithoitiet.Model;

public class postBaiDangModel {
    public int IdBaiDang;

    public String ThoiGian ;

    public String Link ;

    public String Mota ;

    public int LoaiThoiTiet ;

    public double NhietDo ;

    public double DoAm ;

    public String ToaDoX ;

    public String ToaDoY ;

    public String Sdt ;

    public String NoiDung ;

    public String DiaChi ;

    public int TrangThai ;

    public postBaiDangModel() {
    }

    public postBaiDangModel(int idBaiDang, String thoiGian, String link, String mota, int loaiThoiTiet, double nhietDo, double doAm, String toaDoX, String toaDoY, String sdt, String noiDung, String diaChi, int trangThai) {
        IdBaiDang = idBaiDang;
        ThoiGian = thoiGian;
        Link = link;
        Mota = mota;
        LoaiThoiTiet = loaiThoiTiet;
        NhietDo = nhietDo;
        DoAm = doAm;
        ToaDoX = toaDoX;
        ToaDoY = toaDoY;
        Sdt = sdt;
        NoiDung = noiDung;
        DiaChi = diaChi;
        TrangThai = trangThai;
    }

    public int getIdBaiDang() {
        return IdBaiDang;
    }

    public void setIdBaiDang(int idBaiDang) {
        IdBaiDang = idBaiDang;
    }

    public String getThoiGian() {
        return ThoiGian;
    }

    public void setThoiGian(String thoiGian) {
        ThoiGian = thoiGian;
    }

    public String getLink() {
        return Link;
    }

    public void setLink(String link) {
        Link = link;
    }

    public String getMota() {
        return Mota;
    }

    public void setMota(String mota) {
        Mota = mota;
    }

    public int getLoaiThoiTiet() {
        return LoaiThoiTiet;
    }

    public void setLoaiThoiTiet(int loaiThoiTiet) {
        LoaiThoiTiet = loaiThoiTiet;
    }

    public double getNhietDo() {
        return NhietDo;
    }

    public void setNhietDo(double nhietDo) {
        NhietDo = nhietDo;
    }

    public double getDoAm() {
        return DoAm;
    }

    public void setDoAm(double doAm) {
        DoAm = doAm;
    }

    public String getToaDoX() {
        return ToaDoX;
    }

    public void setToaDoX(String toaDoX) {
        ToaDoX = toaDoX;
    }

    public String getToaDoY() {
        return ToaDoY;
    }

    public void setToaDoY(String toaDoY) {
        ToaDoY = toaDoY;
    }

    public String getSdt() {
        return Sdt;
    }

    public void setSdt(String sdt) {
        Sdt = sdt;
    }

    public String getNoiDung() {
        return NoiDung;
    }

    public void setNoiDung(String noiDung) {
        NoiDung = noiDung;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String diaChi) {
        DiaChi = diaChi;
    }

    public int getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(int trangThai) {
        TrangThai = trangThai;
    }
}
