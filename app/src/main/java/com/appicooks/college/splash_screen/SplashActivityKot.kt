package com.appicooks.college.splash_screen

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import com.appicooks.college.MainActivity
import com.appicooks.college.R
import com.appicooks.college.intro_slider.IntroSliderActivity
import com.appicooks.college.login_signUp.LoginSignUpActivity
import com.appicooks.college.utils.PrefsHelper
import com.appicooks.college.utils.constants.SPrefsConstants

class SplashActivityKot : AppCompatActivity() {

    lateinit var anim: Animation

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_kot)

        PrefsHelper.init(this)

        anim = AnimationUtils.loadAnimation(this,R.anim.splash_image_fade_slideup)

        if(PrefsHelper.read(SPrefsConstants.userFirstTime,"").equals("true")){
            intent = Intent(this, IntroSliderActivity::class.java)
        }else if(PrefsHelper.read(SPrefsConstants.userLoggedIn,"").equals("true")){
            intent = Intent(this,MainActivity::class.java)
        }else{
            intent = Intent(this,LoginSignUpActivity::class.java)
        }

        startActivity(intent)
        finishAffinity()
    }
}
