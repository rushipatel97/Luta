package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;

import java.util.ArrayList;

public class AdapterEquivalentTreesPlanted extends RecyclerView.Adapter<AdapterEquivalentTreesPlanted.MyViewHolder> {

    private Context context;
    private ArrayList<Integer> strings;
    private ArrayList<String> stringsNames;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView twentyFiveText;
        private TextView textView;

        MyViewHolder(View view) {
            super(view);
            twentyFiveText = view.findViewById(R.id.twentyFiveText);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterEquivalentTreesPlanted(Context context, ArrayList<Integer> strings, ArrayList<String> stringsNames) {
        this.context = context;
        this.strings = strings;
        this.stringsNames = stringsNames;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_tree_planted, parent, false);
        return new MyViewHolder(itemView);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        if (strings.get(position) > 1) {
            holder.twentyFiveText.setText(strings.get(position) + context.getString(R.string.trees) + " ");
        } else {
            holder.twentyFiveText.setText(strings.get(position) + context.getString(R.string.tree) + " ");
        }
        holder.textView.setText(stringsNames.get(position));
    }

    @Override
    public int getItemCount() {
        return strings.size();
    }
}

