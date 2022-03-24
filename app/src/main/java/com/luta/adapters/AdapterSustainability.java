package com.luta.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.activities.WebViewActivity;

import java.util.ArrayList;

public class AdapterSustainability extends RecyclerView.Adapter<AdapterSustainability.MyViewHolder> {

    private final Context context;
    private final ArrayList<String> models;
    private final ArrayList<Boolean> bools;
    private final ArrayList<Boolean> actionable;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView furnaceTextView;
        private ImageView imageView;

        MyViewHolder(View view) {
            super(view);

            furnaceTextView = view.findViewById(R.id.furnaceTextView);
            imageView = view.findViewById(R.id.imageView);
        }
    }

    public AdapterSustainability(Context context, ArrayList<String> models, ArrayList<Boolean> bools, ArrayList<Boolean> actionable) {
        this.context = context;
        this.models = models;
        this.bools = bools;
        this.actionable = actionable;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_impact_recommendations, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.furnaceTextView.setText(models.get(position));

        if (bools.get(position)) {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.rightarr));
        } else {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.profile_following_check));
        }

        if (actionable.get(position)) {
            holder.imageView.setVisibility(View.VISIBLE);
        } else {
            holder.imageView.setVisibility(View.GONE);
        }

        holder.imageView.setOnClickListener(view -> {
            if (bools.get(position)) {
                if (position == 2) {
                    Intent intent = new Intent(context, WebViewActivity.class);
                    intent.putExtra("webview", 21);
                    context.startActivity(intent);
                } else {
                    if (models.get(position).contains("furnace")) {
                        showAlert(position, "Are you sure you want to upgrade furnace?");
                    } else if (models.get(position).contains("conditioner")) {
                        showAlert(position, "Are you sure you want to upgrade air conditioner?");
                    }
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    private void showAlert(int position, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();

                    UpgradeImpact upgradeImpact = (UpgradeImpact) context;
                    upgradeImpact.upgrade(position);
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    public interface UpgradeImpact {
        void upgrade(int pos);
    }
}