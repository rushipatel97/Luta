package com.luta.trees.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.ParticipantsScreen;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.JoinChallenge;
import com.luta.trees.models.ChallengesModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterChallenges extends RecyclerView.Adapter<AdapterChallenges.MyViewHolder> {

    private final Context context;
    private ArrayList<ChallengesModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private RoundedImageView imageView;
        private TextView titleTextView;
        private TextView startDateTextView;
        private TextView endDateTextView;
        private TextView descriptionTextView;
        private TextView noOfDaysTextView;
        private TextView incentivesTextView;
        private TextView daysCountTextView;
        private AppCompatButton joinButton;
        private AppCompatButton forfeitButton;
        private AppCompatButton participantsButton;
        private ImageView shareIv;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView = view.findViewById(R.id.titleTextView);
            startDateTextView = view.findViewById(R.id.startDateTextView);
            endDateTextView = view.findViewById(R.id.endDateTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            joinButton = view.findViewById(R.id.joinButton);
            forfeitButton = view.findViewById(R.id.forfeitButton);
            participantsButton = view.findViewById(R.id.participantsButton);
            noOfDaysTextView = view.findViewById(R.id.noOfDaysTextView);
            incentivesTextView = view.findViewById(R.id.incentivesTextView);
            daysCountTextView = view.findViewById(R.id.daysCountTextView);
            shareIv = view.findViewById(R.id.shareIv);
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
        holder.startDateTextView.setText(challengesModel.start_date);
        holder.endDateTextView.setText(challengesModel.end_Date);
        holder.descriptionTextView.setText(challengesModel.challenge_description);
        holder.noOfDaysTextView.setText(challengesModel.number_of_days);
        holder.incentivesTextView.setText(challengesModel.incentives);
        if (challengesModel.status.equalsIgnoreCase("0")) {
            holder.forfeitButton.setVisibility(View.GONE);
            holder.joinButton.setText(context.getResources().getString(R.string.str_start_challenges));
        } else if (challengesModel.status.equalsIgnoreCase("1")) {
            holder.forfeitButton.setVisibility(View.VISIBLE);
            holder.daysCountTextView.setVisibility(View.VISIBLE);
            holder.joinButton.setVisibility(View.GONE);
            String message = context.getResources().getString(R.string.str_challenge_day, String.valueOf(challengesModel.currentChallengeDay));
            holder.daysCountTextView.setText(message);
        } else {
            holder.forfeitButton.setVisibility(View.GONE);
            holder.joinButton.setVisibility(View.GONE);
            holder.daysCountTextView.setVisibility(View.GONE);
        }
        holder.joinButton.setOnClickListener(v -> {
            if (challengesModel.status.equalsIgnoreCase("0")) {
                JoinChallenge joinChallenge = (JoinChallenge) context;
                joinChallenge.joinChallenges(challengesModel.id, challengesModel.status);
            }

        });
        holder.forfeitButton.setOnClickListener(v -> {
            JoinChallenge joinChallenge = (JoinChallenge) context;
            joinChallenge.joinChallenges(challengesModel.id, challengesModel.status);
        });
        holder.participantsButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, ParticipantsScreen.class);
            intent.putExtra("challengeId", challengesModel.id);
            context.startActivity(intent);
        });
        holder.shareIv.setOnClickListener(v -> {
            ((BaseActivity) context).createLinkForChallengesShare();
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