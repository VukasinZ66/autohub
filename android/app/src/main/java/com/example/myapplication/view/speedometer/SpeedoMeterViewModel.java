package com.example.myapplication.view.speedometer;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.local.entity.RouteSpeed;
import com.example.myapplication.data.repository.local.RouteSpeedRepository;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.maps.model.Marker;

public class SpeedoMeterViewModel extends AndroidViewModel {
    FusedLocationProviderClient fusedLocationProviderClient;
    LocationRequest locationRequest;
    LocationCallback locationCallback;
    RouteSpeedRepository routeSpeedRepository;


    Location lastLocation;
    private long lastTime;
    Location startMarker,stopMarker;
    boolean sprintStarted,gpsStarted,sprintFinishe;
    private  MutableLiveData<Float>  maxSpeed = new MutableLiveData<>(0f);
    private  MutableLiveData<Float> avgSpeed = new MutableLiveData<>();
    private  MutableLiveData<Float> ukupnoVremeSec = new MutableLiveData<>();
    private  MutableLiveData<Float> distanceBetweenMarkers = new MutableLiveData<>();
    private MutableLiveData<Float> currentSpeed = new MutableLiveData<>();
    public MutableLiveData<Boolean> removeMarkers =  new MutableLiveData<>();
    public MutableLiveData<Boolean> isSprintActive = new MutableLiveData<>(false);
    public MutableLiveData<String> announcment = new MutableLiveData<>();
    private long startTime,endTime;
    private float lastSpeed = 0;
    private  int idUser;

    public MutableLiveData<Float> getMaxSpeed() {return maxSpeed;}
    public MutableLiveData<Float> getAvgSpeed() {return avgSpeed;}
    public MutableLiveData<Float> getUkupnoVremeSec() {return ukupnoVremeSec;}
    public MutableLiveData<Float> getDistanceBetweenMarkers() {return distanceBetweenMarkers;}
    public MutableLiveData<Float> getCurrentSpeed() {return currentSpeed;}

    public MutableLiveData<String> getAnnouncment() {return announcment;}

    public void setStartMarker(Location startMarker) {this.startMarker = startMarker;}
    public void setStopMarker(Location stopMarker) {this.stopMarker = stopMarker;}
    public void setIdUser(int idUser){this.idUser = idUser;}
    public void setRemoveMarkers(Boolean removeMarkers) {
        this.removeMarkers.postValue(removeMarkers);
    }

    public LiveData<Boolean> isRemoveMarkers() {return removeMarkers;}

    public SpeedoMeterViewModel(@NonNull Application application){
        super(application);
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(application);
        routeSpeedRepository = new RouteSpeedRepository(application);


    }


    public void startLocationUpdates(){


    }
    private void updateSpeed(float speedKMH){
        if(speedKMH<5 || speedKMH>1000) {
            speedKMH = 0;
        }
        lastSpeed =speedKMH;
        currentSpeed.postValue(lastSpeed);
        int lastSpeedS = Math.round(lastSpeed);
        if(maxSpeed.getValue()!=null &&  maxSpeed.getValue()<lastSpeedS){
            maxSpeed.postValue(lastSpeed);
        }

    }

// OVDE SI STA0 ISSPRINTACTIVE ITDDDDDDDDDDDDDDDDDDDDDD
    private void finishSprint(){
        if(startTime!=0&&endTime!=0){
            float distanceBetweenMarkersCurr = startMarker.distanceTo(stopMarker)/1000f;
            float ukupnoVremeSecCurr =(endTime-startTime)/1000f;
            distanceBetweenMarkers.postValue(distanceBetweenMarkersCurr);
            ukupnoVremeSec.postValue(ukupnoVremeSecCurr);
            Log.d("VREMEE",(endTime-startTime)/1000f+"");
            float ukupnoVremeH = ukupnoVremeSecCurr/3600f;
            avgSpeed.postValue(distanceBetweenMarkersCurr/ukupnoVremeH);
            sprintFinishe = false;
            sprintStarted = false;
            removeMarkers.postValue(true);
        }
    }

    private void resetSprintValues(){
        maxSpeed.postValue(0f);
        avgSpeed.postValue(0f);
        startTime = 0;
        endTime = 0;
        ukupnoVremeSec.postValue(0f);
        distanceBetweenMarkers.postValue(0f);

    }


    public  void startGps(){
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
                            resetSprintValues();
                            isSprintActive.postValue(true);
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

        gpsStarted = true;
        try {
            fusedLocationProviderClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());
        }catch (SecurityException ex){
            return;
        }



    }

    public void  stopGps(){
        fusedLocationProviderClient.removeLocationUpdates(locationCallback);
        gpsStarted = false;
        currentSpeed.postValue(0f);
    }

    public void saveSpeedRoute(){

        if (distanceBetweenMarkers.getValue()!=null&& maxSpeed.getValue()!=null
                && avgSpeed.getValue()!=null&& ukupnoVremeSec.getValue()!=null
                && distanceBetweenMarkers.getValue() > 0 && maxSpeed.getValue() > 0
                && avgSpeed.getValue() > 0 && ukupnoVremeSec.getValue() > 0
                && idUser != 0) {

            RouteSpeed routeSpeed = new RouteSpeed();
            routeSpeed.setAvgSpeed(avgSpeed.getValue());
            routeSpeed.setMaxSpeed(maxSpeed.getValue());
            routeSpeed.setDistance(distanceBetweenMarkers.getValue());
            routeSpeed.setTime(ukupnoVremeSec.getValue());
            routeSpeed.setIdUser(idUser);

            routeSpeedRepository.insert(routeSpeed);
            announcment.postValue("Route saved");

            maxSpeed.postValue(0f);   //<----------
            avgSpeed.postValue(0f);   //<----------------
            ukupnoVremeSec.postValue(0f);//<----------------
            distanceBetweenMarkers.postValue(0f);


        } else {
            announcment.postValue("Could not save route");
        }
    }





}
