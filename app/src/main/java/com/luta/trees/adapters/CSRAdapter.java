package com.luta.trees.adapters;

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
import com.google.gson.Gson;
import com.luta.trees.R;
import com.luta.trees.activities.CSRActivity;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.models.CSRModel;

import java.util.List;

public class CSRAdapter extends RecyclerView.Adapter<CSRAdapter.ViewHolder> {

    List<CSRModel> csrModelList;
    Context context;

    public CSRAdapter(Context context, List<CSRModel> list) {
        this.context = context;
        this.csrModelList = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_csrview, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CSRModel csrModelItem = csrModelList.get(position);
        Glide.with(context).load(csrModelItem.image).placeholder(R.drawable.default_user).into(holder.image);
        holder.title.setText(csrModelItem.name);

        holder.itemView.setOnClickListener(v -> {
            Gson gson = new Gson();
            String csrModelItemJson = gson.toJson(csrModelItem);
            Intent intent = new Intent(context, CSRActivity.class);
            intent.putExtra("csrModel", csrModelItemJson);
            intent.putExtra("isFromCSR", true);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return csrModelList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView title;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.crsImage);
            title = itemView.findViewById(R.id.crsLabel);
        }
    }
}
