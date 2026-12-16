package com.example.myapplication.data.model;

public class User {
    private String userNickName;
    private Integer idUser;

    public String getUserName() {
        return userNickName;
    }

    public void setUserName(String userName) {
        this.userNickName = userName;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userNickName + '\'' +
                ", idUser=" + idUser +
                '}';
    }
}
