package com.example.myapplication.view.comments;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.CreateMessage;
import com.example.myapplication.data.model.Message;
import com.example.myapplication.data.model.MessagesType;
import com.example.myapplication.data.repository.CommentRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CommentSectionViewModel extends ViewModel {
    private CommentRepository commentRepository;
    private MutableLiveData<List<Message>> commentsLiveData = new MutableLiveData<>();
    private MutableLiveData<List<MessagesType>> messageTypesLiveData = new MutableLiveData<>();
    private MutableLiveData<String> error = new MutableLiveData<>();

    private MutableLiveData<Boolean> isSaved = new MutableLiveData<>();

    public CommentSectionViewModel() {
        isSaved.postValue(Boolean.FALSE);
        commentRepository = new CommentRepository();
        Log.d("2","OTISLOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
        loadComments();
        loadMessageTypes();
    }


    public LiveData<List<Message>> getLiveDataComments() {
        return commentsLiveData;
    }
    public LiveData<List<MessagesType>> getMessageTypes(){
        return messageTypesLiveData;
    }

    public MutableLiveData<Boolean> getIsSaved() {
        return isSaved;
    }

    public MutableLiveData<String> getError() {
        return error;
    }

    private void loadComments() {
        commentRepository.getComments().enqueue(new Callback<List<Message>>() {
            @Override
            public void onResponse(Call<List<Message>> call, Response<List<Message>> response) {
                commentsLiveData.postValue(response.body());
                Log.d("USPESNO","USPESNOOOOOOOO");
            }

            @Override
            public void onFailure(Call<List<Message>> call, Throwable t) {
                Log.d("NIJEUSPESNO","NOUUUUUUUUUU");
                commentsLiveData.postValue(new ArrayList<>());
            }
        });
    }

    private void loadMessageTypes(){
        commentRepository.getMessageType().enqueue(new Callback<List<MessagesType>>() {
            @Override
            public void onResponse(Call<List<MessagesType>> call, Response<List<MessagesType>> response) {
                messageTypesLiveData.postValue(response.body());
            }

            @Override
            public void onFailure(Call<List<MessagesType>> call, Throwable t) {
                messageTypesLiveData.postValue(new ArrayList<>());
            }
        });
    }

    public void filterCommentsByMessageType(int idType){
        if(idType==-1){
            loadComments();
            return;
        }

        commentRepository.filterCommentsByType(idType).enqueue(new Callback<List<Message>>() {
            @Override
            public void onResponse(Call<List<Message>> call, Response<List<Message>> response) {
                commentsLiveData.postValue(response.body());
            }

            @Override
            public void onFailure(Call<List<Message>> call, Throwable t) {
                commentsLiveData.postValue(new ArrayList<>());
            }
        });
    }

    public void saveMessage(CreateMessage createMessage){
        if(createMessage==null){
            return;
        }
        Log.d("PORUKAAAAAAAAAa",createMessage.toString());

        commentRepository.postMessage(createMessage).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    isSaved.postValue(Boolean.TRUE);
                }else{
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