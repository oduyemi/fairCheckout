package com.paysure.middlewarecheckout.logic.dto.ninePsb;

public class ExpiryTime {
    private int hours;
//    private int minutes;
//    private int seconds;
    private String date;

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

//    public int getMinutes() {
//        return minutes;
//    }
//
//    public void setMinutes(int minutes) {
//        this.minutes = minutes;
//    }
//
//    public int getSeconds() {
//        return seconds;
//    }
//
//    public void setSeconds(int seconds) {
//        this.seconds = seconds;
//    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
