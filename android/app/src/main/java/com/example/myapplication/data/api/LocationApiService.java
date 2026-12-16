package com.example.myapplication.data.api;

import com.example.myapplication.data.model.MeetUpLocation;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface LocationApiService {
    @GET("api/meetup-location/locations")
    Call<List<MeetUpLocation>> getAllMeetUpLocations();
    @POST("api/meetup-location/save-location")
    Call<Void> saveMeetUpLocation(@Body MeetUpLocation meetUpLocation);
}
