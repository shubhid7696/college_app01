package com.appicooks.college.utils

import android.content.Context
import android.content.SharedPreferences

object PrefsHelper {
    private lateinit var prefs: SharedPreferences
    private lateinit var prefsEditor: SharedPreferences.Editor

    private const val PREFS_NAME = "params"

    const val id = "id_user"
    const val token ="token"

    fun init(context: Context){
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefsEditor = prefs.edit()
    }

    fun read(key: String, value: String) : String{
        return prefs.getString(key,value)
    }

    fun write(key: String, value: String){
        with(prefsEditor){
            putString(key, value)
            commit()
        }
    }

    
}