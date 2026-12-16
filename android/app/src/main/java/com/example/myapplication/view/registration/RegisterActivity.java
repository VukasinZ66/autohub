package com.example.myapplication.view.registration;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.data.model.RegisterRequest;
import com.example.myapplication.view.ImageUtills;

import java.io.IOException;

public class RegisterActivity extends AppCompatActivity {

    private EditText firstName;
    private EditText lastName;
    private EditText userName;
    private EditText password;
    private Button register,chooserPicture;
    private ImageView chosenPictureImgV;

    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private RegisterRequest registerRequest;
    private RegisterViewModel registerViewModel;
    private byte[] imageUriBytes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        initViews();

        registerRequest = new RegisterRequest();
        registerViewModel = new ViewModelProvider(this).get(RegisterViewModel.class);

        observeViewModel();


        register.setOnClickListener(v->{
            registerUser();
        });


           initImagePicker();

        chooserPicture.setOnClickListener(v->{
           startGallery();
        });



    }

    private void initViews(){
        firstName = findViewById(R.id.userFirstNameEditText);
        lastName = findViewById(R.id.LastNameEditText);
        userName = findViewById(R.id.UserNameEditText);
        password = findViewById(R.id.passwordEditText);
        register = findViewById(R.id.RegisterButtonId);
        chooserPicture = findViewById(R.id.btnSelectImage);
        chosenPictureImgV = findViewById(R.id.ChosenprofileImage);
    }
    private void observeViewModel(){
        registerViewModel.getIsRegisterd().observe(this, ifRegistered -> {
            if (ifRegistered) {
                finish();
            }
        });

        registerViewModel.getErrorLiveData().observe(this, error -> {
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void registerUser(){
        registerRequest.setUserName(firstName.getText().toString());
        registerRequest.setUserlastName(lastName.getText().toString());
        registerRequest.setUserNickName(userName.getText().toString());
        registerRequest.setUserPassHash(password.getText().toString());
        registerRequest.setImagePath(imageUriBytes);
        registerViewModel.register(RegisterActivity.this,registerRequest);
    }
    private void startGallery(){
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        imagePickerLauncher.launch(intent);
    }
    private void initImagePicker(){
        imagePickerLauncher =
                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                        result->{
                            if(result.getResultCode() == RESULT_OK&&result.getData()!=null){
                                try {
                                    imageUriBytes = ImageUtills.getByteFromUri(RegisterActivity.this,result.getData().getData());
                                    chosenPictureImgV.setImageURI(result.getData().getData());
                                }catch (IOException ioException){
                                    Toast.makeText(this,"Could not convert picture",Toast.LENGTH_SHORT).show();
                                }

                            }

                        });

    }

}