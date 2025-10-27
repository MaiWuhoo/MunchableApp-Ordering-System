package com.example.munchableappnew.activity;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.munchableappnew.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInActivity extends AppCompatActivity {
    EditText etMail, etPassword;
    Button btnSignIn;
    private FirebaseAuth fbauth;
    private FirebaseUser fbuser;
    DatabaseReference databaseUser = FirebaseDatabase.getInstance("https://muncableappnewlatest-default-rtdb.firebaseio.com/").getReference("user");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        fbauth=FirebaseAuth.getInstance();


        etMail=findViewById(R.id.et_mail);
        etPassword=findViewById(R.id.et_password);

        btnSignIn=findViewById(R.id.btn_signin);


        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mailTxt = etMail.getText().toString().trim();
                String passwordTxt = etPassword.getText().toString().trim();

                if(mailTxt.isEmpty() || passwordTxt.isEmpty()){
                    Toast.makeText(SignInActivity.this, "Please enter your email or password", Toast.LENGTH_SHORT).show();
                }
                else{
                    fbauth.signInWithEmailAndPassword(mailTxt,passwordTxt).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if(task.isSuccessful()) {
                                fbuser = fbauth.getCurrentUser();
                                Toast.makeText(SignInActivity.this, "Login Successful.", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(SignInActivity.this, MainActivity.class);
                                startActivity(intent);
                            }else {
                                    // If sign in fails, display a message to the user.
                                    Toast.makeText(SignInActivity.this, "Authentication Failed. Please check your credentials.", Toast.LENGTH_SHORT).show();
                                }
                            }

                    });

                }
            }
        });
/*
         btnSignIn.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {

                 String mailTxt = etMail.getText().toString().trim();
                 String passwordTxt = etPassword.getText().toString().trim();

                 if(mailTxt.isEmpty() || passwordTxt.isEmpty()){
                     Toast.makeText(SignInActivity.this, "Please enter your email or password", Toast.LENGTH_SHORT).show();
                 }
                 else{
                     */
    }
}