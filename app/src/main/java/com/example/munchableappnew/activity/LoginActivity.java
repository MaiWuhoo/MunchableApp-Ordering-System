package com.example.munchableappnew.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.munchableappnew.R;

public class LoginActivity extends AppCompatActivity {

    Button btnSignIn , btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnSignIn=findViewById(R.id.btn_sigin);
        btnSignUp=findViewById(R.id.btn_sigup);

        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signIn = new Intent(LoginActivity.this, SignInActivity.class);
                startActivity(signIn);

            }
        });


        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signUp = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(signUp);

            }
        });
    }
}