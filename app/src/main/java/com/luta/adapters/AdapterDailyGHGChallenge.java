package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.luta.R;

public class AdapterDailyGHGChallenge extends RecyclerView.Adapter<AdapterDailyGHGChallenge.MyViewHolder> {

    private Context context;
    private final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private SwipeRevealLayout swipeRevealLayout;

        MyViewHolder(View view) {
            super(view);
            swipeRevealLayout = view.findViewById(R.id.swipeRevealLayout);
        }
    }

    public AdapterDailyGHGChallenge(Context context) {
        this.context = context;
        viewBinderHelper.setOpenOnlyOne(true);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_daily_ghg_coins, parent, false);
        return new MyViewHolder(itemView);

    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 10;
    }
}

