package com.example.myapplication.view.comments;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.data.model.Response;

import java.util.List;

public class ResponsesAdapter extends RecyclerView.Adapter<ResponsesAdapter.ResponsesViewHolde> {

    private List<Response> responses;

    public ResponsesAdapter(List<Response> responses){
        this.responses =responses;
    }

    public void setMessageList(List<Response>responses){
        this.responses = responses;
    }



    @NonNull
    @Override
    public ResponsesViewHolde onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_response,parent,false);
        ResponsesViewHolde vh = new ResponsesViewHolde(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull ResponsesViewHolde holder, int position) {
        holder.userName.setText(responses.get(position).getUserName());
        holder.textMessage.setText(responses.get(position).getTextResponse());

        String rawUrl = responses.get(position).getUserPicture();

        if (rawUrl != null && !rawUrl.isEmpty()) {
            String baseUrl = holder.itemView.getContext().getString(R.string.base_url);
            String fullUrl = baseUrl+rawUrl.replace(" ", "%20");

            Glide.with(holder.itemView.getContext())
                    .load(fullUrl)
                    .circleCrop()
                    .into(holder.userProfilePic);
        } else {
            Glide.with(holder.itemView.getContext())
                    .load(R.drawable.defaultavatarrjpg)
                    .into(holder.userProfilePic);
        }



    }

    @Override
    public int getItemCount() {
        return responses != null ? responses.size() : 0;
    }

    public static class ResponsesViewHolde extends RecyclerView.ViewHolder{
    TextView userName,textMessage;
    ImageView userProfilePic;
    public ResponsesViewHolde(@NonNull View itemView) {
        super(itemView);
        userName = itemView.findViewById(R.id.userNameTextViewR);
        textMessage = itemView.findViewById(R.id.commentTextViewR);
        userProfilePic = itemView.findViewById(R.id.myImageViewR);

    }
}
}
