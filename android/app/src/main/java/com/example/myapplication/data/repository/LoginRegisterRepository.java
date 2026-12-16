package com.example.myapplication.data.repository;

import com.example.myapplication.data.api.AuthApiService;
import com.example.myapplication.data.api.RetrofitClient;
import com.example.myapplication.data.model.LoginRequest;
import com.example.myapplication.data.model.RegisterRequest;
import com.example.myapplication.data.model.User;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;

public class LoginRegisterRepository {
    private AuthApiService apiService;

    public LoginRegisterRepository(){
        this.apiService = RetrofitClient.getInstance().create(AuthApiService.class);
    }


    public Call<User> loginValidation(LoginRequest loginRequest){
        return   apiService.loginValidation(loginRequest);
    }

    public Call<Void> register(RequestBody userFirstName, RequestBody userLatsName, RequestBody userName, RequestBody password, MultipartBody.Part image){
        return apiService.register(userFirstName,userLatsName,userName,password,image);
    }

}
