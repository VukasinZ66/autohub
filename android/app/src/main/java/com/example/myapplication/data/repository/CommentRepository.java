package com.example.myapplication.data.repository;

import android.util.Log;

import com.example.myapplication.data.api.CommentApiService;
import com.example.myapplication.data.api.RetrofitClient;
import com.example.myapplication.data.model.CreateMessage;
import com.example.myapplication.data.model.Message;
import com.example.myapplication.data.model.MessagesType;
import com.example.myapplication.data.model.Response;
import com.google.android.gms.common.api.Api;

import java.util.List;

import retrofit2.Call;

public class CommentRepository {
    private CommentApiService apiService;

    public CommentRepository(){
        this.apiService =  RetrofitClient.getInstance().create(CommentApiService.class);
    }

    public Call<List<Message>> getComments(){
        return  apiService.getMessages();
    }

    public Call<List<MessagesType>> getMessageType(){
        return apiService.getMessagesType();
    }

    public Call<List<Message>> filterCommentsByType(int typeId){
        return apiService.filterMessagesByType(typeId);
    }
    public Call<List<Response>> getAllResponses(int messageId){
        return apiService.getAllResponses(messageId);
    }

    public Call<Void> postResponse(Response response){
        return  apiService.saveResponse(response);

    }

    public Call<Void> postMessage(CreateMessage createMessage){
        return apiService.saveMessage(createMessage);
    }

}
