package com.example.apptheodoithoitiet.Model;

public class requestLogin {
    public String idnd;
    public String matkhau;

    public requestLogin() {
    }

    public requestLogin(String idnd, String matkhau) {
        this.idnd = idnd;
        this.matkhau = matkhau;
    }

    public String getIdnd() {
        return idnd;
    }

    public void setIdnd(String idnd) {
        this.idnd = idnd;
    }

    public String getMatkhau() {
        return matkhau;
    }

    public void setMatkhau(String matkhau) {
        this.matkhau = matkhau;
    }
}
