package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.luta.trees.R;
import com.luta.trees.activities.AddUsersGroupScreen;
import com.luta.trees.activities.CommunityLeaderboard;
import com.luta.trees.activities.GroupsListingScreen;
import com.luta.trees.activities.LeaderboardV1;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class AdapterGroups extends RecyclerView.Adapter<AdapterGroups.MyViewHolder> {

    private final Context context;
    private final ArrayList<GroupModel> groupModels;
    public int which;
    private UserModel userModel;
    private boolean isCommunity;
    private final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    private int userId;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private SwipeRevealLayout swipeRevealLayout;
        private final TextView groupNameTextView;
        private final TextView membersTextView;
        private final TextView addmembersTextView;
        private TextView deleteButton;
        private RelativeLayout relativeLayout;

        MyViewHolder(View view) {
            super(view);
            swipeRevealLayout = view.findViewById(R.id.swipeRevealLayout);
            groupNameTextView = view.findViewById(R.id.groupNameTextView);
            membersTextView = view.findViewById(R.id.membersTextView);
            deleteButton = view.findViewById(R.id.deleteButton);
            addmembersTextView = view.findViewById(R.id.addmembersTextView);
            relativeLayout = view.findViewById(R.id.relativeLayout);
        }
    }

    public AdapterGroups(Context context, ArrayList<GroupModel> groupModels, UserModel userModel, boolean isCommunity) {
        this.context = context;
        this.groupModels = groupModels;
        this.userModel = userModel;
        this.isCommunity = isCommunity;

        viewBinderHelper.setOpenOnlyOne(true);

        userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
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

        viewBinderHelper.bind(holder.swipeRevealLayout, String.valueOf(groupModel.id));

        holder.groupNameTextView.setText(groupModel.group_name);
        if (groupModel.count > 1) {
            holder.membersTextView.setText(groupModel.count + context.getResources().getString(R.string.str_members));
        } else {
            holder.membersTextView.setText(groupModel.count + context.getResources().getString(R.string.str_member));
        }

        if (groupModel.fk_user_id == userId) {
            holder.addmembersTextView.setText(context.getResources().getString(R.string.str_add_members));
            holder.addmembersTextView.setTextColor(context.getResources().getColor(R.color.grey_1));
            viewBinderHelper.unlockSwipe(String.valueOf(groupModel.id));
        } else {
            holder.addmembersTextView.setText(context.getResources().getString(R.string.str_exit_group));
            holder.addmembersTextView.setTextColor(context.getResources().getColor(R.color.red));
            viewBinderHelper.lockSwipe(String.valueOf(groupModel.id));
        }

        holder.deleteButton.setOnClickListener(v -> {
            if (holder.swipeRevealLayout.isOpened()) {
                ((GroupsListingScreen) context).showDeleteGroup(groupModel.id);
            }
        });

        holder.addmembersTextView.setOnClickListener(v -> {

            if (holder.addmembersTextView.getText().toString().trim().equalsIgnoreCase(context.getResources().getString(R.string.str_exit_group))){
                ((GroupsListingScreen) context).exitGroup(groupModel.id);
                return;
            }

            Intent intent = new Intent(context, AddUsersGroupScreen.class);
            intent.putExtra("groupName", groupModel.group_name);
            intent.putExtra("groupModel", groupModel);
            intent.putExtra("isEdit", true);
            ((Activity) context).startActivityForResult(intent, 121);
        });

        holder.relativeLayout.setOnClickListener(v -> {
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
