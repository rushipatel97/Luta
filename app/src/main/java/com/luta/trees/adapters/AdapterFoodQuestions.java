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
import com.luta.trees.activities.FoodEatV1;
import com.luta.trees.models.BadgeModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterFoodQuestions extends RecyclerView.Adapter<AdapterFoodQuestions.MyViewHolder> {

    private final Context context;
    private final ArrayList<String> models;
    public int selectedIndex = -1;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView textView;
        private ImageView checkImageView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
            checkImageView = view.findViewById(R.id.checkImageView);
        }
    }

    public AdapterFoodQuestions(Context context, ArrayList<String> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_food_questions, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        String model = models.get(holder.getAbsoluteAdapterPosition());

        holder.textView.setText(model);

        if (selectedIndex == holder.getAbsoluteAdapterPosition()){
            holder.checkImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
        }else{
            holder.checkImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        }

        holder.itemView.setOnClickListener(v -> {
            selectedIndex = holder.getAbsoluteAdapterPosition();
            ((FoodEatV1)context).setFood(holder.getAbsoluteAdapterPosition());
            notifyDataSetChanged();
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

