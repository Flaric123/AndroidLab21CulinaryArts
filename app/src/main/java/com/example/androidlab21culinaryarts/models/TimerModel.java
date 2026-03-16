package com.example.androidlab21culinaryarts.models;

public class TimerModel {
    public int cookingStep;
    public long time_in_seconds;

    public TimerModel(int cookingStep, long time) {
        this.cookingStep = cookingStep;
        this.time_in_seconds = time;
    }
}
