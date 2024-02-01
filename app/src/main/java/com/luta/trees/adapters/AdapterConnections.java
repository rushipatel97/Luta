package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.models.UserModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterConnections extends RecyclerView.Adapter<AdapterConnections.MyViewHolder> {

    private Context context;
    private final ArrayList<UserModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final RoundedImageView userImageview;
        private final TextView userNameTextView;
        private final TextView followingTextView;

        MyViewHolder(View view) {
            super(view);
            userImageview = view.findViewById(R.id.userImageview);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            followingTextView = view.findViewById(R.id.followingTextView);
        }
    }

    public AdapterConnections(Context context, ArrayList<UserModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_connections_you_may_know, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        UserModel model = models.get(position);

        Glide.with(context).load(model.profile_image).placeholder(context.getResources().getDrawable(R.drawable.default_profile)).into(holder.userImageview);

        holder.userNameTextView.setText(model.full_name);

        holder.followingTextView.setOnClickListener(view -> {

            FollowUser followUser = (FollowUser) context;
            followUser.follow(model.id);

            models.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, models.size());
        });

        holder.itemView.setOnClickListener(view -> {
            if (model.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", model.id);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public interface FollowUser {
        void follow(int userid);
    }
}

