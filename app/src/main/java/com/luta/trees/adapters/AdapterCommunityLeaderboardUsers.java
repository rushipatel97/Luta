package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterCommunityLeaderboardUsers extends RecyclerView.Adapter<AdapterCommunityLeaderboardUsers.MyViewHolder> {

    private final Context context;
    private final ArrayList<UserModel> models;
    public int which;
    public boolean isSearch;
    public boolean isContest;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView rankingsTextView;
        private final TextView userNameTextView;
        private final TextView followersTextView;
        private final TextView changeTextView;
        private final CircleImageView userImageView;

        MyViewHolder(View view) {
            super(view);

            rankingsTextView = view.findViewById(R.id.rankingsTextView);
            userImageView = view.findViewById(R.id.userImageView);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            followersTextView = view.findViewById(R.id.followersTextView);
            changeTextView = view.findViewById(R.id.changeTextView);
        }
    }

    public AdapterCommunityLeaderboardUsers(Context context, ArrayList<UserModel> models, int which) {
        this.context = context;
        this.models = models;
        this.which = which;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_users_community, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        UserModel leaderBoardModel = models.get(position);

        if (leaderBoardModel != null) {
            if (leaderBoardModel.is_private.equalsIgnoreCase("1")) {
                holder.userNameTextView.setText(context.getResources().getString(R.string.str_private_user));
                Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
            } else {
                holder.userNameTextView.setText(leaderBoardModel.full_name);
                Glide.with(context).load(leaderBoardModel.profile_image).placeholder(R.drawable.default_user).into(holder.userImageView);
            }
            holder.followersTextView.setText(leaderBoardModel.UserFollowersInfo + context.getResources().getString(R.string.str_followers3));

        } else {
            holder.userNameTextView.setText("");
            holder.followersTextView.setText(context.getResources().getString(R.string.str_0_followers));
            Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
        }

        if (isSearch) {
            if (leaderBoardModel != null) {
                if (isContest) {
                    holder.rankingsTextView.setText(String.valueOf((leaderBoardModel.contestrank)));
                } else {
                    holder.rankingsTextView.setText(String.valueOf((leaderBoardModel.rank)));
                }
            } else {
                holder.rankingsTextView.setText(String.valueOf((position + 1)));
            }
        } else {
            holder.rankingsTextView.setText(String.valueOf((position + 4)));
        }

        if (leaderBoardModel != null) {
            if (isContest) {
                holder.changeTextView.setText(leaderBoardModel.userEarnedPoints + "");
            } else {
                holder.changeTextView.setText(leaderBoardModel.emulative_score + "");
            }
        } else {
            holder.changeTextView.setText("0");
        }

        holder.itemView.setOnClickListener(view -> {
            if (leaderBoardModel != null && leaderBoardModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", leaderBoardModel.id);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

