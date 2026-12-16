package com.example.myapplication.view.comments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.model.CreateMessage;
import com.example.myapplication.data.model.Message;
import com.example.myapplication.data.model.MessagesType;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.locations.LocationActivity;
import com.example.myapplication.view.speedometer.MainActivity;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CommentSection extends AppCompatActivity {

    RecyclerView recyclerView;
    CommentSectionViewModel commentSectionViewModel;

    Spinner filterComments;
    Spinner commentType;
    Button filterCommentsButton;
    Button postCommentButton;
    EditText postMessage;
    BottomNavigationView booBottomNavigationView;
    private  String userName;
    private int userId;
    private SessionManager sessionManager;
    private CommentAadapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comment_section);
        initRecyclerView();
        initViews();

        if(savedInstanceState!=null){
            String comment  = savedInstanceState.getString("comment");
            postMessage.setText(comment);
            filterComments.setSelection(savedInstanceState.getInt("spinnerPositionFilter"));
            commentType.setSelection(savedInstanceState.getInt("spinnerPositionType"));
        }

        sessionManager = new SessionManager(this);
        userName = sessionManager.getUsername();
        userId = sessionManager.getUserId();

        commentSectionViewModel = new ViewModelProvider(this).get(CommentSectionViewModel.class);

        setupListeners();
        observeViewModels();

    }


    private void initRecyclerView(){
        recyclerView = (RecyclerView) findViewById(R.id.recyclerViewId);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        List<Message> messages = new ArrayList<>();
        adapter= new CommentAadapter(messages);
        recyclerView.setAdapter(adapter);
    }
    private void initViews(){

        booBottomNavigationView = findViewById(R.id.bottom_navigationId);
        booBottomNavigationView.setSelectedItemId(R.id.nav_Comments);


        filterComments = findViewById(R.id.spinner);
        commentType = findViewById(R.id.spinner2);
        filterCommentsButton = findViewById(R.id.filterButtonId);
        postCommentButton = findViewById(R.id.postCommentButtonId);
        postMessage = findViewById(R.id.ediMessagePost);

    }
    private boolean setBottomNavigation(MenuItem item){
        if(item.getItemId() == R.id.nav_Speed){
            startActivity(new Intent(this, SpeedoMeterActivity.class));
            return true;
        }
        if(item.getItemId() == R.id.nav_Comments){
            startActivity(new Intent(this,CommentSection.class));
            return true;
        }
        if(item.getItemId() == R.id.nav_maps){
            startActivity(new Intent(this, LocationActivity.class));
            return true;
        }
        if(item.getItemId() == R.id.nav_Myprofile){
            startActivity(new Intent(this, MyProfileActivity.class));
            return true;
        }

        return false;

    }
    private void createComment(){

        if(postMessage.getText()!=null&& userName!=null){
                CreateMessage createMessage = new CreateMessage();
                MessagesType selectedItem = (MessagesType) commentType.getSelectedItem();
                int idType = selectedItem.getIdMessageType();
                createMessage.setMessageText(postMessage.getText().toString());
                createMessage.setUserName(userName);
                createMessage.setUserId(userId);
                createMessage.setMessageTypeId(idType);
                commentSectionViewModel.saveMessage(createMessage);
            }
    }
    private void observeViewModels(){
        commentSectionViewModel.getMessageTypes().observe(this, messagesTypes -> {
            if(messagesTypes!=null){
                MessagesType newMessageType = new MessagesType();
                newMessageType.setIdMessageType(-1);
                newMessageType.setMessageTypeName("Everything");
                messagesTypes.add(newMessageType);

                ArrayAdapter<MessagesType> adapaterSpinner =
                        new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,messagesTypes);

                adapaterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                filterComments.setAdapter(adapaterSpinner);
                commentType.setAdapter(adapaterSpinner);
            }
        });


        commentSectionViewModel.getIsSaved().observe(this, checked->{
            if(checked) {
                Toast.makeText(this,"Message posted",Toast.LENGTH_SHORT).show();
                postMessage.setText("");
                commentSectionViewModel.filterCommentsByMessageType(-1);
            }
        });


        commentSectionViewModel.getError().observe(this, error->{
            if(error!=null){
                Toast.makeText(this,error,Toast.LENGTH_SHORT).show();
            }
        });

        commentSectionViewModel.getLiveDataComments().observe(this,messages1 -> {
            if(messages1 != null && !messages1.isEmpty()){
                adapter.setMessages(messages1);
                adapter.notifyDataSetChanged();
            }else{
                Toast.makeText(this,"No comments found",Toast.LENGTH_SHORT).show();
            }
        });


    }
    private void setupListeners(){

        filterCommentsButton.setOnClickListener(v->{
            MessagesType selectedItem = (MessagesType) filterComments.getSelectedItem();
            int idType = selectedItem.getIdMessageType();
            commentSectionViewModel.filterCommentsByMessageType(idType);
        });

        postCommentButton.setOnClickListener(v->{createComment();});

        booBottomNavigationView.setOnItemSelectedListener(item->{
            return setBottomNavigation(item);
        });

    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState){
        super.onSaveInstanceState(outState);

        outState.putString("comment",postMessage.getText().toString());
        outState.putInt("spinnerPositionFilter", filterComments.getSelectedItemPosition());
        outState.putInt("spinnerPositionType",commentType.getSelectedItemPosition());
    }
}