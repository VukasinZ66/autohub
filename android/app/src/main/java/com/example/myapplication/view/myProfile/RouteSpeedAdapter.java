package com.example.myapplication.view.myProfile;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.local.entity.RouteSpeed;
import com.example.myapplication.view.comments.CommentAadapter;

import java.util.List;

public class RouteSpeedAdapter extends RecyclerView.Adapter<RouteSpeedAdapter.ViewHolder> {
    List<RouteSpeed> routeSpeeds;

    public RouteSpeedAdapter(){}
    public RouteSpeedAdapter(List<RouteSpeed> routeSpeeds){
        this.routeSpeeds = routeSpeeds;
    }

    public void setRouteSpeeds(List<RouteSpeed> routeSpeeds) {
        this.routeSpeeds = routeSpeeds;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_routspeed,parent,false);
        ViewHolder vh = new RouteSpeedAdapter.ViewHolder(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RouteSpeed r = routeSpeeds.get(position);
        Log.d("ADAPTEEEEEEEEEER", r.getAvgSpeed()+"");
        holder.distance.setText("Distance: " + String.format("%.2f", r.getDistance())+"kmh");
        holder.avg.setText("Avg: " + String.format("%.2f", r.getAvgSpeed())+"km/h");
        holder.max.setText("Max: " + String.format("%.2f", r.getMaxSpeed())+"km/h");
        holder.routeTime.setText("Time: " + String.format("%.2f", r.getTime())+"s");
    }

    @Override
    public int getItemCount() {
        return routeSpeeds.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView distance,routeTime,avg,max;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            routeTime = itemView.findViewById(R.id.tvTime);
            distance = itemView.findViewById(R.id.tvDistance);
            avg = itemView.findViewById(R.id.tvAvgSpeed);
            max = itemView.findViewById(R.id.tvMaxSpeed);
        }
    }
    }
