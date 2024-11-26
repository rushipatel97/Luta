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
import com.luta.trees.models.RedemHistoryModel;
import com.luta.trees.models.ResourcesItemModel;

import java.util.ArrayList;

public class AdapterRedeemHistory extends RecyclerView.Adapter<AdapterRedeemHistory.MyViewHolder> {

    private Context context;
    private ArrayList<RedemHistoryModel> newsLetterModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView titleTv, dateTv, coinTv;

        MyViewHolder(View view) {
            super(view);
            titleTv = view.findViewById(R.id.titleTv);
            dateTv = view.findViewById(R.id.dateTv);
            coinTv = view.findViewById(R.id.coinTv);
        }
    }

    public AdapterRedeemHistory(Context context, ArrayList<RedemHistoryModel> newsLetterModels) {
        this.context = context;
        this.newsLetterModels = newsLetterModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_redeem_history_item, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        RedemHistoryModel newsLetterModel = newsLetterModels.get(position);
        if (newsLetterModel.monthlydrawInfo != null) {
            holder.titleTv.setText("Redeemed for " +newsLetterModel.monthlydrawInfo.title);
        } else if (newsLetterModel.redemInfo != null) {
            holder.titleTv.setText(newsLetterModel.redemInfo.title);
        }

        holder.dateTv.setText(newsLetterModel.date);
        holder.coinTv.setText("-" + newsLetterModel.ghg_coins);

    }

    @Override
    public int getItemCount() {
        return newsLetterModels.size();
    }
}

