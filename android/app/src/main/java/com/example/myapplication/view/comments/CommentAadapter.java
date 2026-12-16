package com.example.myapplication.view.comments;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.data.model.Message;

import java.util.List;

public class CommentAadapter extends RecyclerView.Adapter<CommentAadapter.ViewHolder> {


    List<Message> messages;
    public CommentAadapter(List<Message> messages){
        this.messages = messages;
    }


    public void setMessages(List<Message>messages){
        this.messages = messages;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message,parent,false);
        ViewHolder vh = new ViewHolder(v,messages);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.messageText.setText(messages.get(position).getMessageText());
        Log.d("UserName",messages.get(position).getUserNickName());
        holder.userName.setText(messages.get(position).getUserNickName());
        holder.responsesButton.setTag((Integer)messages.get(position).getIdMessage());
        String rawUrl = messages.get(position).getUserPicture();

        if (rawUrl != null && !rawUrl.isEmpty()) {
            String baseUrl = holder.itemView.getContext().getString(R.string.base_url);
            String fullUrl = baseUrl+rawUrl.replace(" ", "%20");

            Glide.with(holder.itemView.getContext())
                    .load(fullUrl)   // ako fail
                    .circleCrop()
                    .into(holder.userImageView);
        } else {
            Glide.with(holder.itemView.getContext())
                    .load(R.drawable.defaultavatarrjpg)
                    .into(holder.userImageView);
        }

    }

    @Override
    public int getItemCount() {
        return messages.size();
    }



    public static class ViewHolder extends RecyclerView.ViewHolder{
        public ImageView userImageView;
        public TextView userName,messageText;

        public Button responsesButton;
        public ViewHolder(@NonNull View v, List<Message> messages) {
            super(v);
            userImageView = v.findViewById(R.id.myImageView);
            userName = v.findViewById(R.id.userNameTextView);
            messageText = v.findViewById(R.id.commentTextView);
            responsesButton = v.findViewById(R.id.ResponsesId);
            responsesButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(v.getContext(), ResponsesActivity.class);
                    intent.putExtra("MESS_ID",(Integer) responsesButton.getTag());
                    Log.d("IDKORISNIKA JE ", ""+(Integer)responsesButton.getTag());
                    v.getContext().startActivity(intent);
                }
            });


        }
    }
}
