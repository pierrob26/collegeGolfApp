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

    public String getType() {
        return type;
    }

    public String getDetail() {
        return detail;
    }

    public String getBio() {
        return bio;
    }
}
