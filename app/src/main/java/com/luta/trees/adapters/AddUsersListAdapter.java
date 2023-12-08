package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.hideKeyboard;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.AddUsersGroupScreen;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.interfaces.FollowUnfollowInterface;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AddUsersListAdapter extends RecyclerView.Adapter<AddUsersListAdapter.MyViewHolder> {

    private ArrayList<UserModel> usersListModels;
    private Context context;
    public boolean isLogin;
    public boolean isSearch;
    public ArrayList<Integer> userids = new ArrayList<>();

    class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView nameTextView;
        private TextView followersCountTextView;
        private CircleImageView imageView;
        private RelativeLayout relativeLayout;
        private ImageView verifiedImageView;
        private ImageView checkedImageView;

        private MyViewHolder(View view) {
            super(view);
            nameTextView = view.findViewById(R.id.nameTextView);
            followersCountTextView = view.findViewById(R.id.followersCountTextView);
            imageView = view.findViewById(R.id.imageView);
            relativeLayout = view.findViewById(R.id.relativeLayout);
            verifiedImageView = view.findViewById(R.id.verifiedImageView);
            checkedImageView = view.findViewById(R.id.checkedImageView);
        }
    }

    public AddUsersListAdapter(ArrayList<UserModel> usersListModels, Context context) {
        this.usersListModels = usersListModels;
        this.context = context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.add_adapter_users, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

        final UserModel usersListModel = usersListModels.get(position);

        holder.nameTextView.setText(usersListModel.username);
        holder.followersCountTextView.setText(usersListModel.UserFollowersInfo + context.getResources().getString(R.string.str_followers2));

        if (userids.contains(usersListModel.id)) {
            holder.checkedImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
        } else {
            holder.checkedImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        }

        /*if (usersListModel.is_verified.equalsIgnoreCase("1")) {
            holder.verifiedImageView.setVisibility(View.VISIBLE);
        } else {
            holder.verifiedImageView.setVisibility(View.GONE);
        }*/

        holder.checkedImageView.setOnClickListener(v -> {

            if (((AddUsersGroupScreen) context).userids.contains(usersListModel.id)) {
                holder.checkedImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
                ((AddUsersGroupScreen) context).userids.remove((Integer) usersListModel.id);
            } else {
                holder.checkedImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
                ((AddUsersGroupScreen) context).addUserIds(usersListModel.id);
            }
        });

        holder.nameTextView.setOnClickListener(v -> {
            performClick(usersListModel);
        });

        holder.followersCountTextView.setOnClickListener(v -> {
            performClick(usersListModel);
        });

        holder.imageView.setOnClickListener(v -> {
            performClick(usersListModel);
        });

        Glide.with(context).load(usersListModel.profile_image).placeholder(R.drawable.default_user).into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return usersListModels.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    private void performClick(UserModel usersListModel) {
        if (isLogin) {
            return;
        }
        hideKeyboard((Activity) context);
        if (usersListModel.isUserBlockByYou != 1) {
            Intent newintent = new Intent(context, OtherUserProfileScreen.class);
            newintent.putExtra("userId", usersListModel.id);
            if (isSearch) {
                ((Activity) context).startActivityForResult(newintent, 111);
            } else {
                context.startActivity(newintent);
            }
        }
    }
}