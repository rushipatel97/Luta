package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.activities.AnswersScreen;
import com.luta.trees.activities.CampaignsScreen;
import com.luta.trees.activities.ContestsScreen;
import com.luta.trees.activities.DailyGHGAutomated;
import com.luta.trees.activities.FlightWeekV1;
import com.luta.trees.activities.FoodEatV1;
import com.luta.trees.activities.ImpactMyActionsScreen;
import com.luta.trees.activities.LeaderboardV1;
import com.luta.trees.activities.NotificationScreen;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.activities.RBCHomeScreen;
import com.luta.trees.activities.ResourcesHeatCoolActivity1;
import com.luta.trees.models.NotificationsModel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class AdapterNotifications extends RecyclerView.Adapter<AdapterNotifications.MyViewHolder> {

    private Context context;
    private final ArrayList<NotificationsModel> models;
    public static final SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);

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
            } else if (model.notification_type.equalsIgnoreCase("29")) {
                Intent intent = new Intent(context, CampaignsScreen.class);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("17")) {
                Intent intent = new Intent(context, DailyGHGAutomated.class);
                intent.putExtra("pushNotification", true);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("23")) {
                Intent intent = new Intent(context, ImpactMyActionsScreen.class);
                intent.putExtra("yeartodateModel", ((NotificationScreen) context).yeartodateModel);
                intent.putExtra("furnaceAuditModel", ((NotificationScreen) context).furnaceAuditModel);
                intent.putExtra("airConditionAuditModel", ((NotificationScreen) context).airConditionAuditModel);
                intent.putExtra("netImpact", ((NotificationScreen) context).netImpact);
                intent.putExtra("userModel", ((NotificationScreen) context).userModel);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("19") || model.notification_type.equalsIgnoreCase("20")) {
                Intent intent = new Intent(context, FlightWeekV1.class);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("18") || model.notification_type.equalsIgnoreCase("21")) {
                Intent intent = new Intent(context, FoodEatV1.class);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("27") || model.notification_type.equalsIgnoreCase("28")) {
                Intent intent = new Intent(context, ContestsScreen.class);
                context.startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("25")) {
                ((Activity) context).setResult(Activity.RESULT_OK);
                ((Activity) context).finish();
            } else if (model.notification_type.equalsIgnoreCase("26")) {
                Intent intent = new Intent();
                intent.putExtra("checkImpact", true);
                ((Activity) context).setResult(Activity.RESULT_OK, intent);
                ((Activity) context).finish();
            } else if (model.notification_type.equalsIgnoreCase("30")) {
                Intent intent = new Intent(context, LeaderboardV1.class);
                intent.putExtra("groupId", model.fk_reference_id);
                intent.putExtra("isNotification", true);
                ((Activity) context).startActivity(intent);
            } else if (model.notification_type.equalsIgnoreCase("34")) {
                Intent intent = new Intent(context, ResourcesHeatCoolActivity1.class);
                intent.putExtra("isFromResources", false);
                ((Activity) context).startActivity(intent);
            }
        });

        try {
            inputFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = inputFormat.parse(model.created);
            SimpleDateFormat fullDateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                if (date != null) {
                    long now = Calendar.getInstance().getTimeInMillis();
                    long difference = now - date.getTime();

                    String niceDateStr;

                    // If the event is less than 7 days old, show relative time
                    if (difference < 7 * DateUtils.DAY_IN_MILLIS) {
                        long minutes = difference / DateUtils.MINUTE_IN_MILLIS;
                        if (minutes < 60) {
                            niceDateStr = minutes + (minutes == 1 ? " minute ago" : " minutes ago");
                        } else if (minutes < 1440) { // Less than a day
                            long hours = minutes / 60;
                            niceDateStr = hours + (hours == 1 ? " hour ago" : " hours ago");
                        } else {
                            long days = minutes / 1440;
                            niceDateStr = days + (days == 1 ? " day ago" : " days ago");
                        }
                    } else {
                        // If the event is older than 7 days, show the full date in "dd MMM yyyy" format
                        niceDateStr = fullDateFormat.format(date);
                    }

                    holder.timeStamp.setText(niceDateStr);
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

