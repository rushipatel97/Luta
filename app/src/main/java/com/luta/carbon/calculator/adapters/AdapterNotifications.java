package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.content.Intent;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.AnswersScreen;
import com.luta.carbon.calculator.activities.DailyGHGAutomated;
import com.luta.carbon.calculator.activities.FlightWeekV1;
import com.luta.carbon.calculator.activities.FoodEatV1;
import com.luta.carbon.calculator.activities.OtherUserProfileScreen;
import com.luta.carbon.calculator.models.NotificationsModel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class AdapterNotifications extends RecyclerView.Adapter<AdapterNotifications.MyViewHolder> {

    private Context context;
    private final ArrayList<NotificationsModel> models;
    public static final SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView textView;
        private final TextView timeStamp;

        MyViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.textView);
            timeStamp = view.findViewById(R.id.timeStamp);
        }
    }

    public AdapterNotifications(Context context, ArrayList<NotificationsModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_notification, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        NotificationsModel model = models.get(position);

        holder.itemView.setOnClickListener(view -> {
            if (model.notification_type.equalsIgnoreCase("9") ||
                    model.notification_type.equalsIgnoreCase("10") ||
                    model.notification_type.equalsIgnoreCase("11") ||
                    model.notification_type.equalsIgnoreCase("12")) {
                Intent intent = new Intent(context, AnswersScreen.class);
                intent.putExtra("isDynamicLink", true);
                intent.putExtra("questionId", model.fk_reference_id);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("13")) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("isDynamicLink", true);
                intent.putExtra("userId", model.fk_reference_id);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("17")) {
                Intent intent = new Intent(context, DailyGHGAutomated.class);
                intent.putExtra("pushNotification", true);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("19") || model.notification_type.equalsIgnoreCase("20")) {
                Intent intent = new Intent(context, FlightWeekV1.class);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("18") || model.notification_type.equalsIgnoreCase("21")) {
                Intent intent = new Intent(context, FoodEatV1.class);
                context.startActivity(intent);
            }
        });

        try {
            inputFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = inputFormat.parse(model.created);

            if (date != null) {
                CharSequence niceDateStr = DateUtils.getRelativeTimeSpanString(date.getTime(), Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
                holder.timeStamp.setText(niceDateStr.toString());
            }
        } catch (ParseException e) {
            holder.timeStamp.setText("");
            e.printStackTrace();
        }
        holder.textView.setText(model.push_message);
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

