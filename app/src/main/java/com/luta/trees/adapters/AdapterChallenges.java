package com.luta.trees.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.ParticipantsScreen;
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
        private AppCompatButton joinButton;
        private AppCompatButton participantsButton;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView = view.findViewById(R.id.titleTextView);
            startDateTextView = view.findViewById(R.id.startDateTextView);
            endDateTextView = view.findViewById(R.id.endDateTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            joinButton = view.findViewById(R.id.joinButton);
            participantsButton = view.findViewById(R.id.participantsButton);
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
        if (challengesModel.status.equalsIgnoreCase("0")) {
            holder.joinButton.setVisibility(View.VISIBLE);
            holder.joinButton.setText(context.getResources().getString(R.string.str_join));
        } else if (challengesModel.status.equalsIgnoreCase("1")) {
            holder.joinButton.setVisibility(View.VISIBLE);
            holder.joinButton.setText(context.getResources().getString(R.string.str_forfeit));
        } else {
            holder.joinButton.setVisibility(View.GONE);
        }
        holder.joinButton.setOnClickListener(v -> {
            JoinChallenge joinChallenge = (JoinChallenge) context;
            joinChallenge.joinChallenges(challengesModel.id, challengesModel.status);
        });
        holder.participantsButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, ParticipantsScreen.class);
            intent.putExtra("challengeId", challengesModel.id);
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