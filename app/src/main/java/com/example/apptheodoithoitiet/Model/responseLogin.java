package com.example.apptheodoithoitiet.Model;

public class responseLogin {
    public String fullname;
    public String sdt;
    public String avat;
    public String email;

    public responseLogin() {
    }

    public responseLogin(String fullname, String sdt, String avat, String email) {
        this.fullname = fullname;
        this.sdt = sdt;
        this.avat = avat;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAvat() {
        return avat;
    }

    public void setAvat(String avat) {
        this.avat = avat;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
}
