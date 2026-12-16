package com.example.myapplication.view.locations;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.MeetUpLocation;
import com.example.myapplication.data.repository.LocationMapRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MeetUpLocationViewModel extends ViewModel {

    private LocationMapRepository locationMapRepository;
    private MutableLiveData<List<MeetUpLocation>> meetUpLocationsLive = new MutableLiveData<>();
    //private MutableLiveData<List<LatLng>> latlngs = new MutableLiveData<>();


    public MeetUpLocationViewModel(){
        locationMapRepository= new LocationMapRepository();
        loadLocations();
    }

//    public LiveData<List<LatLng>> getLatLngs(){
//        return  latlngs;
//    }

    public LiveData<List<MeetUpLocation>> getMeetUpLocations(){
        return  meetUpLocationsLive;
    }

    private void loadLocations(){
        Log.d("MAPTEST","ViewModel created");
        locationMapRepository.getAllMeetUpLocations().enqueue(new Callback<List<MeetUpLocation>>() {
            @Override
            public void onResponse(Call<List<MeetUpLocation>> call, Response<List<MeetUpLocation>> response) {
//                List<LatLng> ltlngList = new ArrayList<>();

                if(response.isSuccessful() && response.body() !=null){
                    meetUpLocationsLive.postValue(response.body());
//                    for (MeetUpLocation x:locations) {
//                        Log.d("LONGITUDE",""+x.getLongitude());
//                        LatLng newLatLng = new LatLng(x.getLatitude(),x.getLongitude());
//                        ltlngList.add(newLatLng);
//                    }
                }else{
                    Log.d("Puca","PUCAAAAAAAAAAAAAAA");

                }

            }

            @Override
            public void onFailure(Call<List<MeetUpLocation>> call, Throwable t) {
                meetUpLocationsLive.postValue(new ArrayList<>());
            }
        });
    }
}
