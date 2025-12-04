package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.showDialogWithTitle;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.text.Layout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.luta.trees.R;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.weisetechsocialtextview.WeisetechSocialTextView;
import com.makeramen.roundedimageview.RoundedImageView;


import java.util.ArrayList;

public class AdapterChallenges extends RecyclerView.Adapter<AdapterChallenges.MyViewHolder> {

    private final Context context;
    private ArrayList<ChallengesModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private final RoundedImageView imageView;
        private final TextView titleTextView;
        private final ImageView infoImageView;
        private final WeisetechSocialTextView descriptionTextView;
        private final AppCompatButton interestedButton;
        private final CardView cdView;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView = view.findViewById(R.id.titleTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            interestedButton = view.findViewById(R.id.interestedButton);
            infoImageView = view.findViewById(R.id.infoImageView);
            cdView = view.findViewById(R.id.cdView);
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
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                holder.descriptionTextView.setUrlColor(backgroundColor);
            }
        }
        try {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                    // make it super light
                    int r = (backgroundColor >> 16) & 0xFF;
                    int g = (backgroundColor >> 8) & 0xFF;
                    int b = backgroundColor & 0xFF;

// increase brightness by 80%
                    float factor = 0.8f; // you can go up to 0.9f for almost white

                    r = Math.min(255, (int) (r + (255 - r) * factor));
                    g = Math.min(255, (int) (g + (255 - g) * factor));
                    b = Math.min(255, (int) (b + (255 - b) * factor));

                    int lighterColor = Color.rgb(r, g, b);

                    holder.cdView.setBackgroundTintList(ColorStateList.valueOf(lighterColor));
                    holder.interestedButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                }
            }
        } catch (Exception e) {
        }
        Glide.with(context).load(challengesModel.challenge_cover_image).into(holder.imageView);
        holder.titleTextView.setText(challengesModel.challenge_name);

        holder.titleTextView.post(() -> {
            // Check if the TextView has been laid out
            int textViewWidth = holder.titleTextView.getWidth();
            int textWidth = (int) holder.titleTextView.getPaint().measureText(holder.titleTextView.getText().toString());

            // If the text width is greater than the available width, show the ImageView
            if (textWidth > textViewWidth) {
                holder.infoImageView.setVisibility(View.VISIBLE);
            } else {
                holder.infoImageView.setVisibility(View.GONE);
            }
        });

        holder.infoImageView.setOnClickListener(view -> {
            showDialogWithTitle(challengesModel.challenge_name, "Challenge Name", context);
        });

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
            intent.putExtra("isFromChallengeFeed", true);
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