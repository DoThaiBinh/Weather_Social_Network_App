package com.example.apptheodoithoitiet.Model;

public class chat {
    public String userid;
    public String userAvata;
    public String username;
    public String time;
    public String lastmessage;

    public chat() {
    }

    public chat(String userid, String userAvata, String username, String time, String lastmessage) {
        this.userid = userid;
        this.userAvata = userAvata;
        this.username = username;
        this.time = time;
        this.lastmessage = lastmessage;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getUserAvata() {
        return userAvata;
    }

    public void setUserAvata(String userAvata) {
        this.userAvata = userAvata;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getLastmessage() {
        return lastmessage;
    }

    public void setLastmessage(String lastmessage) {
        this.lastmessage = lastmessage;
    }
}
