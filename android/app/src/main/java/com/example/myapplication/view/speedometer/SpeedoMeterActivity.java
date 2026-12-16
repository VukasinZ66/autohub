package com.example.myapplication.view.speedometer;

import android.Manifest;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.data.model.MapModelEnum;
import com.example.myapplication.data.repository.local.RouteSpeedRepository;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.locations.GoogleMapFragment;
import com.example.myapplication.view.locations.LocationActivity;
import com.example.myapplication.view.locations.MeetUpLocationViewModel;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SpeedoMeterActivity extends AppCompatActivity implements GoogleMapFragment.OnStartEndSelectedListener {
    SpeedoMeterCustomView speedoMeterCustomView;
    SessionManager sessionManager;
    SpeedoMeterViewModel speedoMeterViewModel;


    Button start, stop, saveRoute;
    TextView currentSpeedBox, maxSpeedBox, avgSpeedBox, timeBox, distanceBox;
    BottomNavigationView bottomNavigationView;


    private int userId;
    private Marker startMarkerForRemoval, stopMarkerForRemoval;
    private Location startMarker = null;
    private Location stopMarker = null;
    boolean isSprintActiv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_speedo_meter);
        initViews();
        setBottomNavigationView();
        speedoMeterViewModel.setIdUser(userId);

        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)!= PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);
        }

        if (hasLocationPremission()) {
            start.setOnClickListener(view->speedoMeterViewModel.startGps());
            stop.setOnClickListener(view->{speedoMeterViewModel.stopGps();});
            initMap();
        } else {
            requestLocationPremission();
        }
        setUpObservers();
        saveRoute.setOnClickListener(view->{speedoMeterViewModel.saveSpeedRoute();});

    }

    private void initViews() {
        bottomNavigationView = findViewById(R.id.bottom_navigationSpeedId);
        bottomNavigationView.setSelectedItemId(R.id.nav_Speed);
        speedoMeterViewModel = new ViewModelProvider(this).get(SpeedoMeterViewModel.class);


        start = findViewById(R.id.startId2);
        stop = findViewById(R.id.stopId2);
        saveRoute = findViewById(R.id.saveRouteId2);

        currentSpeedBox = findViewById(R.id.currentSpeedBoxId2);
        maxSpeedBox = findViewById(R.id.maxSpeedBoxId2);
        avgSpeedBox = findViewById(R.id.averageSpeedBox2);
        timeBox = findViewById(R.id.timeBox2);
        distanceBox = findViewById(R.id.distanceBox2);

        speedoMeterCustomView = findViewById(R.id.speedometer2);
        sessionManager = new SessionManager(this);
        userId = sessionManager.getUserId();

    }

    private void initMap() {
        GoogleMapFragment mapFragment = new GoogleMapFragment();
        mapFragment.setListener(SpeedoMeterActivity.this);
        mapFragment.setModelEnum(MapModelEnum.START_END_MARKER);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.map_container, mapFragment)
                .commit();
    }

    @Override
    public void onStartEndSelected(Marker start, Marker stop) {
        startMarkerForRemoval = start;
        LatLng startLatLng = start.getPosition();
        startMarker = new Location("start");
        startMarker.setLatitude(startLatLng.latitude);
        startMarker.setLongitude(startLatLng.longitude);

        stopMarkerForRemoval = stop;
        LatLng stopLatLng = stop.getPosition();
        stopMarker = new Location("stop");
        stopMarker.setLatitude(stopLatLng.latitude);
        stopMarker.setLongitude(stopLatLng.longitude);


        validateMarker();

        if(startMarker!=null && stopMarker!=null) {
            speedoMeterViewModel.setStartMarker(startMarker);
            speedoMeterViewModel.setStopMarker(stopMarker);
        }
    }

    private void validateMarker() {
        if (startMarker == null || stopMarker == null) {
            return;
        }
        if (startMarker.distanceTo(stopMarker) < 200) {
            if (startMarkerForRemoval != null) {
                startMarkerForRemoval.remove();
            }
            if (stopMarkerForRemoval != null) {
                stopMarkerForRemoval.remove();
            }
            markersRemoved();
            Toast.makeText(this, "Distance between markers should be at least 200m", Toast.LENGTH_SHORT).show();

        }
    }


    private void setBottomNavigationView() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_Speed) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.nav_Comments) {
                startActivity(new Intent(this, CommentSection.class));
                return true;
            }
            if (item.getItemId() == R.id.nav_maps) {
                startActivity(new Intent(this, LocationActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.nav_Myprofile) {
                startActivity(new Intent(this, MyProfileActivity.class));
                return true;
            }

            return false;
        });

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(this, "Dozvola data. Klikni Start da meriš brzinu.", Toast.LENGTH_SHORT).show();
            } else {
                speedoMeterCustomView.setSpeed(0);
                Toast.makeText(this, "Bez GPS dozvole ne mogu da merim brzinu.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean hasLocationPremission() {
        return ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestLocationPremission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
    }

    @Override
    public void markersRemoved() {
        if (startMarkerForRemoval != null && stopMarkerForRemoval != null) {
            startMarkerForRemoval.remove();
            stopMarkerForRemoval.remove();
        }

        startMarker = null;
        stopMarker = null;

    }

    public void setUpObservers(){

        speedoMeterViewModel.getCurrentSpeed().observe(this,currSpeed->{
                currentSpeedBox.setText(Math.round(currSpeed) + "km/h");
                speedoMeterCustomView.setSpeed(currSpeed);

        });
        speedoMeterViewModel.getMaxSpeed().observe(this,maxSpeed->{
                maxSpeedBox.setText(Math.round(maxSpeed) + "km/h");
        });
        speedoMeterViewModel.getAvgSpeed().observe(this,avgSpeed->{
                avgSpeedBox.setText(Math.round(avgSpeed) + "km/h");
        });
        speedoMeterViewModel.getUkupnoVremeSec().observe(this,sec->{
            int totalSec = Math.round(sec);
            int minutes = totalSec / 60;
            int seconds = totalSec % 60;
            timeBox.setText(String.format("%02d:%02d", minutes, seconds));
        });
        speedoMeterViewModel.getDistanceBetweenMarkers().observe(this,distance->{
                distanceBox.setText(Math.round(distance*1000f) + "m");
        });
        speedoMeterViewModel.isRemoveMarkers().observe(this,isRemove->{
            if(isRemove){
               markersRemoved();
               speedoMeterViewModel.setRemoveMarkers(false);
            }
        });
        speedoMeterViewModel.getAnnouncment().observe(this,s->{
            Toast.makeText(this,s,Toast.LENGTH_SHORT).show();
        });
    }
}