package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.showDialogWithTitle;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.ContestLeaderboard;
import com.luta.trees.activities.ContestQuestionScreen;
import com.luta.trees.models.ContestModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterContests extends RecyclerView.Adapter<AdapterContests.MyViewHolder> {

    private final Context context;
    private final ArrayList<ContestModel> models;
    private final int isActive;

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ContestModel contestModel = models.get(position);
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

                    holder.crd_view.setBackgroundTintList(ColorStateList.valueOf(lighterColor));
                    holder.startBoardButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                    holder.viewLeaderBoardButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                    holder.startContestButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                }
            }
        } catch (Exception e) {
        }
        Glide.with(context).load(contestModel.contest_image).into(holder.imageView);

        holder.titleTextView.setText(contestModel.contest_name);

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
            showDialogWithTitle(contestModel.contest_name, "Quiz Name", context);
        });

        holder.titleTextView1.setText(contestModel.prize);

        if (contestModel.rank == 0) {
            holder.titleTextView2.setText("N/A");
        } else {
            holder.titleTextView2.setText(contestModel.rank + getDayOfMonthSuffix(contestModel.rank));
        }

        holder.titleTextView3.setText(contestModel.start_date);
        holder.titleTextView4.setText(contestModel.end_Date);

        if (isActive == 1) {
            holder.startContestButton.setVisibility(View.GONE);
            holder.linearLayoutUpcoming.setVisibility(View.VISIBLE);
            holder.rankingLinearLayout.setVisibility(View.VISIBLE);
        } else if (isActive == 2) {
            holder.startContestButton.setVisibility(View.VISIBLE);
            holder.rankingLinearLayout.setVisibility(View.VISIBLE);
            holder.linearLayoutUpcoming.setVisibility(View.GONE);
        } else {
            holder.startContestButton.setVisibility(View.GONE);
            holder.linearLayoutUpcoming.setVisibility(View.GONE);
            holder.rankingLinearLayout.setVisibility(View.GONE);
        }

        holder.viewLeaderBoardButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, ContestLeaderboard.class);
            intent.putExtra("contestId", contestModel.id);
            context.startActivity(intent);
        });

        holder.startContestButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, ContestLeaderboard.class);
            intent.putExtra("contestId", contestModel.id);
            context.startActivity(intent);
        });

        holder.startBoardButton.setOnClickListener(v -> {
            if (isActive == 1) {
                /*if (BuildConfig.FLAVOR.equals("Rogers")) {
                    Intent intent = new Intent(context, EducationScreen.class);
                    intent.putExtra("contestModel", contestModel);
                    context.startActivity(intent);
                } else {*/
                    Intent intent = new Intent(context, ContestQuestionScreen.class);
                    intent.putExtra("contestModel", contestModel);
                    context.startActivity(intent);
                //}
            }
        });
    }

    public AdapterContests(Context context, ArrayList<ContestModel> models, int isActive) {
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

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private RoundedImageView imageView;
        private TextView titleTextView1;
        private TextView titleTextView2;
        private TextView titleTextView3;
        private TextView titleTextView4;
        private TextView titleTextView;
        private ImageView infoImageView;
        private AppCompatButton startContestButton;
        private AppCompatButton viewLeaderBoardButton;
        private RelativeLayout rankingLinearLayout;
        private AppCompatButton startBoardButton;
        private LinearLayoutCompat linearLayoutUpcoming;
        private CardView crd_view;
        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            titleTextView1 = view.findViewById(R.id.titleTextView1);
            titleTextView2 = view.findViewById(R.id.titleTextView2);
            titleTextView3 = view.findViewById(R.id.titleTextView3);
            titleTextView4 = view.findViewById(R.id.titleTextView4);
            titleTextView = view.findViewById(R.id.titleTextView);
            startContestButton = view.findViewById(R.id.startContestButton);
            linearLayoutUpcoming = view.findViewById(R.id.linearLayoutUpcoming);
            startBoardButton = view.findViewById(R.id.startBoardButton);
            viewLeaderBoardButton = view.findViewById(R.id.viewLeaderBoardButton);
            rankingLinearLayout = view.findViewById(R.id.rankingLinearLayout);
            infoImageView = view.findViewById(R.id.infoImageView);
            crd_view = view.findViewById(R.id.crd_view);
        }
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
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }
}