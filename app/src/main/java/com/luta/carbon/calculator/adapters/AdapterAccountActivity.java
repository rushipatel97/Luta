package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.models.GetAllActivityAndGetEarningModel;

import java.util.ArrayList;

public class AdapterAccountActivity extends RecyclerView.Adapter<AdapterAccountActivity.MyViewHolder> {

    private Context context;
    private ArrayList<GetAllActivityAndGetEarningModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView twentyFiveText;
        private TextView textView;

        MyViewHolder(View view) {
            super(view);
            twentyFiveText = view.findViewById(R.id.twentyFiveText);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterAccountActivity(Context context, ArrayList<GetAllActivityAndGetEarningModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_account_activity, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        GetAllActivityAndGetEarningModel model = models.get(position);

        if (model.transaction_type.equalsIgnoreCase("0")) {
            holder.twentyFiveText.setText(model.ghg_coins + "");
        } else {
            holder.twentyFiveText.setText("-" + model.ghg_coins);
        }

        if (model.transaction_type.equalsIgnoreCase("1")) {
            holder.textView.setText(context.getString(R.string.redeemed_text));
        } else {
            if (model.rewards_type.equalsIgnoreCase("0")) {
                holder.textView.setText(context.getString(R.string.furnace_rew));
            } else if (model.rewards_type.equalsIgnoreCase("1")) {
                holder.textView.setText(context.getString(R.string.ac_rew));
            } else if (model.rewards_type.equalsIgnoreCase("2")) {
                holder.textView.setText(context.getString(R.string.auto_rew));
            } else if (model.rewards_type.equalsIgnoreCase("3")) {
                holder.textView.setText(context.getString(R.string.air_miles_r));
            } else if (model.rewards_type.equalsIgnoreCase("4")) {
                holder.textView.setText(context.getString(R.string.shop_green_r));
            } else if (model.rewards_type.equalsIgnoreCase("5")) {
                holder.textView.setText(context.getString(R.string.promo));
            }
        }
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

