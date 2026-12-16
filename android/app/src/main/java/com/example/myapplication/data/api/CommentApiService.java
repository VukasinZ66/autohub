package com.example.myapplication.data.api;

import com.example.myapplication.data.model.CreateMessage;
import com.example.myapplication.data.model.Message;
import com.example.myapplication.data.model.MessagesType;
import com.example.myapplication.data.model.Response;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface CommentApiService {
    @GET("api/comment-section/comments")
    Call<List<Message>> getMessages();
    @GET("api/comment-section/commentsType")
    Call<List<MessagesType>> getMessagesType();
    @GET("api/comment-section/filter-messages")
    Call<List<Message>> filterMessagesByType(@Query("typeId") int typeId);
    @GET("api/comment-section/responses")
    Call<List<Response>> getAllResponses(@Query("messageId") int messageId);
    @POST("api/comment-section/post-response")
    Call<Void> saveResponse(@Body Response response);
    @POST("api/comment-section/post-comment")
    Call<Void> saveMessage(@Body CreateMessage createMessage);
}
