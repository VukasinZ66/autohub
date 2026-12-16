package com.example.myapplication.view.speedometer;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.myapplication.R;
import com.example.myapplication.data.local.entity.RouteSpeed;
import com.example.myapplication.data.model.MapModelEnum;
import com.example.myapplication.data.repository.local.RouteSpeedRepository;
import com.example.myapplication.data.session.SessionManager;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.locations.GoogleMapFragment;
import com.example.myapplication.view.locations.LocationActivity;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity implements GoogleMapFragment.OnStartEndSelectedListener {

    FusedLocationProviderClient fusedLocationProviderClient;
    LocationRequest locationRequest;
    SpeedoMeterCustomView speedoMeterCustomView;
    LocationCallback locationCallback;
    BottomNavigationView booBottomNavigationView;
    RouteSpeedRepository routeSpeedRepository;
    SessionManager sessionManager;
    Button start ,stop ,saveRoute;
    TextView currentSpeedBox,  maxSpeedBox, averageSpeedBox,timeBox;

    private Location lastLocation = null;
    private long lastTime = 0;
    private float lastSpeed = 0;
    private float maxSpeed = 0;
    private float avgSpeed = 0;
    float distanceBetweenMarkers = 0;
    private float ukupnoVremeSec = 0 ;

    private Location startMarker = null;
    private Location stopMarker = null;

    private Marker startMarkerForRemoval;
    private  Marker stopMarkerForRemoval;

    private boolean sprintStarted = false;
    private boolean sprintFinishe = false;
    private int userId;
    private boolean gpsStarted = false;


    private long startTime;
    private long endTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
         locationRequest = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY,500)
                .setMinUpdateIntervalMillis(500)
                .setMaxUpdateDelayMillis(500)
                .build();


         locationCallback = new LocationCallback() {
             @Override
             public void onLocationResult(@NonNull LocationResult locationResult) {
                 if(locationResult.getLocations().isEmpty()){return;}
                 for (Location location : locationResult.getLocations()){
                    if(lastLocation!=null) {
                        float distance = location.distanceTo(lastLocation);
                        long currentTime = System.currentTimeMillis();
                        long timeDif = currentTime - lastTime;
                        if (timeDif > 0) {
                            float speedMs = distance / (timeDif / 1000f);
                            float speedKMH = speedMs * 3.6f;
                            updateSpeed(speedKMH);

                        }


                        if (!sprintStarted && startMarker != null && stopMarker != null && startMarker.distanceTo(location) < 40) {
                            maxSpeed = 0;   //<----------
                            avgSpeed = 0;   //<----------------
                            ukupnoVremeSec = 0;//<----------------
                            distanceBetweenMarkers = 0;

                            startTime = System.currentTimeMillis();
                            sprintStarted = true;
                        }
                        if (sprintStarted && !sprintFinishe && stopMarker != null && stopMarker.distanceTo(location) < 40) {
                            endTime = System.currentTimeMillis();
                            sprintFinishe = true;
                            finishSprint();
                        }
                    }

                        lastLocation = location;
                        lastTime = System.currentTimeMillis();

                 }
             }
         };
         if(ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)!= PackageManager.PERMISSION_GRANTED){
             ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);
         }

         stop.setOnClickListener(view -> stopGps());
        start.setOnClickListener(view -> startGps());
        saveRoute.setOnClickListener(view -> {saveSpeedRoute();
        });

        if(hasLocationPremission()) {
            initMap();
        }else {
            requestLocationPremission();
        }

        setBottomNavigationView();




    }
    private void setBottomNavigationView() {
        booBottomNavigationView.setOnItemSelectedListener(item->{
            if(item.getItemId() == R.id.nav_Speed){
                startActivity(new Intent(this,MainActivity.class));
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
            if(item.getItemId()== R.id.nav_Myprofile){
                startActivity(new Intent(this, MyProfileActivity.class));
                return true;
            }

            return false;
        });

    }

    private void initViews(){
        booBottomNavigationView = findViewById(R.id.bottom_navigationSpeedId);
        booBottomNavigationView.setSelectedItemId(R.id.nav_Speed);



        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
        speedoMeterCustomView = findViewById(R.id.speedometer);
        saveRoute = findViewById(R.id.saveRouteId);
        start = findViewById(R.id.startId);
        stop = findViewById(R.id.stopId);
        currentSpeedBox = findViewById(R.id.currentSpeedBoxId);
        maxSpeedBox = findViewById(R.id.maxSpeedBoxId);
        timeBox = findViewById(R.id.timeBox);
        averageSpeedBox = findViewById(R.id.averageSpeedBox);
        routeSpeedRepository = new RouteSpeedRepository(this);
        sessionManager = new SessionManager(this);
        userId = sessionManager.getUserId();

    }

    private void saveSpeedRoute(){
        if (distanceBetweenMarkers > 0 && maxSpeed > 0 && avgSpeed > 0 && ukupnoVremeSec > 0) {

            RouteSpeed routeSpeed = new RouteSpeed();
            routeSpeed.setAvgSpeed(avgSpeed);
            routeSpeed.setMaxSpeed(maxSpeed);
            routeSpeed.setDistance(distanceBetweenMarkers);
            routeSpeed.setTime(ukupnoVremeSec);
            routeSpeed.setIdUser(userId);

            routeSpeedRepository.insert(routeSpeed);

            Toast.makeText(this, "Route saved!", Toast.LENGTH_SHORT).show();
            maxSpeed = 0;   //<----------
            avgSpeed = 0;   //<----------------
            ukupnoVremeSec = 0;//<----------------
            distanceBetweenMarkers = 0;


        } else {
            Toast.makeText(this, "No valid route to save!", Toast.LENGTH_SHORT).show();
        }
    }

    private void startGps(){

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            gpsStarted = true;
            fusedLocationProviderClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        }

    }

    private void stopGps(){
        fusedLocationProviderClient.removeLocationUpdates(locationCallback);
        speedoMeterCustomView.setSpeed(0);
        gpsStarted = false;
        markersRemoved();
    }

    private void updateSpeed(float speedKMH){
        if(speedKMH<5){
            speedKMH = 0;
        }

        lastSpeed =speedKMH;
        speedoMeterCustomView.setSpeed(lastSpeed);
        int lastSpeedS = Math.round(lastSpeed);
        currentSpeedBox.setText(String.valueOf(lastSpeedS));
        if(maxSpeed<lastSpeedS){
            maxSpeed = lastSpeedS;
            maxSpeedBox.setText(String.valueOf(lastSpeedS));
        }

    }

    private void finishSprint(){
        if(startTime!=0&&endTime!=0){
            distanceBetweenMarkers = startMarker.distanceTo(stopMarker)/1000f;
            ukupnoVremeSec = (endTime-startTime)/1000;
            float ukupnoVremeH = ukupnoVremeSec/3600f;
            avgSpeed = distanceBetweenMarkers/ukupnoVremeH;

            averageSpeedBox.setText(Math.round(avgSpeed)+"km/h");
            timeBox.setText(String.format("%.2f s", ukupnoVremeSec));
        }
        markersRemoved();
    }

    private void validateMarker(){
        if(startMarker==null || stopMarker==null){return;}
        if(startMarker.distanceTo(stopMarker)<200){
            if(startMarkerForRemoval!=null){startMarkerForRemoval.remove();}
            if(stopMarkerForRemoval!=null){stopMarkerForRemoval.remove();}
            markersRemoved();
            Toast.makeText(this,"Distance between markers should be at least 200m",Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(this, "Dozvola data. Klikni Start da meriš brzinu.", Toast.LENGTH_SHORT).show();
            } else {
                // Dozvola odbijena – reset speedometer
                speedoMeterCustomView.setSpeed(0);
                Toast.makeText(this, "Bez GPS dozvole ne mogu da merim brzinu.", Toast.LENGTH_SHORT).show();
            }
        }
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
    }

    @Override
    public void markersRemoved() {
        if(startMarkerForRemoval!=null && stopMarkerForRemoval!=null) {
            startMarkerForRemoval.remove();
            stopMarkerForRemoval.remove();
        }

        startMarker = null;
        stopMarker = null;
        startTime = 0;
        endTime = 0;
        sprintStarted = false;
        sprintFinishe = false;

    }

    private boolean hasLocationPremission(){
        return  ActivityCompat.checkSelfPermission(this,Manifest.permission.ACCESS_FINE_LOCATION)==PackageManager.PERMISSION_GRANTED;
    }
    private void requestLocationPremission(){
        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);
    }
    private void initMap(){
        GoogleMapFragment mapFragment = new GoogleMapFragment();
        mapFragment.setListener(this);
        mapFragment.setModelEnum(MapModelEnum.START_END_MARKER);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.map_container, mapFragment)
                .commit();
    }


}