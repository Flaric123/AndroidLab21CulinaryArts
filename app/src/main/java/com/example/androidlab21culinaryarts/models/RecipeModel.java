package com.example.androidlab21culinaryarts.models;

public class RecipeModel {
    public String recipeLocale;
    public String recipeName;
    public String recipeCuisine;
    public String recipeType;
    public String recipeIngredients;
    public String[] recipeSteps;
    public Integer audio;
    public Integer video;
    public TimerModel[] timerData;

    public RecipeModel(String recipeLocale, String recipeName, String recipeCuisine, String recipeType, String recipeIngredients, String[] recipeSteps,int audio, int video) {
        this.recipeLocale = recipeLocale;
        this.recipeName = recipeName;
        this.recipeCuisine = recipeCuisine;
        this.recipeType = recipeType;
        this.recipeIngredients = recipeIngredients;
        this.recipeSteps = recipeSteps;
        this.audio=audio;
        this.video=video;
    }

    public RecipeModel(String recipeLocale, String recipeName, String recipeCuisine, String recipeType, String recipeIngredients, String[] recipeSteps,int audio, int video, TimerModel[] timerData) {
        this.recipeLocale = recipeLocale;
        this.recipeName = recipeName;
        this.recipeCuisine = recipeCuisine;
        this.recipeType = recipeType;
        this.recipeIngredients = recipeIngredients;
        this.recipeSteps = recipeSteps;
        this.audio=audio;
        this.video=video;
        this.timerData=timerData;
    }

    public RecipeModel(String recipeLocale, String recipeName, String recipeCuisine, String recipeType, String recipeIngredients, String[] recipeSteps) {
        this.recipeLocale = recipeLocale;
        this.recipeName = recipeName;
        this.recipeCuisine = recipeCuisine;
        this.recipeType = recipeType;
        this.recipeIngredients = recipeIngredients;
        this.recipeSteps = recipeSteps;
        this.audio=null;
        this.video=null;
    }

    public RecipeModel(String recipeLocale, String recipeName, String recipeCuisine, String recipeType, String recipeIngredients, String[] recipeSteps, TimerModel[] timerData) {
        this.recipeLocale = recipeLocale;
        this.recipeName = recipeName;
        this.recipeCuisine = recipeCuisine;
        this.recipeType = recipeType;
        this.recipeIngredients = recipeIngredients;
        this.recipeSteps = recipeSteps;
        this.timerData=timerData;
        this.audio=null;
        this.video=null;
    }
}
