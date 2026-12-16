package com.example.myapplication.view.locations;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.model.MeetUpLocation;
import com.example.myapplication.data.repository.LocationMapRepository;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateLocationViewModel extends ViewModel {
    private LocationMapRepository locationMapRepository;
    private MutableLiveData<Boolean> isLocationPosted = new MutableLiveData<>();
    private MutableLiveData<String> error = new MutableLiveData<>();

    public CreateLocationViewModel(){
        locationMapRepository = new LocationMapRepository();
    }

    public MutableLiveData<Boolean> getIsLocationPosted() {
        return isLocationPosted;
    }

    public MutableLiveData<String> getError() {
        return error;
    }

    public void saveMeetUpLocation(MeetUpLocation meetUpLocation) {
        locationMapRepository.saveMeetUpLocation(meetUpLocation).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    isLocationPosted.postValue(Boolean.TRUE);
                }else {
                    error.postValue("Something went wrong meet up location is not saved");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });

    }
}
