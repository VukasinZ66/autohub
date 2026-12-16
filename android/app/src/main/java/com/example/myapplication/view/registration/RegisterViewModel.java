package com.example.myapplication.view.registration;

import android.content.Context;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.RegisterRequest;
import com.example.myapplication.data.repository.LoginRegisterRepository;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterViewModel extends ViewModel {

    private LoginRegisterRepository loginRegisterRepository;
    private MutableLiveData<Boolean> isRegisterd = new MutableLiveData<>();
    private MutableLiveData<String> errorLiveData = new MutableLiveData<>();
    public RegisterViewModel(){
        loginRegisterRepository = new LoginRegisterRepository();
        isRegisterd.postValue(false);
    }

    public MutableLiveData<Boolean> getIsRegisterd() {
        return isRegisterd;
    }

    public MutableLiveData<String> getErrorLiveData() {
        return errorLiveData;
    }


    public void register(Context context, RegisterRequest registerRequest) {
        RequestBody userFirstNamePart = RequestBody.create(MediaType.parse("text/plain"), registerRequest.getUserName());
        RequestBody userLastName = RequestBody.create(MediaType.parse("text/plain"), registerRequest.getUserlastName());
        RequestBody userName = RequestBody.create(MediaType.parse("text/plain"), registerRequest.getUserNickName());
        RequestBody password = RequestBody.create(MediaType.parse("text/plain"), registerRequest.getUserPassHash());

        RequestBody imageBody = RequestBody.create(MediaType.parse("image/jpeg"),registerRequest.getImagePath() );
        MultipartBody.Part imagePart = MultipartBody.Part.createFormData("image", "profile.jpg", imageBody);

        loginRegisterRepository.register(userFirstNamePart,userLastName,userName,password,imagePart).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    isRegisterd.postValue(Boolean.TRUE);
                }else{
                    errorLiveData.postValue("Registartion failed");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                errorLiveData.postValue(t.getMessage());
            }
        });
    }




}
