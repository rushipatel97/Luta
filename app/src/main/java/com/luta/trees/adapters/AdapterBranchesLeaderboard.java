package com.luta.trees.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.models.BranchModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterBranchesLeaderboard extends RecyclerView.Adapter<AdapterBranchesLeaderboard.MyViewHolder> {

    private final Context context;
    private final ArrayList<BranchModel> models;
    public int which;
    public boolean isSearch;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView rankingsTextView;
        private final TextView userNameTextView;
        private final TextView userNameTextView2;
        private final TextView followersTextView;
        private final TextView changeTextView;
        private final CircleImageView userImageView;

        MyViewHolder(View view) {
            super(view);

            rankingsTextView = view.findViewById(R.id.rankingsTextView);
            userImageView = view.findViewById(R.id.userImageView);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            userNameTextView2 = view.findViewById(R.id.userNameTextView2);
            followersTextView = view.findViewById(R.id.followersTextView);
            changeTextView = view.findViewById(R.id.changeTextView);
        }
    }

    public AdapterBranchesLeaderboard(Context context, ArrayList<BranchModel> models, int which) {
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

        BranchModel leaderBoardModel = models.get(position);

        if (leaderBoardModel != null) {
            holder.changeTextView.setText(leaderBoardModel.totalpoint + "");
            holder.userNameTextView2.setText(leaderBoardModel.name);
            holder.userNameTextView2.setVisibility(View.VISIBLE);
            holder.userNameTextView.setVisibility(View.GONE);
            holder.followersTextView.setVisibility(View.GONE);
            Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
        } else {
            holder.userNameTextView2.setText("");
            holder.userNameTextView2.setVisibility(View.VISIBLE);
            holder.userNameTextView.setVisibility(View.GONE);
            holder.followersTextView.setVisibility(View.GONE);
            Glide.with(context).load("").placeholder(R.drawable.default_user).into(holder.userImageView);
        }

        if (isSearch) {
            if (leaderBoardModel != null) {
                holder.rankingsTextView.setText(String.valueOf((leaderBoardModel.rank)));
            }else {
                holder.rankingsTextView.setText(String.valueOf((position + 1)));
            }
        } else {
            holder.rankingsTextView.setText(String.valueOf((position + 4)));
        }
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

