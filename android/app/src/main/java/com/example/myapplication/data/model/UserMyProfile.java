package com.example.myapplication.data.model;

public class UserMyProfile {
    private int idUser;
    private String userFirstName;


    private String imagePath;


    private String userNickName;


    private String  userLastName;

//    private String modDescription;

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getUserNickName() {
        return userNickName;
    }

    public void setUserNickName(String userNickName) {
        this.userNickName = userNickName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

//    public String getModDescription() {
//        return modDescription;
//    }
//
//    public void setModDescription(String modDescription) {
//        this.modDescription = modDescription;
//    }
}
