package com.luta.adapters;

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
import com.luta.activities.AnswersScreen;
import com.luta.activities.VideoScreen;
import com.luta.models.BranchModel;
import com.luta.models.MediaPostModel;
import com.luta.utils.Commons;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterBranches extends RecyclerView.Adapter<AdapterBranches.MyViewHolder> {

    private final Context context;
    private final ArrayList<BranchModel> models;
    private boolean isAddMedia;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView textView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterBranches(Context context, ArrayList<BranchModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_branches, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        BranchModel model = models.get(position);
        holder.textView.setText(model.name + " (" + model.code + ")");

        holder.textView.setOnClickListener(view -> {
            SelectBranch selectBranch = (SelectBranch) context;
            selectBranch.selectBranch(holder.textView.getText().toString());
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public interface SelectBranch {
        void selectBranch(String name);
    }
}

