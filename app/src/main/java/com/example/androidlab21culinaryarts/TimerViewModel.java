package com.example.androidlab21culinaryarts;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.NumberPicker;

import com.example.androidlab21culinaryarts.components.TimerComponent;
import com.example.androidlab21culinaryarts.models.TimerModel;
import java.util.Locale;

public class TimerViewModel {
    private long time=-1;
    private CountDownTimer timer=null;
    private final TimerModel model;
    private final TimerComponent uiComponent;
    private boolean isPaused=true;
    private final Context context;
    private final Runnable runAfterComplete;

    public TimerViewModel(TimerModel model, TimerComponent uiComponent, Context context, Runnable runAfterComplete) {
        this.model=model;
        this.uiComponent = uiComponent;
        this.context=context;
        this.runAfterComplete=runAfterComplete;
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
                if (runAfterComplete!=null)
                    runAfterComplete.run();
                timer = null;
                time= model.time_in_seconds*1000;
                changeTimerText(time);
                isPaused=true;
                uiComponent.changeCurrentTimeState(true);
                System.out.println("Timer Finished!");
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

    public void resetTimerFromDialog(){
        time=model.time_in_seconds*1000;
        System.out.println(time);
        if (timer!=null){
            timer.cancel();
            timer = null;
        }

        isPaused = true;
        uiComponent.changeCurrentTimeState(isPaused);
        changeTimerText(model.time_in_seconds*1000);
    }

    public void setTimerFromDialog(Context context) {
        LayoutInflater inflater = LayoutInflater.from(context);

        View view = inflater.inflate(R.layout.dialog_time_picker, null);

        NumberPicker hourPicker = view.findViewById(R.id.np_hour);
        hourPicker.setMaxValue(23);
        hourPicker.setMinValue(0);

        NumberPicker minutePicker = view.findViewById(R.id.np_minute);
        minutePicker.setMaxValue(59);

        NumberPicker secondPicker = view.findViewById(R.id.np_second);
        secondPicker.setMinValue(1);
        secondPicker.setMaxValue(59);

        new AlertDialog.Builder(context)
                .setTitle("Выберите время")
                .setView(view)
                .setPositiveButton("OK", (dialog, which) -> {
                    int h = hourPicker.getValue();
                    int m = minutePicker.getValue();
                    int s = secondPicker.getValue();

                    System.out.println("time chosen:"+(h*3600000+m*60000+s*1000));
                    pauseTimer();
                    time = (h * 3600000L + m * 60000L + s * 1000L);
                    changeTimerText(time);
                })
                .show();
    }

    public void bindUIEvents(){
        uiComponent.playButton.setOnClickListener(v ->{
            if (timer==null || isPaused)
                startTimer();
            else
                pauseTimer();
        });

        uiComponent.resetButton.setOnClickListener(v -> {
            resetTimerFromDialog();
        });

        uiComponent.timerText.setOnClickListener(v ->{
            setTimerFromDialog(context);
        });
    }
}
