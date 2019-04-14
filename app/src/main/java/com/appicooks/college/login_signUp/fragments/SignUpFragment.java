package com.appicooks.college.login_signUp.fragments;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appicooks.college.MainActivity;
import com.appicooks.college.R;
import com.appicooks.college.login_signUp.LoginSignUpActivity;
import com.google.android.material.button.MaterialButton;

import androidx.fragment.app.Fragment;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignUpFragment extends Fragment {

    private LoginSignUpActivity loginSignUpActivity;
    private MaterialButton sign_up_BTN;

    public SignUpFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_sign_up, container, false);

        initiateView(view);

        return view;
    }

    private void initiateView(View view) {

        loginSignUpActivity = (LoginSignUpActivity)getActivity();      //  GETTING INSTANCE OF ACTIVITY.
        sign_up_BTN = view.findViewById(R.id.register_signUp);

        sign_up_BTN.setOnClickListener(MyClickListener);

    }

    View.OnClickListener MyClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            switch (v.getId()){
                case R.id.register_signUp:
                    startActivity(new Intent(getActivity(), MainActivity.class));
                    getActivity().finish();
                    break;
            }
        }
    };
}
