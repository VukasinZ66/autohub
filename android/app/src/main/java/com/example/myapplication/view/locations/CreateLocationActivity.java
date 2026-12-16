package com.example.myapplication.view.locations;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.data.model.MapModelEnum;
import com.example.myapplication.data.model.MeetUpLocation;
import com.example.myapplication.view.myProfile.MyProfileActivity;
import com.example.myapplication.view.speedometer.MainActivity;
import com.example.myapplication.view.comments.CommentSection;
import com.example.myapplication.view.speedometer.SpeedoMeterActivity;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CreateLocationActivity extends AppCompatActivity implements DatePickerFragment.DatePickerSelectedListener, TimePickerFragment.TimePickerSelectedListener, GoogleMapFragment.OnSingleMarkerSelectedListener {

    Button datePickerButton;
    Button timePickerButton;

    TextView datePickerTextView;
    TextView timePickerTextView;
    EditText cityTextView;
    EditText descriptionTextView;
    Button saveLocation;
    BottomNavigationView booBottomNavigationView;

    private int year;
    private int month;
    private int day;

    private int hour;
    private int minute;
    private MeetUpLocation meetUpLocation;
    private CreateLocationViewModel createLocationViewModel;
    private LatLng latLng;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_location);
        initViews();
        setBottomNavigation();

        meetUpLocation = new MeetUpLocation();
        createLocationViewModel = new ViewModelProvider(this).get(CreateLocationViewModel.class);
        initGoogleMap();
        setUpListeners();
        observeViewModels();


    }


    private void initViews(){
        datePickerButton = findViewById(R.id.DateButtonId);
        timePickerButton = findViewById(R.id.TimeButtonId);
        datePickerTextView = findViewById(R.id.DatePickerTextViewID);
        timePickerTextView = findViewById(R.id.TimePickerTextView);
        saveLocation = findViewById(R.id.SubmitButtonId);
        cityTextView = findViewById(R.id.CityEditTextId);
        descriptionTextView = findViewById(R.id.DescriptionEditTextId);
        booBottomNavigationView = findViewById(R.id.bottom_navigationCreateLocationId);
        booBottomNavigationView.setSelectedItemId(R.id.nav_maps);

    }
    @Override
    public void onDatePickerSelected(int year, int month, int day) {

        String date = year+"-"+(month+1)+"-"+day;
        datePickerTextView.setText(date);
        this.year = year;
        this.month = month;
        this.day = day;
    }

    @Override
    public void onTimePickedListener(int hourOfTheDay, int minute) {
        String time = hourOfTheDay+":"+minute;
        timePickerTextView.setText(time);
        this.hour = hourOfTheDay;
        this.minute = minute;
    }

    @Override
    public void createMarker(Marker marker) {
        latLng = new LatLng(marker.getPosition().latitude, marker.getPosition().longitude);

    }

    private void setBottomNavigation(){
        booBottomNavigationView.setOnItemSelectedListener(item->{
            if(item.getItemId() == R.id.nav_Speed){
                startActivity(new Intent(this, SpeedoMeterActivity.class));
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
            if(item.getItemId() == R.id.nav_Myprofile){
                startActivity(new Intent (this, MyProfileActivity.class));
            }


            return false;
        });
    }
    private void setUpListeners(){
        datePickerButton.setOnClickListener(view ->
        {
            DatePickerFragment datePickerFragment = new DatePickerFragment();
            datePickerFragment.setListener(this);

            datePickerFragment.show(getSupportFragmentManager(),"Date picker");
        });

        timePickerButton.setOnClickListener(view -> {

            TimePickerFragment fragment = new TimePickerFragment();
            fragment.setListener(this);

            fragment.show(getSupportFragmentManager(),"Time picker");
        });

    }
    private void observeViewModels(){
        saveLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(latLng == null){
                    Toast.makeText(CreateLocationActivity.this,"Please select location on map",Toast.LENGTH_SHORT).show();
                    return;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.set(year,month,day,hour,minute);
                Date date =calendar.getTime();

                SimpleDateFormat isoFormat  = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
                String isoDate = isoFormat.format(date);
                meetUpLocation.setDate(isoDate);

                meetUpLocation.setCity(cityTextView.getText().toString());
                meetUpLocation.setDescription(descriptionTextView.getText().toString());
                meetUpLocation.setLatitude(latLng.latitude);
                meetUpLocation.setLongitude(latLng.longitude);

                createLocationViewModel.saveMeetUpLocation(meetUpLocation);
            }

        });
        createLocationViewModel.getIsLocationPosted().observe(this, success -> {

            if(success){
                Toast.makeText(this,"Location saved",Toast.LENGTH_SHORT).show();
                finish();
            }else{
                Toast.makeText(this,"Error saving location",Toast.LENGTH_SHORT).show();
            }

        });


    }

    private void initGoogleMap(){
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)== PackageManager.PERMISSION_GRANTED){
            GoogleMapFragment mapFragment = new GoogleMapFragment();
            mapFragment.setSingleMarkerListener(CreateLocationActivity.this);
            mapFragment.setModelEnum(MapModelEnum.SINGLE_MARKER);
            getSupportFragmentManager().beginTransaction().replace(R.id.map_container,mapFragment).commit();
        }else{
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);

        }

    }
}