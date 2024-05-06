package com.luta.trees.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.luta.trees.R;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.models.ChallengesModel;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tylersuehr.socialtextview.SocialTextView;

import java.util.ArrayList;

public class AdapterChallenges extends RecyclerView.Adapter<AdapterChallenges.MyViewHolder> {

    private final Context context;
    private ArrayList<ChallengesModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private final RoundedImageView imageView;
        private final TextView titleTextView;
        private final SocialTextView descriptionTextView;
        private final AppCompatButton interestedButton;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView = view.findViewById(R.id.titleTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            interestedButton = view.findViewById(R.id.interestedButton);
        }
    }

    public AdapterChallenges(Context context, ArrayList<ChallengesModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_challenges_cell, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ChallengesModel challengesModel = models.get(position);

        Glide.with(context).load(challengesModel.challenge_cover_image).into(holder.imageView);

        holder.titleTextView.setText(challengesModel.challenge_name);
        holder.descriptionTextView.setText(challengesModel.challenge_description);
        holder.descriptionTextView.setLinkText(challengesModel.challenge_description);

        holder.descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
                context.startActivity(browserIntent);
        });

        if (challengesModel.status.equalsIgnoreCase("0")) {
            holder.interestedButton.setText(context.getResources().getString(R.string.str_see_more));
        } else {
            holder.interestedButton.setText(context.getResources().getString(R.string.str_see_more));
        }

        holder.interestedButton.setOnClickListener(v -> {
            Gson gson = new Gson();
            String challengesModelJson = gson.toJson(challengesModel);
            Intent intent = new Intent(context, ChallengesDetailsScreen.class);
            intent.putExtra("challengesModel", challengesModelJson);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    @SuppressLint("NotifyDataSetChanged")
    public void updateView(ArrayList<ChallengesModel> models) {
        this.models = models;
        notifyDataSetChanged();
    }
}