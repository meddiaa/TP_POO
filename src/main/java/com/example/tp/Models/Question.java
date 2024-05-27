package com.example.tp.Models;

public abstract class Question {
    private String enonce;
    private int score;

    public Question(String enonce){
        this.enonce = enonce;
        this.score = 0;
    }


    public int getScore() {
        return score;
    }

    public String getEnonce() {
        return enonce;
    }

    public void setEnonce(String enonce) {
        this.enonce = enonce;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
