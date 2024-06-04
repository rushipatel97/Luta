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
import com.luta.trees.R;
import com.luta.trees.models.RedemOptionModel;

import java.util.ArrayList;

public class AdapterEcoChampionRedeem extends RecyclerView.Adapter<AdapterEcoChampionRedeem.MyViewHolder> {

    private Context context;
    private boolean isFromPlantTrees;
    private ArrayList<RedemOptionModel> redemOptionModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView titleTv;
        private TextView subTitleTv;
        private TextView coinTv;
        private TextView infoTv;
        private ImageView itemImage;
        private TextView pointsTextTv;


        MyViewHolder(View view) {
            super(view);
            titleTv = view.findViewById(R.id.titleTv);
            subTitleTv = view.findViewById(R.id.subTitleTv);
            itemImage = view.findViewById(R.id.itemImage);
            coinTv = view.findViewById(R.id.coinTv);
            pointsTextTv = view.findViewById(R.id.pointsTextTv);
            infoTv = view.findViewById(R.id.inofTv);

        }
    }

    public AdapterEcoChampionRedeem(Context context, ArrayList<RedemOptionModel> redemOptionModels, boolean isFromPlantTrees) {
        this.context = context;
        this.redemOptionModels = redemOptionModels;
        this.isFromPlantTrees = isFromPlantTrees;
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
        holder.coinTv.setText("" + redemOptionModel.ghg_coins);

        if (redemOptionModel.type.equalsIgnoreCase("1") && redemOptionModel.didYouParticipateInDraw == 1) {
            holder.infoTv.setVisibility(View.VISIBLE);
            holder.infoTv.setText(context.getResources().getString(R.string.str_monthly_draw_info) + " " + redemOptionModel.endDate);
        } else {
            holder.infoTv.setVisibility(View.GONE);
        }
        /*if (isFromPlantTrees && redemOptionModel.type.equalsIgnoreCase("2")) {
            holder.subTitleTv.setText(redemOptionModel.count + " " + context.getResources().getString(R.string.str_tress_will_planted));
            holder.subTitleTv.setVisibility(View.VISIBLE);
        } else {
            holder.subTitleTv.setVisibility(View.GONE);
        }*/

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