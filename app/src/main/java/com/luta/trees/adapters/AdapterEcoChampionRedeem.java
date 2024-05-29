package com.luta.trees.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.models.RedemOptionModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AdapterEcoChampionRedeem extends RecyclerView.Adapter<AdapterEcoChampionRedeem.MyViewHolder> {

    private Context context;
    private ArrayList<RedemOptionModel> redemOptionModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView titleTv;
        private TextView coinTv;
        private ImageView itemImage;
        private TextView pointsTextTv;


        MyViewHolder(View view) {
            super(view);
            titleTv = view.findViewById(R.id.titleTv);
            itemImage = view.findViewById(R.id.itemImage);
            coinTv = view.findViewById(R.id.coinTv);
            pointsTextTv = view.findViewById(R.id.pointsTextTv);

        }
    }

    public AdapterEcoChampionRedeem(Context context, ArrayList<RedemOptionModel> redemOptionModels) {
        this.context = context;
        this.redemOptionModels = redemOptionModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_eco_champion_redeem, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

        RedemOptionModel redemOptionModel = redemOptionModels.get(position);

        Glide.with(context).load(redemOptionModel.image).into(holder.itemImage);
        holder.titleTv.setText(redemOptionModel.title);
        holder.coinTv.setText(""+redemOptionModel.ghg_coins);

        holder.itemView.setOnClickListener(view -> {
            RedeemEcoChampionCoins redeemCoins = (RedeemEcoChampionCoins) context;
            redeemCoins.redeemCoin(redemOptionModel);
        });
    }

    @Override
    public int getItemCount() {
        return redemOptionModels.size();
    }

    public interface RedeemEcoChampionCoins {
        void redeemCoin(RedemOptionModel redemOptionModel);
    }
}