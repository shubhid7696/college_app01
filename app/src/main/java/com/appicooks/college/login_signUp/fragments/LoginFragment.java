package com.appicooks.college.login_signUp.fragments;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.appicooks.college.R;
import com.appicooks.college.login_signUp.LoginSignUpActivity;
import com.google.android.material.button.MaterialButton;

import androidx.fragment.app.Fragment;


/**
 * A simple {@link Fragment} subclass.
 */
public class LoginFragment extends Fragment {

    private LoginSignUpActivity loginSignUpActivity;

    private MaterialButton newUserRegister_BTN;

    public LoginFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        initiateViews(view);

        return view;
    }

    private void initiateViews(View view) {

        //loginSignUpActivity = (LoginSignUpActivity)getActivity();       //  GETTING INSTANCE OF ACTIVITY.
        loginSignUpActivity = LoginSignUpActivity.getInstance();       //  GETTING INSTANCE OF ACTIVITY.

        newUserRegister_BTN = view.findViewById(R.id.logIn_register);

        newUserRegister_BTN.setOnClickListener(MyClickListener);
    }

    View.OnClickListener MyClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            switch (v.getId()){
                case R.id.logIn_register:
                    loginSignUpActivity.loadFragment(new SignUpFragment(),getString(R.string.signUpFrag));
                    break;
            }
        }
    };

}
