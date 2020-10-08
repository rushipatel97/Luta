package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.models.RedemOptionModel;

import java.util.ArrayList;

public class AdapterRedeem extends RecyclerView.Adapter<AdapterRedeem.MyViewHolder> {

    private Context context;
    private ArrayList<RedemOptionModel> redemOptionModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView twentyFiveText;
        private TextView airMiles25Text;

        MyViewHolder(View view) {
            super(view);
            twentyFiveText = view.findViewById(R.id.twentyFiveText);
            airMiles25Text = view.findViewById(R.id.airMiles25Text);
        }
    }

    public AdapterRedeem(Context context, ArrayList<RedemOptionModel> redemOptionModels) {
        this.context = context;
        this.redemOptionModels = redemOptionModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_redeem, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

        RedemOptionModel redemOptionModel = redemOptionModels.get(position);

        holder.twentyFiveText.setText(String.valueOf(redemOptionModel.ghg_coins));
        holder.airMiles25Text.setText(redemOptionModel.third_party_coins + " Air Miles");

        holder.itemView.setOnClickListener(view -> {
            showAlert(redemOptionModel);
        });
    }

    @Override
    public int getItemCount() {
        return redemOptionModels.size();
    }

    public interface RedeemCoins {
        void redeem(RedemOptionModel redemOptionModel);
    }

    private void showAlert(RedemOptionModel redemOptionModel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage("Are you sure you want to redeem?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();
                    RedeemCoins redeemCoins = (RedeemCoins) context;
                    redeemCoins.redeem(redemOptionModel);
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}