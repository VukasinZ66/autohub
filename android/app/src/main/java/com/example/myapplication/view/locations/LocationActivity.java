package com.example.myapplication.view.locations;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.model.MeetUpLocation;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.example.myapplication.view.speedometer.MainActivity;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class LocationActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    Button createLocationButton;
    BottomNavigationView bottomNavigationView;
    private LocationAdapter adapter;
    private MeetUpLocationViewModel meetUpLocationViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        initRecyclerView();
        initViews();
        setBottomNavigationView();





        meetUpLocationViewModel = new ViewModelProvider(this).get(MeetUpLocationViewModel.class);
       observeViewModels();
       setUpListeners();

    }

    private void initRecyclerView(){
        recyclerView = (RecyclerView) findViewById(R.id.recyclerViewMapId);
        RecyclerView.LayoutManager layoutManager= new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        List<MeetUpLocation> meetUpLocationList = new ArrayList<>();
        adapter = new LocationAdapter(meetUpLocationList);
        recyclerView.setAdapter(adapter);
    }

    private void initViews(){
        createLocationButton = findViewById(R.id.CreateLocationButtonId);
        bottomNavigationView = findViewById(R.id.bottom_navigationLocationId);
        bottomNavigationView.setSelectedItemId(R.id.nav_maps);
        MapsInitializer.initialize(this);

    }

    private void observeViewModels(){
        meetUpLocationViewModel.getMeetUpLocations().observe(this, mtplct->{

            if(mtplct!=null&&!mtplct.isEmpty()){
                Toast.makeText(this,"Locations found",Toast.LENGTH_SHORT).show();
                adapter.setLocations(mtplct);
                adapter.notifyDataSetChanged();
            }else {
                Toast.makeText(this,"No locations found",Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void  setUpListeners(){
        createLocationButton.setOnClickListener(v->{
            startActivity(new Intent(LocationActivity.this, CreateLocationActivity.class));
        });

    }
    private void setBottomNavigationView(){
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
                startActivity(new Intent(this,LocationActivity.class));
                return true;
            }
            if(item.getItemId() == R.id.nav_Myprofile){
                startActivity(new Intent (this, MyProfileActivity.class));
            }


            return false;
        });

    }

}