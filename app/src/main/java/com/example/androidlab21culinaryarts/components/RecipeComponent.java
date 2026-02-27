package com.example.androidlab21culinaryarts.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;

import com.example.androidlab21culinaryarts.R;
import com.google.android.material.chip.Chip;

public class RecipeComponent extends LinearLayoutCompat {
    public TextView recipeName, recipeType, recipeCuisine, recipeIngredients, recipeSteps;
    public Chip audioChip;
    public Button videoBtn;
    public VideoView videoView;

    public RecipeComponent(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public RecipeComponent(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public RecipeComponent(Context context) {
        super(context);
        init();
    }

    private void init(){
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        setLayoutParams(layoutParams);
        inflate(getContext(), R.layout.recipe, this);
        recipeName=findViewById(R.id.recipe_name);
        recipeType=findViewById(R.id.recipe_type);
        recipeCuisine=findViewById(R.id.recipe_cuisine);
        recipeIngredients=findViewById(R.id.recipe_ingredients);
        recipeSteps=findViewById(R.id.recipe_steps);
        audioChip=findViewById(R.id.audioChip);
        videoBtn=findViewById(R.id.videoBtn);
    }
}