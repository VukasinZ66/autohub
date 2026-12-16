package com.example.myapplication.data.repository;

import com.example.myapplication.data.api.ProfileApiService;
import com.example.myapplication.data.api.RetrofitClient;
import com.example.myapplication.data.model.CarBrand;
import com.example.myapplication.data.model.CarImageDTO;
import com.example.myapplication.data.model.CarImageItem;
import com.example.myapplication.data.model.CarModel;
import com.example.myapplication.data.model.UserMyProfile;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;

public class ProfilePageRepository {
    ProfileApiService apiService;

    public ProfilePageRepository(){
        apiService = RetrofitClient.getInstance().create(ProfileApiService.class);
    }

    public Call<UserMyProfile> getUserById(int id){
        return  apiService.getUserById(id);
    }
    public Call<List<CarBrand>> getCarBrands(){
        return apiService.getCarBrands();
    }
    public Call<List<CarModel>> getCarModels(){
        return apiService.getCarModels();
    }
    public Call<Boolean> postCar(int idUser,int idModel){
        return apiService.postCar(idUser,idModel);
    }

    public Call<Void> postCarPictures(List<MultipartBody.Part> images, RequestBody userId){
        return apiService.postCarPictures(images,userId);
    }

    public Call<List<CarImageItem>> getCarImages(int userId){
        return apiService.getAllCarImagesFromUser(userId);
    }
}
