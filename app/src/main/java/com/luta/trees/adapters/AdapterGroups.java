package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.activities.CommunityLeaderboard;
import com.luta.trees.activities.LeaderboardV1;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class AdapterGroups extends RecyclerView.Adapter<AdapterGroups.MyViewHolder> {

    private final Context context;
    private final ArrayList<GroupModel> groupModels;
    public int which;
    private UserModel userModel;
    private boolean isCommunity;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView groupNameTextView;
        private final TextView membersTextView;

        MyViewHolder(View view) {
            super(view);

            groupNameTextView = view.findViewById(R.id.groupNameTextView);
            membersTextView = view.findViewById(R.id.membersTextView);
        }
    }

    public AdapterGroups(Context context, ArrayList<GroupModel> groupModels, UserModel userModel, boolean isCommunity) {
        this.context = context;
        this.groupModels = groupModels;
        this.userModel = userModel;
        this.isCommunity = isCommunity;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_groups_list, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        GroupModel groupModel = groupModels.get(position);
        holder.groupNameTextView.setText(groupModel.group_name);
        if (groupModel.count > 1) {
            holder.membersTextView.setText(groupModel.count + " Members");
        } else {
            holder.membersTextView.setText(groupModel.count + " Member");
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent;
            if (isCommunity) {
                intent = new Intent(context, CommunityLeaderboard.class);
            } else {
                intent = new Intent(context, LeaderboardV1.class);
            }

            intent.putExtra("userModel", userModel);
            intent.putExtra("groupId", groupModel.id);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return groupModels.size();
    }
}
