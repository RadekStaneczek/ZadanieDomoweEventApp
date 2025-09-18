package com.example.eventapp;

public class Event {
    String title;
    String date;
    String shortDesc;
    String longDesc;
    String location;
    int imageResId;

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public Event(String title, String date, String shortDesc, String longDesc, String location,int imageId) {
        this.title = title;
        this.date = date;
        this.shortDesc = shortDesc;
        this.longDesc = longDesc;
        this.location = location;
        this.imageResId = imageId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getShortDesc() {
        return shortDesc;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public String getLongDesc() {
        return longDesc;
    }

    public void setLongDesc(String longDesc) {
        this.longDesc = longDesc;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
