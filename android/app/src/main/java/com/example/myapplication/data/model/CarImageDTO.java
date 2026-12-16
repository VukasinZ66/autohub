package com.example.myapplication.data.model;

import androidx.annotation.Nullable;

import java.util.List;

public class CarImageDTO {

    @Nullable
    private String carImagePath;
    @Nullable
    private List<byte[]> imagePath;
    private int userId;


    public String getCarImagePath() {
        return carImagePath;
    }

    public void setCarImagePath(String carImagePath) {
        this.carImagePath = carImagePath;
    }

    public List<byte[]> getImagePath() {
        return imagePath;
    }

    public void setImagePath(List<byte[]> imagePath) {
        this.imagePath = imagePath;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
