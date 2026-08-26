package com.example.myapplication;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;

public class SplashActivity extends AppCompatActivity
{
    //classname objectname;

   LottieAnimationView lavSplashlottieLoading;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);
        //Initialization
        //objectname = findviewById(R.id.idname);

        lavSplashlottieLoading = findViewById(R.id.SplashlottieLoading);
        lavSplashlottieLoading.setRepeatCount(LottieDrawable.INFINITE);
        lavSplashlottieLoading.playAnimation();

//      classname objetname = new Constructorname();

        Handler h = new Handler();
        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                //if page or activity wants to jump from one activity to another then use intent
                Intent i = new Intent(SplashActivity.this,LoginActivity.class);
                startActivity(i);
                finish();
            }
        },3000);

    }
}