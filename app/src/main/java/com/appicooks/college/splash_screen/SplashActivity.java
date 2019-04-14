package com.appicooks.college.splash_screen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.appicooks.college.MainActivity;
import com.appicooks.college.R;
import com.appicooks.college.intro_slider.IntroSliderActivity;
import com.appicooks.college.utils.SharedPrefs;

public class SplashActivity extends AppCompatActivity {

    private Animation anim;
    private LinearLayout layout;
    private Intent intent;
    private SharedPrefs mSharedPrefs;
    private boolean firstTimeUser = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        //----------GETTING INSTANCE OF SHARED PREFRENCE.----------
        mSharedPrefs = SharedPrefs.getInstance(this);

        if(!mSharedPrefs.getFirstTimeUser()){
            intent = new Intent(this, IntroSliderActivity.class);
        }else {
            intent = new Intent(this,MainActivity.class);
        }

        anim = AnimationUtils.loadAnimation(this,R.anim.splash_image_fade_slideup);
        layout = findViewById(R.id.splash_container);
        layout.startAnimation(anim);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                startActivity(intent);
                //------------------animation with fade_in and Fade_out effect.------------------
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
            }
        },3000);

    }
}
