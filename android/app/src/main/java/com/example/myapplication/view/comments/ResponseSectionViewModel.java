package com.example.myapplication.view.comments;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.Response;
import com.example.myapplication.data.repository.CommentRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class ResponseSectionViewModel extends ViewModel {

    private CommentRepository commentRepository;
    private int idMessage;
    private MutableLiveData<Boolean> isPosted = new MutableLiveData<>();
    private MutableLiveData<List<Response>> responseLiveData = new MutableLiveData<>();
    private MutableLiveData<String> error  = new MutableLiveData<>();
    public ResponseSectionViewModel(){
        commentRepository = new CommentRepository();
    }


    public MutableLiveData<String> getError() {
        return error;
    }

    public void setIsPosted(Boolean bool) {
        this.isPosted.postValue(bool);
    }

    public MutableLiveData<Boolean> getIsPosted() {
        return isPosted;
    }

    public LiveData<List<Response>> getResponseLiveData() {
        return responseLiveData;
    }
    public void setIdMessage(int idMessage){
        this.idMessage = idMessage;
        loadResponses();
    }

    private void loadResponses(){

        commentRepository.getAllResponses(idMessage).enqueue(new Callback<List<Response>>() {
            @Override
            public void onResponse(Call<List<Response>> call, retrofit2.Response<List<Response>> response) {
                if(response.isSuccessful()&&!response.body().isEmpty()) {
                    responseLiveData.postValue(response.body());

                }
            }

            @Override
            public void onFailure(Call<List<Response>> call, Throwable t) {
                    responseLiveData.postValue(new ArrayList<>());
            }
        });
    }

    public void postResponse(Response response){
        commentRepository.postResponse(response).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, retrofit2.Response<Void> response) {
                if(response.isSuccessful()){
                    isPosted.postValue(Boolean.TRUE);
                    loadResponses();
                }else {
                    error.postValue("Something went wrong");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }



}
