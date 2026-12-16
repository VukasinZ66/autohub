package com.example.myapplication.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.data.model.LoginRequest;
import com.example.myapplication.data.model.User;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.registration.RegisterActivity;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;

public class LoginActivity extends AppCompatActivity {


    EditText userNameEditText;
    EditText passwordEditText;
    Button loginButton;
    Button registerButton;
    SessionManager sessionManager;
    LoginViewModel loginViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login2);
        initViews();

        sessionManager = new SessionManager(this);
        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        observeViewModel();


        loginButton.setOnClickListener(v->{loginUser();});
        registerButton.setOnClickListener(v->{
            startActivity(new Intent(LoginActivity.this,RegisterActivity.class));
        });


    }

    private void initViews(){
        userNameEditText = findViewById(R.id.userNameTextView);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.LoginButton);
        registerButton = findViewById(R.id.RegisterButtonId);

    }


    private void observeViewModel(){
        loginViewModel.getUserLiveData().observe(this, user -> {
            if(user!=null){
                sessionManager.saveUser(user.getIdUser(),user.getUserName());
                Log.d("LOGINUSER",user.toString());
                startActivity(new Intent(this, SpeedoMeterActivity.class));
                finish();
            }

        });

        loginViewModel.getErrorLiveData().observe(this,error->{
            if(error!=null){
                Toast.makeText(this,error,Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void loginUser(){
        String userName = userNameEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setPassword(password);
        loginRequest.setUserName(userName);
        loginViewModel.login(loginRequest);
    }


}