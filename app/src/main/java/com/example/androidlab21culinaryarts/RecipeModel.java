package com.example.androidlab21culinaryarts;

public class RecipeModel {
    public String recipeLocale;
    public String recipeName;
    public String recipeCuisine;
    public String recipeType;
    public String recipeIngredients;
    public String[] recipeSteps;

    public RecipeModel(String recipeLocale, String recipeName, String recipeCuisine, String recipeType, String recipeIngredients, String[] recipeSteps) {
        this.recipeLocale = recipeLocale;
        this.recipeName = recipeName;
        this.recipeCuisine = recipeCuisine;
        this.recipeType = recipeType;
        this.recipeIngredients = recipeIngredients;
        this.recipeSteps = recipeSteps;
    }
}
