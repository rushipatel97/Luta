package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.models.GetAllActivityAndGetEarningModel;

import java.util.ArrayList;

public class AdapterQAndA extends RecyclerView.Adapter<AdapterQAndA.MyViewHolder> {

    private Context context;

    static class MyViewHolder extends RecyclerView.ViewHolder {


        MyViewHolder(View view) {
            super(view);

        }
    }

    public AdapterQAndA(Context context) {
        this.context = context;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_q_and_a, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {


    }

    @Override
    public int getItemCount() {
        return 10;
    }
}

