package com.example.androidlab21culinaryarts;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidlab21culinaryarts.components.RecipeComponent;
import com.example.androidlab21culinaryarts.components.TimerComponent;
import com.example.androidlab21culinaryarts.models.RecipeModel;
import com.example.androidlab21culinaryarts.models.TimerModel;
import com.example.androidlab21culinaryarts.utils.DataProvider;
import com.example.androidlab21culinaryarts.utils.LangUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class MainActivity extends AppCompatActivity {

    LinearLayout itemContainer;
    private static boolean isStartup=true;
    private static String selectedLocale=null;
    private static String selectedCuisine=null;
    private static String selectedType=null;
    public LangUtils langUtils;
    public DataProvider dataProvider;
    public MediaPlayer mPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        itemContainer=findViewById(R.id.item_container);

        playOpeningSound();

        langUtils=new LangUtils(this);
        dataProvider=new DataProvider();

        setupButtons();
        createComponents();
    }

    public void playTransitionSound(){
        mPlayer = MediaPlayer.create(this, R.raw.transition_sound);
        mPlayer.setOnCompletionListener(mp -> mPlayer.stop());
        mPlayer.start();
    }

    public void playOpeningSound(){
        if (isStartup) {
            mPlayer = MediaPlayer.create(this, R.raw.startup_sound);
            mPlayer.setOnCompletionListener(MediaPlayer::stop);
            mPlayer.start();
            isStartup=false;
        }
    }

    public void setupButtons(){
        Button langChange=findViewById(R.id.lang_change_btn);
        Button cuisineFilter=findViewById(R.id.cuisines_filter_btn);
        Button typeFilter=findViewById(R.id.types_filter_btn);

        Runnable resetActivity = () -> {
            createComponents();
            MainActivity.this.recreate();
        };

        langChange.setOnClickListener(v -> {
            playTransitionSound();
            String[] locales=getResources().getStringArray(R.array.languages_key);
            locales=Arrays.copyOf(locales,locales.length+1);
            String systemOption=getString(R.string.system_value);
            locales[locales.length-1]=systemOption;
            AlertDialog.Builder builder= new AlertDialog.Builder(this);
            builder.setTitle(R.string.language_choose_message);
            String[] finalLocales = locales;
            int checkedItem=selectedLocale==null? (locales.length-1) : Arrays.asList(locales).indexOf(selectedLocale);
            builder.setSingleChoiceItems(locales,checkedItem,(dialog, which) -> {
                String selectedOption=finalLocales[which];
                selectedLocale=Objects.equals(selectedOption, systemOption) ? null : selectedOption;
                if (selectedLocale!=null){langUtils.setSavedLanguageCode(selectedLocale);}
                else {langUtils.setSavedLanguageCode(langUtils.getSystemDefaultLanguageCode());}
                resetActivity.run();
                dialog.dismiss();
            });
            AlertDialog dialog=builder.create();
            dialog.show();
        });

        cuisineFilter.setOnClickListener(v -> {
            playTransitionSound();
            AlertDialog.Builder builder= new AlertDialog.Builder(this);
            String[] cuisines=getResources().getStringArray(R.array.cooking_cuisines);
            String anyOption=getString(R.string.any_option);
            cuisines=Stream.concat(Arrays.stream(cuisines),Arrays.stream(new String[]{anyOption})).toArray(String[]::new);
            String[] finalCuisines = cuisines;
            int checkedItem=selectedCuisine==null? (cuisines.length-1) : Arrays.asList(cuisines).indexOf(selectedCuisine);
            builder.setSingleChoiceItems(cuisines,checkedItem,((dialog, which) -> {
                String selectedOption= finalCuisines[which];
                selectedCuisine= Objects.equals(selectedOption, anyOption)?null:selectedOption;
                resetActivity.run();
            }));
            AlertDialog dialog=builder.create();
            dialog.show();
        });

        typeFilter.setOnClickListener(v ->{
            playTransitionSound();
            AlertDialog.Builder builder= new AlertDialog.Builder(this);
            String anyOption=getString(R.string.any_option);
            String[] types=getResources().getStringArray(R.array.cooking_types);
            types=Stream.concat(Arrays.stream(types),Arrays.stream(new String[]{anyOption})).toArray(String[]::new);
            int checkedItem=selectedType==null? (types.length-1) : Arrays.asList(types).indexOf(selectedType);
            String[] finalTypes = types;
            builder.setSingleChoiceItems(types,checkedItem,((dialog, which) -> {
                String selectedOption= finalTypes[which];
                selectedType= selectedOption.equals(anyOption)?null:selectedOption;
                resetActivity.run();
            }));
            AlertDialog dialog=builder.create();
            dialog.show();
        });
    }

    @SuppressLint("DefaultLocale")
    public void createComponents(){
        itemContainer.removeAllViews();
        List<RecipeModel> recipes=dataProvider.getRecipes(selectedLocale!=null?selectedLocale:langUtils.getSystemDefaultLanguageCode(),
                selectedCuisine,
                selectedType);
        for (RecipeModel recipe: recipes){
            RecipeComponent recipeComponent=new RecipeComponent(this);
            recipeComponent.recipeName.setText(recipe.recipeName);
            recipeComponent.recipeType.setText(recipe.recipeType);
            recipeComponent.recipeCuisine.setText(recipe.recipeCuisine);
            recipeComponent.recipeIngredients.setText(recipe.recipeIngredients);

            for (int i=0;i<recipe.recipeSteps.length;i++){
                TextView tv= new TextView(recipeComponent.getContext());
                tv.setText(String.format("%d. %s",i+1,recipe.recipeSteps[i]));
                tv.setTextSize(20);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                recipeComponent.addRecipeStep(tv);

                System.out.println(recipe.timerData);


                if (recipe.timerData!=null) {
                    for (TimerModel model : recipe.timerData) {
                        if (model.cookingStep == (i + 1)) {
                            TimerComponent timerComponent = new TimerComponent(this);
                            new TimerViewModel(model, timerComponent, this, () -> {
                                mPlayer = MediaPlayer.create(this, model.finishSound);
                                mPlayer.setOnCompletionListener(mp -> mPlayer.stop());
                                mPlayer.start();
                            });
                            recipeComponent.addRecipeStep(timerComponent);
                        }
                    }
                }
            }

            if (recipe.audio!=null && recipe.video!=null){
                recipeComponent.audioChip.setVisibility(View.VISIBLE);
                recipeComponent.audioChip.setOnCheckedChangeListener((buttonView, isChecked) -> {
                    if (isChecked) {
                        mPlayer = MediaPlayer.create(this, recipe.audio);
                        mPlayer.setOnCompletionListener(mp -> mPlayer.stop());
                        mPlayer.start();
                    }
                    else{
                        mPlayer.stop();
                    }
                });

                recipeComponent.videoBtn.setVisibility(View.VISIBLE);
                recipeComponent.videoBtn.setOnClickListener(v -> {
                    playTransitionSound();
                    Intent intent = new Intent(this, VideoActivity.class);
                    intent.putExtra(VideoActivity.VIDEO_RES, recipe.video);
                    startActivity(intent);
                });
            }

            itemContainer.addView(recipeComponent);
        }
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        LangUtils langUtils = new LangUtils(newBase);
        super.attachBaseContext(langUtils.createContextBySavedLanguageCode());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mPlayer!=null){
            mPlayer.stop();
            mPlayer.release();
            mPlayer=null;
        }
    }
}