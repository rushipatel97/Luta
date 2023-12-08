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
import com.luta.trees.activities.FlightSelectV1;
import com.luta.trees.models.FlightModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class AdapterFlight extends RecyclerView.Adapter<AdapterFlight.MyViewHolder> {

    private Context context;
    private final ArrayList<FlightModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView textView;
        private final TextView dateTextView;
        private final TextView departureAirportTextView;
        private final TextView arrivalAirportTextView;
        private final ImageView editImageView;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
            dateTextView = view.findViewById(R.id.dateTextView);
            editImageView = view.findViewById(R.id.editImageView);
            departureAirportTextView = view.findViewById(R.id.departureAirportTextView);
            arrivalAirportTextView = view.findViewById(R.id.arrivalAirportTextView);
        }
    }

    public AdapterFlight(Context context, ArrayList<FlightModel> models) {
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
        FlightModel model = models.get(position);

        String dateStr = toDate(model.creationTimestamp);
        if (isToday(dateStr)) {
            holder.editImageView.setVisibility(View.VISIBLE);
        } else {
            holder.editImageView.setVisibility(View.GONE);
        }

        holder.departureAirportTextView.setText(context.getResources().getString(R.string.str_departure) + model.departure_airport);
        holder.arrivalAirportTextView.setText(context.getResources().getString(R.string.str_arrival) + model.arrival_airport);

        holder.dateTextView.setText(toDate2(model.creationTimestamp));

        String mode = context.getResources().getString(R.string.one_way);
        if (model.travel_mode.equalsIgnoreCase("0")) {
            mode = context.getResources().getString(R.string.round_trip);
        }

        String emissions = round(Double.parseDouble(model.ghg_emission), 2) + context.getResources().getString(R.string.kg);

        if (model.flight_option.equalsIgnoreCase("0")) {
            holder.textView.setText(mode + ": " + context.getResources().getString(R.string.business) + "\n" + emissions);
        } else if (model.flight_option.equalsIgnoreCase("1")) {
            holder.textView.setText(mode + ": " + context.getResources().getString(R.string.firstclass) + "\n" + emissions);
        } else if (model.flight_option.equalsIgnoreCase("2")) {
            holder.textView.setText(mode + ": " + context.getResources().getString(R.string.economy) + "\n" + emissions);
        }

        holder.editImageView.setOnClickListener(view -> {
            Intent intent = new Intent(context, FlightSelectV1.class);
            intent.putExtra("model", model);
            intent.putExtra("inAppEdit", true);
            intent.putExtra("isEdit", true);
            ((Activity) context).startActivityForResult(intent, 121);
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

