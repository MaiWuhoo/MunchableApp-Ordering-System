package com.example.munchableappnew.activity;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.munchableappnew.R;
import com.example.munchableappnew.model.User;
import com.google.firebase.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class SignUpActivity extends AppCompatActivity {


    EditText etname, etEmail, etPass, etconPass, etPhoneNumber;
    Button btnSignUp;
    List<User> user;

    DatabaseReference databaseUser = FirebaseDatabase.getInstance("https://muncableappnewlatest-default-rtdb.firebaseio.com/").getReference("user");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        etPhoneNumber = findViewById(R.id.et_phoneNumber);
        etname = findViewById(R.id.et_nameup);
        etEmail = findViewById(R.id.et_emailup);
        etPass = findViewById(R.id.et_passup);
        etconPass = findViewById(R.id.et_confirmpassup);

        btnSignUp = findViewById(R.id.btn_signupp);


        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String phonenNumber = etPhoneNumber.getText().toString();
                String name = etname.getText().toString();
                String email = etEmail.getText().toString();
                String password = etPass.getText().toString();
                String conpas = etconPass.getText().toString();

                if (phonenNumber.isEmpty() || name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignUpActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

                } else if (!password.equals(conpas)) {
                    Toast.makeText(SignUpActivity.this, "Password are not matching", Toast.LENGTH_SHORT).show();

                } else {

                    databaseUser.child("user").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.hasChild(phonenNumber))
                                Toast.makeText(SignUpActivity.this, "Phone Number is already registered", Toast.LENGTH_SHORT).show();

                            else {
                                databaseUser.child("user").child(phonenNumber).child("Name").setValue(name);
                                databaseUser.child("user").child(phonenNumber).child("Email").setValue(email);
                                databaseUser.child("user").child(phonenNumber).child("Password").setValue(password);

                                Toast.makeText(SignUpActivity.this, "User Registered Successfully", Toast.LENGTH_SHORT).show();

                                Intent signIn = new Intent(SignUpActivity.this,MainActivity.class);
                                startActivity(signIn);

                            }
                        }


                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });


                }


            }
        });
    }
}
