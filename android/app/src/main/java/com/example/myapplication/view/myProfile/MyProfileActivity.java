package com.example.myapplication.view.myProfile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.data.callBack.DataCallBack;
import com.example.myapplication.data.local.entity.RouteSpeed;
import com.example.myapplication.data.model.CarBrand;
import com.example.myapplication.data.model.CarImageItem;
import com.example.myapplication.data.model.CarModel;
import com.example.myapplication.data.model.UserMyProfile;
import com.example.myapplication.data.repository.local.RouteSpeedRepository;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.ImageUtills;
import com.example.myapplication.view.speedometer.MainActivity;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.locations.LocationActivity;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MyProfileActivity extends AppCompatActivity {

    TextView userName,fullName;
    Spinner carBrandSpinner,carModelSpinner;
    ImageView imageView;
    Button saveCarButton,addImages;
    BottomNavigationView bottomNavigationView;

    private MyProfileViewModel myProfileViewModel;
    private int userId;
    private SessionManager sessionManager;
    private RouteSpeedRepository routeSpeedRepository;
    private ActivityResultLauncher<String> imagePickerLauncher;
    private List<byte[]> imagesBytes = new ArrayList<>();
    private RecyclerView recyclerViewPictures;
    private RecyclerView recyclerViewRoutes;
    private String baseUrl;
    private RouteSpeedAdapter routeSpeedAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);

        initRecyclerView();
        initViews();
        initImagePicker();


        myProfileViewModel = new ViewModelProvider(this).get(MyProfileViewModel.class);
        sessionManager = new SessionManager(this);
        loadData();

        myProfileViewModel.getUserById(userId);

        baseUrl = getString(R.string.base_url);
        observeViewModels();

        addImages.setOnClickListener(v->{
            imagePickerLauncher.launch("image/*");
        });

        bottomNavigationView.setOnItemSelectedListener(this::setBottomNavigation);


        carBrandSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                CarBrand carBrand =(CarBrand) carBrandSpinner.getSelectedItem();
                int carBrandId = carBrand.getIdBrand();
                myProfileViewModel.updateCarModels(carBrandId);


            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                carModelSpinner.setPrompt("Choose car brand");
            }
        });



        saveCarButton.setOnClickListener(v->{
            CarModel carModel = (CarModel) carModelSpinner.getSelectedItem();
            myProfileViewModel.postCar(userId,carModel.getIdMark());
        });




    }


    private void initRecyclerView(){
        recyclerViewPictures = (RecyclerView) findViewById(R.id.recyclerViewMyProfile);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        recyclerViewPictures.setLayoutManager(layoutManager);
        RecyclerView.LayoutManager layoutManager2 = new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        recyclerViewRoutes = (RecyclerView) findViewById(R.id.recyclerViewMyProfileRoutes);
        recyclerViewRoutes.setLayoutManager(layoutManager2);
        routeSpeedAdapter = new RouteSpeedAdapter(new ArrayList<>());
        recyclerViewRoutes.setAdapter(routeSpeedAdapter);
     }
    private void initViews(){
        imageView = findViewById(R.id.ProfilePictureId);
        fullName = findViewById(R.id.ProfileFullNameId);
        userName = findViewById(R.id.ProfileUserNameId);
        carBrandSpinner = findViewById(R.id.CarBrandSpinnerId);
        carModelSpinner = findViewById(R.id.CarModelSpinnerId);
        saveCarButton = findViewById(R.id.SaveCarButtonId);
        addImages = findViewById(R.id.addImagesButtonId);
        bottomNavigationView = findViewById(R.id.bottom_navigationMyProfileId);
        bottomNavigationView.setSelectedItemId(R.id.nav_Myprofile);
        routeSpeedRepository = new RouteSpeedRepository(this);
    }
    private void observeViewModels(){
        myProfileViewModel.getCarImageItems().observe(this,imageItemList -> {
            if(imageItemList!=null&&!imageItemList.isEmpty()){
                recyclerViewPictures.setAdapter(new MyProfileImageAdapter(imageItemList));
            }
        });


        myProfileViewModel.getUserMyProfile().observe(this,user->{
            if(user!=null){
                fullName.setText(user.getUserFirstName()+" "+user.getUserLastName());
                userName.setText(user.getUserNickName());

                String rawUrl = user.getImagePath();
                String fullUrl = baseUrl+rawUrl.replace(" ", "%20");

                Glide.with(this)
                        .load(fullUrl)   // ako fail
                        .circleCrop()
                        .into(imageView);
            } else {
                Glide.with(this)
                        .load(R.drawable.defaultavatarrjpg)
                        .into(imageView);
            }
        });
        myProfileViewModel.getError().observe(this,error->{
            if(error!=null){
                Toast.makeText(this,error,Toast.LENGTH_SHORT).show();
            }
        });
        myProfileViewModel.getCarBrands().observe(this,brands->{
            if(!brands.isEmpty()){
                ArrayAdapter<CarBrand> adapterSpinner= new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,brands);
                adapterSpinner.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
                carBrandSpinner.setAdapter(adapterSpinner);
            }

        });

        myProfileViewModel.getCarModels().observe(this,models->{
            if(!models.isEmpty()){
                ArrayAdapter<CarModel> adapterSpinner = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,models);
                adapterSpinner.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
                carModelSpinner.setAdapter(adapterSpinner);
            }

        });
        myProfileViewModel.getIsPosted().observe(this, isPosted->{
            if(isPosted){
                Toast.makeText(this,"Car"+carBrandSpinner.getSelectedItem().toString()+carModelSpinner.getSelectedItem().toString(),Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this,"Could not save",Toast.LENGTH_SHORT).show();
            }
        });
        myProfileViewModel.getList().observe(this,list->{
            routeSpeedAdapter.setRouteSpeeds(list);
            routeSpeedAdapter.notifyDataSetChanged();
        });




    }

    private void initImagePicker(){
        imagePickerLauncher =
                registerForActivityResult(new ActivityResultContracts.GetMultipleContents(),uris->{
                    if(uris != null&&!uris.isEmpty()){
                        try{
                            for(Uri u:uris){
                                byte[] curr = ImageUtills.getByteFromUri(MyProfileActivity.this,u);
                                imagesBytes.add(curr);
                            }
                            myProfileViewModel.postPictures(imagesBytes,userId);
                            imagesBytes.clear();
                        }catch(IOException ioe){
                            Toast.makeText(this,"Could not add pictures",Toast.LENGTH_SHORT).show();
                        }
                    }

                });

    }
    private boolean setBottomNavigation(MenuItem item){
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
            return true;
        }

        return false;
    }
    private void loadData(){
        userId = sessionManager.getUserId();
        myProfileViewModel.getAllPictures(userId);
        myProfileViewModel.getAllRoutesDB(userId);//za rute...

    }

//    private void getAllRoutesDB(){
//        routeSpeedRepository.getAllRouteSpeedsForUser(userId, new DataCallBack() {
//            @Override
//            public void onResult(List<RouteSpeed> list) {
//                routeSpeedAdapter.setRouteSpeeds(list);
//            }
//        });
//    }
}