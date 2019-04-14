package com.appicooks.college.login_signUp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;

import com.appicooks.college.R;
import com.appicooks.college.login_signUp.fragments.LoginFragment;
import com.appicooks.college.utils.SharedPrefs;

public class LoginSignUpActivity extends AppCompatActivity {

    private static LoginSignUpActivity instance;

    public static LoginSignUpActivity getInstance() {
        return instance;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_sign_up);

        instance = this;

        loadFragment(new LoginFragment(),getString(R.string.log_in_Frag));
    }

    public void loadFragment(Fragment loadFragment, String tag){
        FragmentManager fragManager = getSupportFragmentManager();
        FragmentTransaction fragTransaction = fragManager.beginTransaction();
        Fragment fragment = fragManager.findFragmentByTag(tag);

        if(fragment == null){
            fragTransaction.replace(R.id.login_signup_container,loadFragment,tag);
        }else{
            fragTransaction.replace(R.id.login_signup_container,fragment,tag);
        }
        fragTransaction.addToBackStack(tag);
        fragTransaction.commit();
    }

}
