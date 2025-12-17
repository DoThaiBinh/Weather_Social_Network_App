package com.example.apptheodoithoitiet.Model;

public class requestResgister {
    public String sdt;
    public String fullname;

    public String password;
    public String email;
    public String link;

    public requestResgister() {
    }

    public requestResgister(String sdt, String fullname,  String password, String email, String link) {
        this.sdt = sdt;
        this.fullname = fullname;

        this.password = password;
        this.email = email;
        this.link = link;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
