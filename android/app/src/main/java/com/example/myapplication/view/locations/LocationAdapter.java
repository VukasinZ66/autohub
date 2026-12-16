package com.example.myapplication.view.locations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.model.MeetUpLocation;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.List;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.LocationViewHolder> {

    private List<MeetUpLocation> locations;

    public LocationAdapter(List<MeetUpLocation> locations) {
        this.locations = locations;
    }

    public void setLocations(List<MeetUpLocation> locations) {
        this.locations = locations;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_googlemap, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        LatLng latlngLocation = new LatLng(locations.get(position).getLatitude(),locations.get(position).getLongitude());
        holder.cityTextView.setText(locations.get(position).getCity());
        holder.descTextView.setText(locations.get(position).getDescription());
        holder.dateTextView.setText(locations.get(position).getDate());


        holder.mapView.getMapAsync(googleMap -> {
            googleMap.clear();
            googleMap.getUiSettings().setMapToolbarEnabled(false);
            googleMap.addMarker(new MarkerOptions().position(latlngLocation));
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latlngLocation, 12f));
        });
    }

    @Override
    public int getItemCount() {
        return locations.size();
    }

    @Override
    public void onViewRecycled(@NonNull LocationViewHolder holder) {
        super.onViewRecycled(holder);
        holder.mapView.getMapAsync(googleMap -> googleMap.clear());
    }

    public static class LocationViewHolder extends RecyclerView.ViewHolder {
        MapView mapView;
        TextView cityTextView;
        TextView descTextView;
        TextView dateTextView;

        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);

            cityTextView = itemView.findViewById(R.id.CityTextView);
            descTextView = itemView.findViewById(R.id.DescriptionTextView);
            dateTextView = itemView.findViewById(R.id.DateTextView);
            mapView = itemView.findViewById(R.id.mapImageView);
            mapView.onCreate(null);
            mapView.onResume();
        }
    }
}

