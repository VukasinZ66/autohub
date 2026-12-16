package com.example.myapplication.view.comments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.model.Response;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.locations.LocationActivity;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.example.myapplication.view.speedometer.MainActivity;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class ResponsesActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    EditText responseText;
    Button saveResponse;
    private int userId;
    private int messageId;
    private String userName;

    RecyclerView recyclerView;
    SessionManager sessionManager;
    private ResponsesAdapter adapter;
    ResponseSectionViewModel responseSectionViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_responses);
        initRecyclerView();
        initViews();
        setBottomNavigation();

        sessionManager = new SessionManager(this);
        loadData();

        responseSectionViewModel = new ViewModelProvider(this).get(ResponseSectionViewModel.class);
        responseSectionViewModel.setIdMessage(messageId);

        observeViewModels();
        setupListener();
    }



    private void initRecyclerView(){
        recyclerView = (RecyclerView) findViewById(R.id.recyclerViewResponsesId);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        List<Response> responses = new ArrayList<>();
        adapter = new ResponsesAdapter(responses);
        recyclerView.setAdapter(adapter);

    }
    private void initViews(){
        responseText = findViewById(R.id.ResponseTextToPostId);
        saveResponse = findViewById(R.id.saveResponseButtonId);
        bottomNavigationView = findViewById(R.id.bottom_navigationResponseId);
        bottomNavigationView.setSelectedItemId(R.id.nav_Comments);

    }


    private void setBottomNavigation(){
        bottomNavigationView.setOnItemSelectedListener(item->{
            if(item.getItemId() == R.id.nav_Speed){
                startActivity(new Intent(this, SpeedoMeterActivity.class));
                return true;
            }
            if(item.getItemId() == R.id.nav_Comments){
                startActivity(new Intent(this, CommentSection.class));
                return true;
            }
            if(item.getItemId() == R.id.nav_maps){
                startActivity(new Intent(this, LocationActivity.class));
                return true;
            }
            if(item.getItemId() == R.id.nav_Myprofile){
                startActivity(new Intent (this, MyProfileActivity.class));
            }

            return false;
        });
    }

    private void loadData(){
        userName = sessionManager.getUsername();
        userId = sessionManager.getUserId();
        messageId = getIntent().getIntExtra("MESS_ID",-1);

    }
    private void observeViewModels(){
        responseSectionViewModel.getResponseLiveData().observe(this,r->{
            if(!r.isEmpty()&&messageId!=-1){
                adapter.setMessageList(r);
                adapter.notifyDataSetChanged();
            }else{
                Toast.makeText(this,"No responses found",Toast.LENGTH_SHORT).show();
            }
        });

        responseSectionViewModel.getIsPosted().observe(this,p->{
            if(p){
                Toast.makeText(this,"Successfull",Toast.LENGTH_SHORT).show();
            }
        });
        responseSectionViewModel.getError().observe(this,error->{
            if(!error.isEmpty()){
                Toast.makeText(this,error,Toast.LENGTH_SHORT).show();
            }
        });

    }


    private void createResponse(){
        Response response = new Response();
        response.setTextResponse(responseText.getText().toString());
        response.setUserId(userId);
        response.setIdMessage(messageId);
        response.setUserName(userName);
        responseSectionViewModel.postResponse(response);
    }
    private void setupListener(){
        saveResponse.setOnClickListener(v->{
            createResponse();
        });
    }

}