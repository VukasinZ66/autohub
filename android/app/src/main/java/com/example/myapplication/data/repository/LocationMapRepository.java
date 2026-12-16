package com.example.myapplication.data.repository;

import android.util.Log;

import com.example.myapplication.data.api.LocationApiService;
import com.example.myapplication.data.api.RetrofitClient;
import com.example.myapplication.data.model.MeetUpLocation;

import java.util.List;

import retrofit2.Call;

public class LocationMapRepository {
    private LocationApiService apiService;

    public LocationMapRepository(){
        apiService =  RetrofitClient.getInstance().create(LocationApiService.class);
    }

    public Call<List<MeetUpLocation>> getAllMeetUpLocations(){
        return apiService.getAllMeetUpLocations();
    }

    public Call<Void> saveMeetUpLocation(MeetUpLocation meetUpLocation){
        Log.d("NISAMDOBRO","DOBROSAAAAAAAAAAAAM");
        return apiService.saveMeetUpLocation(meetUpLocation);
    }
}
