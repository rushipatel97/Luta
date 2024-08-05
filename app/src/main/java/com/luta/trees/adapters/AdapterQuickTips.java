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
import com.luta.trees.models.QuickTipsModel;
import com.luta.trees.models.RedemOptionModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AdapterQuickTips extends RecyclerView.Adapter<AdapterQuickTips.MyViewHolder> {

    private Context context;
    private ArrayList<QuickTipsModel> quickTipsModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView heatCoolTitle1;
        private TextView heatAndCoolInfoText1;
        private TextView connectNowText;

        MyViewHolder(View view) {
            super(view);
            heatCoolTitle1 = view.findViewById(R.id.heatCoolTitle1);
            heatAndCoolInfoText1 = view.findViewById(R.id.heatAndCoolInfoText1);
            connectNowText = view.findViewById(R.id.connectNowText);
        }
    }

    public AdapterQuickTips(Context context, ArrayList<QuickTipsModel> quickTipsModels) {
        this.context = context;
        this.quickTipsModels = quickTipsModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_quick_tips_layout, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

        QuickTipsModel quickTipsModel = quickTipsModels.get(position);
        holder.heatCoolTitle1.setText(quickTipsModel.title);
        holder.heatAndCoolInfoText1.setText(quickTipsModel.description);

        if (quickTipsModel.description.contains("click here")) {
            holder.connectNowText.setVisibility(View.VISIBLE);
        } else {
            holder.connectNowText.setVisibility(View.GONE);
        }
        holder.connectNowText.setOnClickListener(v -> {
            Commons.showConnectOakvillaDialog(context);
        });

    }

    @Override
    public int getItemCount() {
        return quickTipsModels.size();
    }

}