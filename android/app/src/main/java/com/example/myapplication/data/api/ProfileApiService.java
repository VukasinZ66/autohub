package com.example.myapplication.data.api;

import com.example.myapplication.data.model.CarBrand;
import com.example.myapplication.data.model.CarImageItem;
import com.example.myapplication.data.model.CarModel;
import com.example.myapplication.data.model.UserMyProfile;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

public interface ProfileApiService {
    @GET("api/my-profile/car-brands")
    Call<List<CarBrand>> getCarBrands();
    @GET("api/my-profile/car-models")
    Call<List<CarModel>> getCarModels();
    @POST("api/my-profile/post-car")
    Call<Boolean> postCar(@Query("idUser") int idUser, @Query("idModel") int idModel);
    @Multipart
    @POST("api/my-profile/car-images")
    Call<Void> postCarPictures(@Part List<MultipartBody.Part> CarImage, @Part("UserId") RequestBody UserId);

    @GET("api/my-profile/get-images")
    Call<List<CarImageItem>> getAllCarImagesFromUser(@Query("userId") int userId);
    @GET("api/my-profile/user")
    Call<UserMyProfile> getUserById(@Query("userId") int userId);
}
