package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.models.BranchModel;

import java.util.ArrayList;

public class AdapterBranches extends RecyclerView.Adapter<AdapterBranches.MyViewHolder> {

    private final Context context;
    private final ArrayList<BranchModel> models;
    private boolean isAddMedia;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView textView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterBranches(Context context, ArrayList<BranchModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_branches, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        BranchModel model = models.get(position);
        holder.textView.setText(model.name + " (" + model.code + ")");

        holder.textView.setOnClickListener(view -> {
            SelectBranch selectBranch = (SelectBranch) context;
            selectBranch.selectBranch(holder.textView.getText().toString());
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public interface SelectBranch {
        void selectBranch(String name);
    }
}

