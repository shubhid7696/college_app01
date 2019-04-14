package com.appicooks.college.login_signUp.modal;

import android.text.TextUtils;
import android.util.Patterns;

import androidx.annotation.NonNull;
import androidx.databinding.BaseObservable;

public class LoginUserModal extends BaseObservable {

    @NonNull
    private String login_email,login_password;

    public LoginUserModal(@NonNull String login_email, @NonNull String login_password) {
        this.login_email = login_email;
        this.login_password = login_password;
    }

    @NonNull
    public String getLogin_email() {
        return login_email;
    }

    public void setLogin_email(@NonNull String login_email) {
        this.login_email = login_email;
    }

    @NonNull
    public String getLogin_password(){
        return login_password;
    }

    public void setLogin_password(@NonNull String password){
        this.login_password = password;
    }

    public boolean isValidData(){
        return !TextUtils.isEmpty(getLogin_email()) &&
                Patterns.EMAIL_ADDRESS.matcher(getLogin_email()).matches() &&
                getLogin_password().length() > 6;
    }
}
