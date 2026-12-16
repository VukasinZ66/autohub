package com.example.myapplication.data.model;

import android.net.Uri;

public class RegisterRequest {


    private String userName;
    private String userlastName;
    private String userNickName;

    private String userPassHash;
    private byte[] imagePath;


    public byte[] getImagePath() {
        return imagePath;
    }

    public void setImagePath(byte[] imagePath) {
        this.imagePath = imagePath;
    }

    public String getUserPassHash() {return userPassHash;}

    public void setUserPassHash(String userPassHash) {
        this.userPassHash = userPassHash;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserlastName() {
        return userlastName;
    }

    public void setUserlastName(String userlastName) {
        this.userlastName = userlastName;
    }

    public String getUserNickName() {
        return userNickName;
    }

    public void setUserNickName(String userNickName) {
        this.userNickName = userNickName;
    }
}
