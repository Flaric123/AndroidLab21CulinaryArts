package com.example.androidlab21culinaryarts.models;

import androidx.annotation.RawRes;

public class TimerModel {
    public int cookingStep;
    public long time_in_seconds;
    @RawRes
    public final int finishSound;

    public TimerModel(int cookingStep, long time, @RawRes int finishSound) {
        this.cookingStep = cookingStep;
        this.time_in_seconds = time;
        this.finishSound=finishSound;
    }
}
