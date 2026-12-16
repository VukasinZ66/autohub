package com.example.myapplication.view.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.LoginRequest;
import com.example.myapplication.data.model.User;
import com.example.myapplication.data.repository.LoginRegisterRepository;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginViewModel extends ViewModel {
    private LoginRegisterRepository loginRegisterRepository;
    private MutableLiveData<User> userMutableLiveData = new MutableLiveData<>();

    private MutableLiveData<String> errorMutableLiveData = new MutableLiveData<>();
    public LoginViewModel(){
        loginRegisterRepository = new LoginRegisterRepository();
    }

    public LiveData<User> getUserLiveData(){
        return  userMutableLiveData;
    }

    public LiveData<String> getErrorLiveData(){
        return errorMutableLiveData;
    }


    public void login(LoginRequest loginRequest){
        loginRegisterRepository.loginValidation(loginRequest).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if(response.isSuccessful()&&response.body()!=null){
                    userMutableLiveData.postValue(response.body());
                }else{
                    errorMutableLiveData.setValue("Login was unsuccessfull");
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                errorMutableLiveData.setValue(t.getMessage());
            }
        });
    }


}
