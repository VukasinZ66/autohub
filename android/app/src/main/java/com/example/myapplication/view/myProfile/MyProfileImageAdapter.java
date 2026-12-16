package com.example.myapplication.view.myProfile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.data.model.CarImageItem;

import java.util.List;

public class MyProfileImageAdapter extends RecyclerView.Adapter<MyProfileImageAdapter.MyProfileViewHolder> {

    private List<CarImageItem> imageItemList;

    public MyProfileImageAdapter(List<CarImageItem> imageItemList){
        this.imageItemList = imageItemList;
    }


    @NonNull
    @Override
    public MyProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_picture,parent,false);
        MyProfileViewHolder vh = new MyProfileViewHolder(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull MyProfileViewHolder holder, int position) {
        String rawUrl = imageItemList.get(position).getImagePath();
        if(rawUrl!=null && !rawUrl.isEmpty()){
            String baseUrl = holder.itemView.getContext().getString(R.string.base_url); //String.valueOf(R.string.base_url);
            String fullUrl = baseUrl+rawUrl.replace(" ","%20");
            Glide.with(holder.itemView.getContext())
                    .load(fullUrl)
                    .into(holder.imageView);
        }

    }

    @Override
    public int getItemCount() {
        return imageItemList.size();
    }

    public static class MyProfileViewHolder extends RecyclerView.ViewHolder{

        ImageView imageView;
        public MyProfileViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.carImageItemId);
        }
    }
}
