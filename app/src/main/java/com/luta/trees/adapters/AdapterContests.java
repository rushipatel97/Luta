package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.icu.text.MessageFormat;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.anychart.scales.Linear;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.luta.trees.R;
import com.luta.trees.activities.CommunityLeaderboard;
import com.luta.trees.activities.ContestLeaderboard;
import com.luta.trees.activities.ContestQuestionScreen;
import com.luta.trees.models.BadgeModel;
import com.luta.trees.models.ContestModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.Locale;

public class AdapterContests extends RecyclerView.Adapter<AdapterContests.MyViewHolder> {

    private final Context context;
    private final ArrayList<ContestModel> models;
    private final boolean isActive;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private RoundedImageView imageView;
        private TextView titleTextView1;
        private TextView titleTextView2;
        private TextView titleTextView3;
        private TextView titleTextView4;
        private TextView titleTextView;
        private LinearLayoutCompat rankingLinearLayout;
        private AppCompatButton startContestButton;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView1 = view.findViewById(R.id.titleTextView1);
            titleTextView2 = view.findViewById(R.id.titleTextView2);
            titleTextView3 = view.findViewById(R.id.titleTextView3);
            titleTextView4 = view.findViewById(R.id.titleTextView4);
            titleTextView = view.findViewById(R.id.titleTextView);
            rankingLinearLayout = view.findViewById(R.id.rankingLinearLayout);
            startContestButton = view.findViewById(R.id.startContestButton);
        }
    }

    public AdapterContests(Context context, ArrayList<ContestModel> models, boolean isActive) {
        this.context = context;
        this.models = models;
        this.isActive = isActive;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_contests_cell, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ContestModel contestModel = models.get(position);

        Glide.with(context).load(contestModel.contest_image).into(holder.imageView);

        holder.titleTextView.setText(contestModel.contest_name);
        holder.titleTextView1.setText(contestModel.prize);

        if (contestModel.rank == 0){
            holder.titleTextView2.setText("-");
        }else{
            holder.titleTextView2.setText(contestModel.rank + getDayOfMonthSuffix(contestModel.rank));
        }


        holder.titleTextView3.setText(contestModel.start_date);
        holder.titleTextView4.setText(contestModel.end_Date);

        if (isActive) {
            holder.startContestButton.setVisibility(View.VISIBLE);
        } else {
            holder.startContestButton.setVisibility(View.GONE);
        }

        holder.rankingLinearLayout.setOnClickListener(v -> {
            Intent intent = new Intent(context, ContestLeaderboard.class);
            intent.putExtra("contestId", contestModel.id);
            context.startActivity(intent);
        });

        holder.itemView.setOnClickListener(v -> {
            if (isActive) {
                Intent intent = new Intent(context, ContestQuestionScreen.class);
                intent.putExtra("contestModel", contestModel);
                context.startActivity(intent);
            }
        });

        holder.startContestButton.setOnClickListener(v -> {
            if (isActive) {
                Intent intent = new Intent(context, ContestQuestionScreen.class);
                intent.putExtra("contestModel", contestModel);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    String getDayOfMonthSuffix(final int n) {
        if (n >= 11 && n <= 13) {
            return "th";
        }
        switch (n % 10) {
            case 1:  return "st";
            case 2:  return "nd";
            case 3:  return "rd";
            default: return "th";
        }
    }
}