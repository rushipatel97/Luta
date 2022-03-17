package com.luta.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.activities.AnswersScreen;
import com.luta.activities.VideoScreen;
import com.luta.models.MediaPostModel;
import com.luta.utils.Commons;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterLeaderboardUsers extends RecyclerView.Adapter<AdapterLeaderboardUsers.MyViewHolder> {

    private final Context context;
    private final ArrayList<MediaPostModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        MyViewHolder(View view) {
            super(view);
        }
    }

    public AdapterLeaderboardUsers(Context context, ArrayList<MediaPostModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_users, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 100;
    }
}

