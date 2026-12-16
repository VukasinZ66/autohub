package com.example.myapplication.view.myProfile;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.callBack.DataCallBack;
import com.example.myapplication.data.local.entity.RouteSpeed;
import com.example.myapplication.data.model.CarBrand;
import com.example.myapplication.data.model.CarImageItem;
import com.example.myapplication.data.model.CarModel;
import com.example.myapplication.data.model.UserMyProfile;
import com.example.myapplication.data.repository.ProfilePageRepository;
import com.example.myapplication.data.repository.local.RouteSpeedRepository;

import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyProfileViewModel extends AndroidViewModel {

    MutableLiveData<UserMyProfile> userMyProfile = new MutableLiveData<>();
    MutableLiveData<String> error = new MutableLiveData<>();
    MutableLiveData<List<CarBrand>> carBrands = new MutableLiveData<>();
    MutableLiveData<List<CarModel>> allCarModels = new MutableLiveData<>();
    MutableLiveData<List<CarModel>> carModels = new MutableLiveData<>();
    MutableLiveData<Boolean> isPosted = new MutableLiveData<>();
    MutableLiveData<List<CarImageItem>> carImageItems = new MutableLiveData<>();
    MutableLiveData<List<RouteSpeed>> list = new MutableLiveData<>(new ArrayList<>());

    private ProfilePageRepository profilePageRepository;
    private RouteSpeedRepository routeSpeedRepository;


    public MyProfileViewModel(@NonNull Application application){
        super(application);
        profilePageRepository = new ProfilePageRepository();
        routeSpeedRepository = new RouteSpeedRepository(application);
        loadCarBrands();
        loadCarModels();
    }


    public MutableLiveData<List<CarImageItem>> getCarImageItems() {
        return carImageItems;
    }

    public LiveData<Boolean> getIsPosted() {
        return isPosted;
    }

    public LiveData<String> getError() {
        return error;
    }
    public LiveData<UserMyProfile> getUserMyProfile() {return userMyProfile;}
    public LiveData<List<CarBrand>> getCarBrands(){return  carBrands;}

    public MutableLiveData<List<CarModel>> getCarModels() {return carModels;}

    public MutableLiveData<List<RouteSpeed>> getList() {return list;}


    public void getUserById(int id){
        profilePageRepository.getUserById(id).enqueue(new Callback<UserMyProfile>() {
            @Override
            public void onResponse(Call<UserMyProfile> call, Response<UserMyProfile> response) {
                if(response.isSuccessful()&& response.body()!=null){
                    userMyProfile.postValue(response.body());

                }else{
                    error.postValue("User with id"+id+" was not found");
                }
            }

            @Override
            public void onFailure(Call<UserMyProfile> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }

    private void loadCarBrands(){
        profilePageRepository.getCarBrands().enqueue(new Callback<List<CarBrand>>() {
            @Override
            public void onResponse(Call<List<CarBrand>> call, Response<List<CarBrand>> response) {
                if(response.isSuccessful()&&!response.body().isEmpty()){
                    carBrands.postValue(response.body());
                }else {
                    error.postValue("Could not load car brands");
                }


            }

            @Override
            public void onFailure(Call<List<CarBrand>> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }
    private void loadCarModels(){
        profilePageRepository.getCarModels().enqueue(new Callback<List<CarModel>>() {
            @Override
            public void onResponse(Call<List<CarModel>> call, Response<List<CarModel>> response) {
             if(response.isSuccessful()&&!response.body().isEmpty()) {
                 carModels.postValue(response.body());
                 allCarModels.postValue(response.body());
             }else {
                 error.postValue("Could not load car models");
             }
            }

            @Override
            public void onFailure(Call<List<CarModel>> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }

    public void updateCarModels(int idBrand){
        Log.d("ID VOZILA: ",""+idBrand);
        List<CarModel> listModelsUpdate = allCarModels.getValue();
        List<CarModel> newCarModelList  = new ArrayList<>();
        if(listModelsUpdate!=null && !listModelsUpdate.isEmpty()) {
            for (CarModel carModel : listModelsUpdate) {
                if (carModel.getIdBrand() == idBrand) {
                    newCarModelList.add(carModel);
                }
            }
        }
        carModels.setValue(newCarModelList);



    }

    public void postCar(int idUser,int idModel){
        profilePageRepository.postCar(idUser,idModel).enqueue(new Callback<Boolean>() {
            @Override
            public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                if(response.isSuccessful()&& response.body()!=null && response.body()){
                    isPosted.setValue(Boolean.TRUE);
                }else {
                    error.postValue("Car was not saved");
                }
            }

            @Override
            public void onFailure(Call<Boolean> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }

    public void postPictures(List<byte[]> bytes,int userId){
        Log.d("VIEWW MODEL: ","USliUViewModel");
        RequestBody userIdPart = RequestBody.create(MediaType.parse("text/plain"),String.valueOf(userId));
        List<MultipartBody.Part> images = new ArrayList<>();
        for(byte[] b:bytes){
            Log.d("UcitAVAMOSLIKE ","SLikaaa");
            RequestBody imageBody = RequestBody.create(MediaType.parse("image/jpeg"),b);
            MultipartBody.Part imagePart = MultipartBody.Part.createFormData("CarImage","cars.jpg",imageBody);
            images.add(imagePart);
        }

        profilePageRepository.postCarPictures(images,userIdPart).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Log.d("BRAVOOOOOOOOO", "USPEOOOOOOOOOOOOOOOSI");

                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.d("KAO DZOGERRRRRRRRRRRRRRRRRRRRRR", "CAOOOOOOOOOOS");

            }
        });


    }

    public void getAllPictures(int userId){
        profilePageRepository.getCarImages(userId).enqueue(new Callback<List<CarImageItem>>() {
            @Override
            public void onResponse(Call<List<CarImageItem>> call, Response<List<CarImageItem>> response) {
                if(response.isSuccessful()&&response.body()!=null){
                    carImageItems.postValue(response.body());
                }else{
                    error.postValue("Could not load pictures");
                }
            }

            @Override
            public void onFailure(Call<List<CarImageItem>> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }

    public void getAllRoutesDB(int userId){
        routeSpeedRepository.getAllRouteSpeedsForUser(userId, new DataCallBack() {
            @Override
            public void onResult(List<RouteSpeed> list2) {
                list.postValue(list2);
            }
        });
    }

}
