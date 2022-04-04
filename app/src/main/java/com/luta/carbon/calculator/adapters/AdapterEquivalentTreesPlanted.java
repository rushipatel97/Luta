package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.WebViewActivity;

import java.util.ArrayList;

public class AdapterEquivalentTreesPlanted extends RecyclerView.Adapter<AdapterEquivalentTreesPlanted.MyViewHolder> {

    private Context context;
    private ArrayList<Integer> strings;
    private ArrayList<String> stringsNames;
    private ArrayList<String> certificateUrls;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView twentyFiveText;
        private TextView textView;
        private TextView viewShareCertificate;

        MyViewHolder(View view) {
            super(view);
            twentyFiveText = view.findViewById(R.id.twentyFiveText);
            textView = view.findViewById(R.id.textView);
            viewShareCertificate = view.findViewById(R.id.viewShareCertificate);
        }
    }

    public AdapterEquivalentTreesPlanted(Context context, ArrayList<Integer> strings, ArrayList<String> stringsNames, ArrayList<String> certificateUrls) {
        this.context = context;
        this.strings = strings;
        this.stringsNames = stringsNames;
        this.certificateUrls = certificateUrls;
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

        if (stringsNames.get(position).equalsIgnoreCase(context.getString(R.string.trees_planted_luta))) {
            holder.viewShareCertificate.setVisibility(View.VISIBLE);
        } else {
            holder.viewShareCertificate.setVisibility(View.GONE);
        }

        holder.textView.setText(stringsNames.get(position));

        holder.viewShareCertificate.setOnClickListener(view -> {
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra("url", certificateUrls.get(position));
            intent.putExtra("webview", 22);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return strings.size();
    }
}

