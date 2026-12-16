package com.example.myapplication.view.locations;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.myapplication.R;
import com.example.myapplication.data.model.MapModelEnum;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class GoogleMapFragment extends Fragment implements OnMapReadyCallback {

    private Button removeMarkerButton;
    private GoogleMap googleMap;
    private Marker start,end;
    private OnStartEndSelectedListener onStartEndSelectedListener;
    private OnSingleMarkerSelectedListener onSingleMarkerSelectedListener;

    private MapModelEnum modelEnum;


    public interface  OnStartEndSelectedListener{
        void onStartEndSelected(Marker start,Marker end);
        void markersRemoved();

    }

    public interface OnSingleMarkerSelectedListener{
        void createMarker(Marker marker);

    }


    public MapModelEnum getModelEnum() {
        return modelEnum;
    }

    public void setModelEnum(MapModelEnum modelEnum) {
        this.modelEnum = modelEnum;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstance){
        View view = inflater.inflate(R.layout.fragment_google_map,container,false);
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment == null) {
            mapFragment = SupportMapFragment.newInstance();
            getChildFragmentManager().beginTransaction()
                    .replace(R.id.map, mapFragment)
                    .commit();
        }

        mapFragment.getMapAsync(this);

        return view;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.googleMap = googleMap;


        enableMyLocation();


        if(MapModelEnum.START_END_MARKER.equals(modelEnum)){
            setupStartEndMarker();
        }else{
            setUpSingleMarker();
        }


    }

    private void setupStartEndMarker(){
        googleMap.setOnMapClickListener(latLng -> {
            if(start == null){
                start = googleMap.addMarker(new MarkerOptions().position(latLng).title("Start"));
            } else if (end == null) {
                end = googleMap.addMarker(new MarkerOptions().position(latLng).title("End"));
                if(onStartEndSelectedListener != null){
                    onStartEndSelectedListener.onStartEndSelected(start,end);
                }
            }else{
                start.remove();
                start=null;
                end.remove();
                end= null;
                start = googleMap.addMarker(new MarkerOptions().position(latLng).title("Start"));
                if(onStartEndSelectedListener !=null) {
                    onStartEndSelectedListener.markersRemoved();
                }
                Toast.makeText(getContext(),"New marker created old ones are deleted",Toast.LENGTH_SHORT).show();
            }

        });
    }

    private void setUpSingleMarker(){
        googleMap.setOnMapClickListener(latLng -> {
            if(start == null) {
                start = googleMap.addMarker(new MarkerOptions().position(latLng).title("Location"));
            }else{
                start.remove();
                start = googleMap.addMarker(new MarkerOptions().position(latLng).title("Location"));
            }

            if(onSingleMarkerSelectedListener != null){
                onSingleMarkerSelectedListener.createMarker(start);
            }
        });
    }

    public void setListener(OnStartEndSelectedListener listener) {
        this.onStartEndSelectedListener = listener;
    }

    public void setSingleMarkerListener(OnSingleMarkerSelectedListener listener){
        this.onSingleMarkerSelectedListener = listener;
    }

    private void enableMyLocation(){
        if(ContextCompat.checkSelfPermission(requireContext(),Manifest.permission.ACCESS_FINE_LOCATION)==PackageManager.PERMISSION_GRANTED){
            googleMap.setMyLocationEnabled(true);
        }
    }



}
