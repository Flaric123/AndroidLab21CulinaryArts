package com.example.androidlab21culinaryarts;

import android.graphics.Color;
import android.os.CountDownTimer;

import com.example.androidlab21culinaryarts.components.TimerComponent;
import com.example.androidlab21culinaryarts.models.TimerModel;

import java.util.Locale;

public class TimerViewModel {
    private long time=-1;
    private CountDownTimer timer=null;
    private TimerModel model;
    private TimerComponent uiComponent;
    private boolean isPaused=false;

    public TimerViewModel(TimerModel model, TimerComponent uiComponent) {
        this.model=model;
        this.uiComponent = uiComponent;
        changeTimerText(model.time_in_seconds*1000);

        bindUIEvents();
    }

    public void changeTimerText(long time){
        long hour = (time / 3_600_000) % 24;
        long min = (time / 60_000) % 60;
        long sec = (time / 1000) % 60;

        uiComponent.timerText.setText(String.format(Locale.getDefault(),"%02d:%02d:%02d",hour,min,sec));
        if (time < 60_000)
            uiComponent.timerText.setTextColor(Color.RED);
        else
            uiComponent.timerText.setTextColor(Color.BLACK);
    }

    public void startTimer(){
        System.out.println(time);
        if (timer != null) {
            timer.cancel();
            timer = null;
        }

        if (time <= 0) {
            time = model.time_in_seconds*1000;
        }

        isPaused = false;
        uiComponent.changeCurrentTimeState(isPaused);
        timer = new CountDownTimer(time, 1000) {
            @Override
            public void onFinish() {
                timer = null;
                time= model.time_in_seconds*1000;
                changeTimerText(time);
            }
            @Override
            public void onTick(long millisUntilFinished) {
                changeTimerText(millisUntilFinished);
                time = millisUntilFinished;
            }
        }.start();
    }

    public void pauseTimer(){
        System.out.println(time);
        if (timer != null) {
            timer.cancel();
            timer = null;
            isPaused = true;
            uiComponent.changeCurrentTimeState(isPaused);
        }
    }

    public void resetTimer(){
        time=model.time_in_seconds*1000;
        System.out.println(time);
        if (timer!=null){
            timer.cancel();
            timer = null;
        }

        isPaused = false;
        this.time=time;
        uiComponent.changeCurrentTimeState(isPaused);
        changeTimerText(model.time_in_seconds*1000);
    }

    public void bindUIEvents(){
        uiComponent.playButton.setOnClickListener(v ->{
            if (timer==null || isPaused)
                startTimer();
            else
                pauseTimer();
        });

        uiComponent.resetButton.setOnClickListener(v -> {
            resetTimer();
        });
    }
}
