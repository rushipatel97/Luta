package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.getStringSelectedAns;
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

    private final Context context;
    private final ArrayList<FoodModel> models;
    public String eat_beef_or_lamb;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView textView;
        private final TextView dateTextView;
        private final TextView selectedAnsTextView;
        private final TextView departureAirportTextView;
        private final TextView arrivalAirportTextView;
        private final ImageView editImageView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
            dateTextView = view.findViewById(R.id.dateTextView);
            editImageView = view.findViewById(R.id.editImageView);
            selectedAnsTextView = view.findViewById(R.id.selectedAnsTextView);
            departureAirportTextView = view.findViewById(R.id.departureAirportTextView);
            arrivalAirportTextView = view.findViewById(R.id.arrivalAirportTextView);

            departureAirportTextView.setVisibility(View.GONE);
            arrivalAirportTextView.setVisibility(View.GONE);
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

        /*String dateStr = toDate(model.creationTimestamp);
        if (model.eat_meat.equalsIgnoreCase("1") && isToday(dateStr)) {
            holder.editImageView.setVisibility(View.VISIBLE);
        } else {
            holder.editImageView.setVisibility(View.GONE);
        }*/

        Date newDate = new Date((model.creationTimestamp) - 604800); // 7 * 24 * 60 * 60 * 1000

        //if ((holder.getAbsoluteAdapterPosition() + 1) == models.size()) {
        if (holder.getAbsoluteAdapterPosition() == 0) {
            holder.dateTextView.setText(context.getResources().getString(R.string.str_this_week));
            holder.selectedAnsTextView.setVisibility(View.GONE);
            //holder.editImageView.setVisibility(View.GONE);
            // holder.selectedAnsTextView.setText(getStringSelectedAns(model.eat_meat, model.eat_beef_or_lamb));
        } else {
            holder.selectedAnsTextView.setVisibility(View.GONE);
            holder.dateTextView.setText(context.getResources().getString(R.string.str_from) + toDate2(newDate.getTime()) + " to " + toDate3(model.creationTimestamp));
        }

        double emission = round(model.ghg_emission, 2);

        //if ((holder.getAbsoluteAdapterPosition() + 1) == models.size()) {
        if (holder.getAbsoluteAdapterPosition() == 0) {
            if (model.eat_meat.equalsIgnoreCase("0") || model.eat_meat.equalsIgnoreCase("1")) {
                if (model.eat_beef_or_lamb.equalsIgnoreCase("0") || model.eat_beef_or_lamb.equalsIgnoreCase("1")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_regular_red_meat_eater2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("2")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_no_red_meat_diet_no_beef_lamb2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("3")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegetarian2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("4")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegan2) + emission + "kgs");
                }
            } else if (model.eat_meat.equalsIgnoreCase("2") || model.eat_meat.equalsIgnoreCase("3")) {
                if (model.eat_beef_or_lamb.equalsIgnoreCase("0")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegetarian2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("1")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegan2) + emission + "kgs");
                }
            } else {
                holder.textView.setText(emission + context.getResources().getString(R.string.str_kgs));
            }
        } else {
            if (model.eat_meat.equalsIgnoreCase("0") || model.eat_meat.equalsIgnoreCase("1")) {
                if (model.eat_beef_or_lamb.equalsIgnoreCase("0") || model.eat_beef_or_lamb.equalsIgnoreCase("1")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_regular_red_meat_eater2)+ emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("2")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_no_red_meat_diet_no_beef_lamb2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("3")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegetarian2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("4")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegan2) + emission + "kgs");
                }
            } else if (model.eat_meat.equalsIgnoreCase("2") || model.eat_meat.equalsIgnoreCase("3")) {
                if (model.eat_beef_or_lamb.equalsIgnoreCase("0")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegetarian2) + emission + "kgs");
                } else if (model.eat_beef_or_lamb.equalsIgnoreCase("1")) {
                    holder.textView.setText(context.getResources().getString(R.string.str_vegan2) + emission + "kgs");
                }
            } else {
                holder.textView.setText(emission + context.getResources().getString(R.string.str_kgs));
            }
            /*if (model.eat_meat.equalsIgnoreCase("0")) {
                holder.textView.setText("Regular Red Meat Eater: " + emission + "kgs");
            } else if (model.eat_meat.equalsIgnoreCase("1")) {
                holder.textView.setText("No Red Meat Diet (No beef, lamb): " + emission + "kgs");
            } else if (model.eat_meat.equalsIgnoreCase("2")) {
                holder.textView.setText("Vegetarian: " + emission + "kgs");
            } else if (model.eat_meat.equalsIgnoreCase("3")) {
                holder.textView.setText("Vegan: " + emission + "kgs");
            } else {
                holder.textView.setText(emission + "kgs");
            }*/
        }

        holder.editImageView.setOnClickListener(view -> {
            //if ((holder.getAbsoluteAdapterPosition() + 1) == models.size()) {
            if (holder.getAbsoluteAdapterPosition() == 0) {
                Intent intent = new Intent(context, FoodEatV1.class);
                intent.putExtra("isUpdateResponse", true);
                intent.putExtra("eat_beef_or_lamb", eat_beef_or_lamb);
                ((Activity) context).startActivityForResult(intent, 121);
            } else {
                Intent intent = new Intent(context, FoodEatV1.class);
                intent.putExtra("model", model);
                intent.putExtra("isEdit", true);
                ((Activity) context).startActivityForResult(intent, 121);
            }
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
        return new SimpleDateFormat("dd MMM").format(date);
    }
    private String toDate3(long timestamp) {
        Date date = new Date(timestamp * 1000);
        return new SimpleDateFormat("dd MMM, yyyy").format(date);
    }
}