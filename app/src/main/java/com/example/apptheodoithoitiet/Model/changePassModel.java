package com.example.apptheodoithoitiet.Model;

public class changePassModel {
    public String sdt;
    public String oldpass;
    public String newpass;

    public changePassModel(String sdt, String oldpass, String newpass) {
        this.sdt = sdt;
        this.oldpass = oldpass;
        this.newpass = newpass;
    }

    public changePassModel() {
    }
}
