package com.example.myapplication.data.api;

import com.example.myapplication.data.model.LoginRequest;
import com.example.myapplication.data.model.User;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface AuthApiService {
    @POST("api/login-register/login")
    Call<User> loginValidation(@Body LoginRequest loginRequest);
    @Multipart
    @POST("api/login-register/register")
    Call<Void> register(@Part("UserName") RequestBody userFirstName,
                        @Part ("UserlastName") RequestBody userLastName,
                        @Part("UserNickName")RequestBody userNickName,
                        @Part("UserPassHash") RequestBody password,
                        @Part MultipartBody.Part image
    );

}
