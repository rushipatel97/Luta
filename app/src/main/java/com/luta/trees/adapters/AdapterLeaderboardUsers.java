package com.luta.trees.adapters;


import static com.luta.trees.utils.Commons.round;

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
import com.luta.trees.R;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.models.LeaderBoardModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterLeaderboardUsers extends RecyclerView.Adapter<AdapterLeaderboardUsers.MyViewHolder> {

    private final Context context;
    private final ArrayList<LeaderBoardModel> models;
    public int which;
    private final boolean showRankImage;
    public boolean isSearch;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView rankingsTextView;
        private final TextView userNameTextViewPrivate;
        private final TextView userNameTextView;
        private final TextView followersTextView;
        private final TextView changeTextView;
        private final CircleImageView userImageView;
        private final ImageView rankwhite;
        private final ImageView whiteBox;

        MyViewHolder(View view) {
            super(view);

            rankingsTextView = view.findViewById(R.id.rankingsTextView);
            userImageView = view.findViewById(R.id.userImageView);
            userNameTextViewPrivate = view.findViewById(R.id.userNameTextViewPrivate);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            followersTextView = view.findViewById(R.id.followersTextView);
            changeTextView = view.findViewById(R.id.changeTextView);
            rankwhite = view.findViewById(R.id.rankwhite);
            whiteBox = view.findViewById(R.id.whiteBox);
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

            holder.userNameTextView.setText(leaderBoardModel.user.full_name);
            holder.followersTextView.setText(leaderBoardModel.user.UserFollowersInfo +context.getResources().getString(R.string.str_followers3));
            Glide.with(context).load(leaderBoardModel.user.profile_image).placeholder(R.drawable.default_user).into(holder.userImageView);

            if (leaderBoardModel.user.is_private.equalsIgnoreCase("1")) {
                holder.userNameTextViewPrivate.setVisibility(View.VISIBLE);
                Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);

                holder.userNameTextView.setVisibility(View.GONE);
                holder.followersTextView.setVisibility(View.GONE);
                holder.whiteBox.setVisibility(View.GONE);
                holder.changeTextView.setVisibility(View.GONE);

            } else {
                holder.userNameTextViewPrivate.setVisibility(View.GONE);

                holder.userNameTextView.setVisibility(View.VISIBLE);
                holder.followersTextView.setVisibility(View.VISIBLE);
                holder.whiteBox.setVisibility(View.VISIBLE);
                holder.changeTextView.setVisibility(View.VISIBLE);
            }
        } else {
            holder.userNameTextView.setText("");
            holder.followersTextView.setText(context.getResources().getString(R.string.str_0_followers));
            Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
            holder.userNameTextViewPrivate.setVisibility(View.GONE);

            holder.userNameTextView.setVisibility(View.VISIBLE);
            holder.followersTextView.setVisibility(View.VISIBLE);
            holder.whiteBox.setVisibility(View.VISIBLE);
            holder.changeTextView.setVisibility(View.VISIBLE);
        }

        if (isSearch) {
            holder.rankingsTextView.setText(String.valueOf((leaderBoardModel.current_rank)));
        } else {
            holder.rankingsTextView.setText(String.valueOf((position + 4)));
        }

        int rank;
        if (isSearch) {
            rank = leaderBoardModel.current_rank - leaderBoardModel.previous_rank;
        } else {
            if (which == 1) {
                rank = Integer.parseInt(leaderBoardModel.current_all_time_rank) - Integer.parseInt(leaderBoardModel.previous_all_time_rank);
            } else if (which == 2) {
                rank = Integer.parseInt(leaderBoardModel.current_weekly_rank) - Integer.parseInt(leaderBoardModel.previous_weekly_rank);
            } else {
                rank = Integer.parseInt(leaderBoardModel.current_monthly_rank) - Integer.parseInt(leaderBoardModel.previous_monthly_rank);
            }
        }

        holder.changeTextView.setText(round(Double.parseDouble(leaderBoardModel.co2consumption), 1) + context.getString(R.string.kg));

        if (showRankImage /*&& which != 1*/) {
            holder.rankwhite.setVisibility(View.VISIBLE);
            if (rank > 0) {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankup));
            } /*else if (rank < 0)*/ else {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankdown));
            }/* else {
                holder.rankwhite.setImageDrawable(context.getResources().getDrawable(R.drawable.rankwhite));
            }*/
        } else {
            holder.rankwhite.setVisibility(View.INVISIBLE);
        }

        holder.itemView.setOnClickListener(view -> {
            if (leaderBoardModel.user != null && !leaderBoardModel.user.is_private.equalsIgnoreCase("1") && leaderBoardModel.user.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                if (leaderBoardModel.user != null) {
                    intent.putExtra("userId", leaderBoardModel.user.id);
                }
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}
