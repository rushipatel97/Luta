package com.luta.trees.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.models.RedemOptionModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AdapterRedeem extends RecyclerView.Adapter<AdapterRedeem.MyViewHolder> {

    private Context context;
    private ArrayList<RedemOptionModel> redemOptionModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView twentyFiveText;
        private TextView airMiles25Text;
        private TextView airMilesText;
        private ImageView airMilesImage;

        MyViewHolder(View view) {
            super(view);
            twentyFiveText = view.findViewById(R.id.twentyFiveText);
            airMiles25Text = view.findViewById(R.id.airMiles25Text);
            airMilesText = view.findViewById(R.id.airMilesText);
            airMilesImage = view.findViewById(R.id.airMilesImage);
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

        if (redemOptionModel.type.equalsIgnoreCase("0")) {
            holder.airMilesImage.setImageResource(R.drawable.air_miles_logo);
            holder.airMilesText.setText(context.getString(R.string.air_miles_t));
            holder.airMiles25Text.setText(redemOptionModel.third_party_coins + context.getString(R.string.miles));
        } else {
            //holder.airMilesImage.setImageResource(R.drawable.one_tree_planted);
            if(Commons.getSystemLanguage().equalsIgnoreCase("fr")){
                String imageFrench = BuildConfig.FLAVOR.toLowerCase() + "_logoforfrench";
                int imageResourceId=Commons.getDrawableResourceId(imageFrench, context);
                holder.airMilesImage.setImageResource(imageResourceId);
            }else {
                String image = BuildConfig.FLAVOR.toLowerCase() + "_logofirebase";
                int imageResourceId=Commons.getDrawableResourceId(image, context);
                holder.airMilesImage.setImageResource(imageResourceId);
            }

            //holder.airMilesText.setText(context.getString(R.string.one_tree_plan_t));
            holder.airMilesText.setText(context.getString(R.string.tree_canada));
            if (redemOptionModel.third_party_coins > 1) {
                holder.airMiles25Text.setText(redemOptionModel.third_party_coins + context.getString(R.string.trees_planted_space));
            } else {
                holder.airMiles25Text.setText(redemOptionModel.third_party_coins + context.getString(R.string.tree_planted));
            }
        }

        holder.itemView.setOnClickListener(view -> {
            RedeemCoins redeemCoins = (RedeemCoins) context;
            redeemCoins.redeem(redemOptionModel);
        });
    }

    @Override
    public int getItemCount() {
        return redemOptionModels.size();
    }

    public interface RedeemCoins {
        void redeem(RedemOptionModel redemOptionModel);
    }
}