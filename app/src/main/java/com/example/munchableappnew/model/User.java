package com.example.munchableappnew.model;

import com.google.firebase.database.ValueEventListener;

public class User {

    //private String userID;
    private String userID;
    private String email;
    private String Password;

    public User() {
    }

    public User(String userID, String email, String password) {
        this.userID = userID;
        this.email = email;
        Password = password;
    }



    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }
}
