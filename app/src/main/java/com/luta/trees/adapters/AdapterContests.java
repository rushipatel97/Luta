package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.activities.ContestLeaderboard;
import com.luta.trees.activities.ContestQuestionScreen;
import com.luta.trees.activities.EducationScreen;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.ContestModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterContests extends RecyclerView.Adapter<AdapterContests.MyViewHolder> {

    private final Context context;
    private final ArrayList<ContestModel> models;
    private final int isActive;
    private final int isAllKnowladgeTestCompleted;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private RoundedImageView imageView;
        private TextView titleTextView1;
        private TextView titleTextView2;
        private TextView titleTextView3;
        private TextView titleTextView4;
        private TextView titleTextView;
        private AppCompatButton startContestButton;
        private AppCompatButton viewLeaderBoardButton;
        private RelativeLayout rankingLinearLayout;
        private AppCompatButton startBoardButton;
        private LinearLayoutCompat linearLayoutUpcoming;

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
        }
    }

    public AdapterContests(Context context, ArrayList<ContestModel> models, int isActive, int isAllKnowladgeTestCompleted) {
        this.context = context;
        this.models = models;
        this.isActive = isActive;
        this.isAllKnowladgeTestCompleted = isAllKnowladgeTestCompleted;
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

        if (contestModel.rank == 0) {
            holder.titleTextView2.setText("N/A");
        } else {
            holder.titleTextView2.setText(contestModel.rank + getDayOfMonthSuffix(contestModel.rank));
        }

        holder.titleTextView3.setText(contestModel.start_date);
        holder.titleTextView4.setText(contestModel.end_Date);

        if (contestModel.is_knowledge_test.equals("1")) {
            holder.viewLeaderBoardButton.setText("Score");
            holder.startContestButton.setText("Score");
        } else {
            holder.viewLeaderBoardButton.setText(context.getResources().getString(R.string.str_rankings));
            holder.startContestButton.setText(context.getResources().getString(R.string.str_rankings));
        }

        holder.startBoardButton.setText(context.getResources().getString(R.string.str_start_quiz));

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
                if (contestModel.is_knowledge_test.equals("1")) {
                    Intent intent = new Intent(context, ContestQuestionScreen.class);
                    intent.putExtra("contestModel", contestModel);
                    ((BaseActivity) context).startActivityForResult(intent, 111);
                } else {
                    if (isAllKnowladgeTestCompleted == 1) {
                        Intent intent = new Intent(context, ContestQuestionScreen.class);
                        intent.putExtra("contestModel", contestModel);
                        context.startActivity(intent);
                    } else {
                        Toast.makeText(context, "Please complete your knowledge test first", Toast.LENGTH_SHORT).show();
                    }
                }


                //}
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