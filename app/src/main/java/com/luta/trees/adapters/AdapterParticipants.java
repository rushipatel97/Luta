package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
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

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterParticipants extends RecyclerView.Adapter<AdapterParticipants.MyViewHolder> {

    private final Context context;
    private ArrayList<UserModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private CircleImageView imageView;
        private TextView nameTextView;
        private TextView followersCountTextView;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            nameTextView = view.findViewById(R.id.nameTextView);
            followersCountTextView = view.findViewById(R.id.followersCountTextView);
        }
    }

    public AdapterParticipants(Context context, ArrayList<UserModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_participants_list, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        UserModel challengesModel = models.get(position);

        Glide.with(context).load(challengesModel.profile_image).placeholder(R.drawable.default_user).into(holder.imageView);

        holder.nameTextView.setText(challengesModel.full_name);
        holder.followersCountTextView.setText(challengesModel.UserFollowersInfo + context.getResources().getString(R.string.str_followers3));

        holder.itemView.setOnClickListener(view -> {
            Intent intent= new Intent(context, OtherUserProfileScreen.class);
            intent.putExtra("userId", challengesModel.id);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }


}