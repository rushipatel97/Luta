package com.luta.adapters;

import static com.luta.utils.Commons.round;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.activities.OtherUserProfileScreen;
import com.luta.models.LeaderBoardModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterLeaderboardUsers extends RecyclerView.Adapter<AdapterLeaderboardUsers.MyViewHolder> {

    private final Context context;
    private final ArrayList<LeaderBoardModel> models;
    public int which;
    private boolean showRankImage;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView rankingsTextView;
        private TextView userNameTextView;
        private TextView followersTextView;
        private TextView changeTextView;
        private CircleImageView userImageView;
        private ImageView rankwhite;

        MyViewHolder(View view) {
            super(view);

            rankingsTextView = view.findViewById(R.id.rankingsTextView);
            userImageView = view.findViewById(R.id.userImageView);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            followersTextView = view.findViewById(R.id.followersTextView);
            changeTextView = view.findViewById(R.id.changeTextView);
            rankwhite = view.findViewById(R.id.rankwhite);
        }
    }

    public AdapterLeaderboardUsers(Context context, ArrayList<LeaderBoardModel> models, int which, boolean showRankImage) {
        this.context = context;
        this.models = models;
        this.which = which;
        this.showRankImage = showRankImage;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_users, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        LeaderBoardModel leaderBoardModel = models.get(position);

        if (leaderBoardModel.user != null) {
            holder.userNameTextView.setText(leaderBoardModel.user.username);
            holder.followersTextView.setText(leaderBoardModel.user.UserFollowersInfo + " followers");
            Glide.with(context).load(leaderBoardModel.user.profile_image).placeholder(R.drawable.default_user).into(holder.userImageView);
        } else {
            holder.userNameTextView.setText("");
            holder.followersTextView.setText("0 followers");
            Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
        }

        int rank = 0;
        holder.rankingsTextView.setText(leaderBoardModel.current_all_time_rank);
        if (which == 1) {
            rank = Integer.parseInt(leaderBoardModel.current_all_time_rank) - Integer.parseInt(leaderBoardModel.previous_all_time_rank);
        } else if (which == 2) {
            holder.rankingsTextView.setText(leaderBoardModel.current_weekly_rank);
            rank = Integer.parseInt(leaderBoardModel.current_weekly_rank) - Integer.parseInt(leaderBoardModel.previous_weekly_rank);
        } else {
            holder.rankingsTextView.setText(leaderBoardModel.current_monthly_rank);
            rank = Integer.parseInt(leaderBoardModel.current_monthly_rank) - Integer.parseInt(leaderBoardModel.previous_monthly_rank);
        }

        holder.changeTextView.setText(round(Double.parseDouble(leaderBoardModel.co2consumption), 2)  + "kg"/*+ context.getResources().getString(R.string.kg)*/);

        if (showRankImage && which != 1) {
            holder.rankwhite.setVisibility(View.VISIBLE);
            if (rank > 0) {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankup));
            } else if (rank < 0) {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankdown));
            } else {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankwhite));
            }
        } else {
            holder.rankwhite.setVisibility(View.INVISIBLE);
        }

        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, OtherUserProfileScreen.class);
            if (leaderBoardModel.user != null) {
                intent.putExtra("userId", leaderBoardModel.user.id);
            }
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

