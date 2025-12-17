package com.example.apptheodoithoitiet.Model;

public class message {
    public String message;
    public String time;
    public String from;

    public message(String message, String time, String from) {
        this.message = message;
        this.time = time;
        this.from = from;
    }

    public message() {
    }
    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
