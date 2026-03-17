package com.example.androidlab21culinaryarts.components;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.example.androidlab21culinaryarts.R;
import com.google.android.material.button.MaterialButton;

public class TimerComponent extends LinearLayout {

    public MaterialButton playButton,resetButton;
    public TextView timerText;

    public TimerComponent(Context context) {
        super(context);
        init();
    }

    public TimerComponent(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public TimerComponent(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public TimerComponent(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    public void init(){
        inflate(getContext(), R.layout.timer, this);
        playButton=findViewById(R.id.play_button);
        resetButton=findViewById(R.id.reset_button);
        timerText=findViewById(R.id.timer_text);
    }

    public void changeCurrentTimeState(boolean isPaused){
        if (isPaused)
            playButton.setIconResource(R.drawable.play_solid);
        else
            playButton.setIconResource(R.drawable.pause_solid);
    }
}
