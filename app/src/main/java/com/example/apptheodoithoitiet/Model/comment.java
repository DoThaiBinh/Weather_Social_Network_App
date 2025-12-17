package com.example.apptheodoithoitiet.Model;

public class comment {
    public String avt;
    public String name;
    public String idUser;
    public int idBaiDang;
    public String time;
    public String content;

    public comment() {
    }

    public comment(String avt, String name, String idUser, int idBaiDang, String time, String content) {
        this.avt = avt;
        this.name = name;
        this.idUser = idUser;
        this.idBaiDang = idBaiDang;
        this.time = time;
        this.content = content;
    }

    public String getAvt() {
        return avt;
    }

    public void setAvt(String avt) {
        this.avt = avt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public int getIdBaiDang() {
        return idBaiDang;
    }

    public void setIdBaiDang(int idBaiDang) {
        this.idBaiDang = idBaiDang;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
