package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.isToday;
import static com.luta.trees.utils.Commons.round;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.activities.FoodEatV1;
import com.luta.trees.models.FoodModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class AdapterFood extends RecyclerView.Adapter<AdapterFood.MyViewHolder> {

    private Context context;
    private final ArrayList<FoodModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView textView;
        private final TextView dateTextView;
        private final ImageView editImageView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
            dateTextView = view.findViewById(R.id.dateTextView);
            editImageView = view.findViewById(R.id.editImageView);
        }
    }

    public AdapterFood(Context context, ArrayList<FoodModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_food, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        FoodModel model = models.get(position);

        String dateStr = toDate(model.creationTimestamp);
        if (model.eat_meat.equalsIgnoreCase("1") && isToday(dateStr)) {
            holder.editImageView.setVisibility(View.VISIBLE);
        } else {
            holder.editImageView.setVisibility(View.GONE);
        }

        holder.dateTextView.setText(toDate2(model.creationTimestamp));

        double emission = round(model.ghg_emission, 2);

        if (model.eat_meat.equalsIgnoreCase("0")) {
            holder.textView.setText("Vegetarian: " + emission + "kgs");
        } else if (model.eat_meat.equalsIgnoreCase("1")) {
            holder.textView.setText("Non-Vegetarian: " + emission + "kgs");
        } else if (model.eat_meat.equalsIgnoreCase("2")) {
            holder.textView.setText("Vegan: " + emission + "kgs");
        } else {
            holder.textView.setText(emission + "kgs");
        }

        holder.editImageView.setOnClickListener(view -> {
            Intent intent = new Intent(context, FoodEatV1.class);
            intent.putExtra("model", model);
            intent.putExtra("isEdit", true);
            ((Activity)context).startActivityForResult(intent, 121);
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    private String toDate(long timestamp) {
        Date date = new Date(timestamp * 1000);
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }
    private String toDate2(long timestamp) {
        Date date = new Date(timestamp * 1000);
        return new SimpleDateFormat("dd MMM, yyyy").format(date);
    }
}

