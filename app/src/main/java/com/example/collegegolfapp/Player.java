package com.example.collegegolfapp;

public class Player {
    private String name;
    private int[] scores;

    public Player(String name) {
        this.name = name;
        this.scores = new int[18];
        for (int i = 0; i < 18; i++) {
            scores[i] = 0;
        }
    }

    public String getName() {
        return name;
    }

    public int getScore(int holeIndex) {
        if (holeIndex >= 0 && holeIndex < 18) {
            return scores[holeIndex];
        }
        return 0;
    }

    public void setScore(int holeIndex, int score) {
        if (holeIndex >= 0 && holeIndex < 18) {
            scores[holeIndex] = score;
        }
    }

    public int getTotalScore() {
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return total;
    }
}
