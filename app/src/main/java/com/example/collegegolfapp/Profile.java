package com.example.collegegolfapp;

public class Profile {
    private String name;
    private String type; // "Player" or "Coach"
    private String detail; // Handicap for players, Role for coaches
    private String bio;

    public Profile(String name, String type, String detail, String bio) {
        this.name = name;
        this.type = type;
        this.detail = detail;
        this.bio = bio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
