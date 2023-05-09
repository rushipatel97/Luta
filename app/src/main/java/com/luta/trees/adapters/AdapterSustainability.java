package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.luta.trees.R;
import com.luta.trees.activities.DonationsScreen;
import com.luta.trees.activities.WebViewActivity;
import com.luta.trees.models.SustainabilityLocalModel;

import java.util.ArrayList;

public class AdapterSustainability extends RecyclerView.Adapter<AdapterSustainability.MyViewHolder> {

    private final Context context;
    private final ArrayList<SustainabilityLocalModel> sustainabilityLocalModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView furnaceTextView;
        private ImageView imageView;
        private ImageView infoImageView;

        MyViewHolder(View view) {
            super(view);

            furnaceTextView = view.findViewById(R.id.furnaceTextView);
            imageView = view.findViewById(R.id.imageView);
            infoImageView = view.findViewById(R.id.infoImageView);
        }
    }

    public AdapterSustainability(Context context, ArrayList<SustainabilityLocalModel> sustainabilityLocalModels) {
        this.context = context;
        this.sustainabilityLocalModels = sustainabilityLocalModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_impact_recommendations, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        if (sustainabilityLocalModels.get(position).isAction) {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.rightarr));
        } else {
            holder.imageView.setImageDrawable(context.getDrawable(R.drawable.profile_following_check));
        }

        holder.furnaceTextView.setText(sustainabilityLocalModels.get(position).message);

        if (!sustainabilityLocalModels.get(position).isAction && sustainabilityLocalModels.get(position).type == 1) {
            holder.infoImageView.setVisibility(View.VISIBLE);
        } else {
            holder.infoImageView.setVisibility(View.GONE);
        }

        if (sustainabilityLocalModels.get(position).actionImage) {
            holder.imageView.setVisibility(View.VISIBLE);
        } else {
            holder.imageView.setVisibility(View.GONE);
        }

        holder.infoImageView.setOnClickListener(view -> showNetDialogForPopUp());

        holder.imageView.setOnClickListener(view -> {
            if (sustainabilityLocalModels.get(position).isAction) {
                if (sustainabilityLocalModels.get(position).type == 1) {
                    showAlert(true, "Are you sure you want to upgrade furnace?");
                } else if (sustainabilityLocalModels.get(position).type == 2) {
                    showAlert(false, "Are you sure you want to upgrade air conditioner?");
                } else if (sustainabilityLocalModels.get(position).type == 3) {
                    /*Intent intent = new Intent(context, WebViewActivity.class);
                    intent.putExtra("webview", 21);
                    context.startActivity(intent);*/

                    Intent intent = new Intent(context, DonationsScreen.class);
                    context.startActivity(intent);
                }
            }
        });

        holder.furnaceTextView.setOnClickListener(view -> {
            if (sustainabilityLocalModels.get(position).isAction) {
                if (sustainabilityLocalModels.get(position).type == 4) {
                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    Uri uri = Uri.fromParts("package", context.getPackageName(), null);
                    intent.setData(uri);
                    context.startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return sustainabilityLocalModels.size();
    }

    private void showAlert(boolean position, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();

                    UpgradeImpact upgradeImpact = (UpgradeImpact) context;
                    upgradeImpact.upgrade(position ? 0 : 1);
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    public interface UpgradeImpact {
        void upgrade(int pos);
    }

    public void showNetDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(context, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = ((Activity) context).getLayoutInflater().inflate(R.layout.dialog_furnace_info, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }
}