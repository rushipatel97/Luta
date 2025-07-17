package com.luta.trees.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.luta.trees.R;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;
import java.util.Objects;

public class SearchUserAdapter extends ArrayAdapter<UserModel> {

    public SearchUserAdapter(Activity context, ArrayList<UserModel> usersListModels) {
        super(context, 0, usersListModels);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        String username = Objects.requireNonNull(getItem(position)).full_name;

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_search_username, parent, false);
        }

        TextView userName = convertView.findViewById(R.id.userName);
        ImageView userAvatar = convertView.findViewById(R.id.userAvatar);

        userName.setText(username);
        //  userAvatar.setImageResource(...);

        return convertView;
    }

}

