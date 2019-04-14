package com.appicooks.college.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefs {
    private static SharedPrefs mSharedPrefs = null;

    private static final String SETTINGS_NAME = "default_settings";
    private SharedPreferences mPref;
    private SharedPreferences.Editor editor;

    //SINGLETON MUST HAVE A PRIVATE CONSTRUCTOR.
    private SharedPrefs(Context context) {
        mPref = context.getSharedPreferences(SETTINGS_NAME, Context.MODE_PRIVATE);
        editor = mPref.edit();
    }

    public static SharedPrefs getInstance(Context context) {
        if (mSharedPrefs == null) {
            mSharedPrefs = new SharedPrefs(context.getApplicationContext());
        }
        return mSharedPrefs;
    }

    //----------FIRST TIME USER BOOLEAN VALUE.----------
    public boolean getFirstTimeUser() {
        return mPref.getBoolean("FIRST_TIME_USER",false);
    }

    public void setFirstTimeUser(boolean b) {
        editor.putBoolean("FIRST_TIME_USER",b).commit();
    }
}
