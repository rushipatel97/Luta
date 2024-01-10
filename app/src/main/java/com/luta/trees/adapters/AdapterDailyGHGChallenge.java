package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.getSelectedDays;
import static com.luta.trees.utils.Commons.round;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.models.DailyEngagementModel;

import java.util.ArrayList;

public class AdapterDailyGHGChallenge extends RecyclerView.Adapter<AdapterDailyGHGChallenge.MyViewHolder> {

    private Context context;
    private ArrayList<DailyEngagementModel> dailyEngagementModels;
    //private final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    public boolean isOnBoarding;
    public boolean isOnBoardingEdit;
    public boolean isToday;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        //private SwipeRevealLayout swipeRevealLayout;
        //private TextView deleteButton;
        //private TextView editButton;
        private final TextView gHGAmountTextView;
        private final TextView travelledKmText;
        private final TextView daysTextView;
        private final TextView typeOfTransportText;
        private final TextView textView;
        private final TextView ghglabelTextView;
        private final ImageView imageView;
        private final ImageView moreImageView;
        private final ImageView editImageView;

        MyViewHolder(View view) {
            super(view);
            /*swipeRevealLayout = view.findViewById(R.id.swipeRevealLayout);
            deleteButton = view.findViewById(R.id.deleteButton);
            editButton = view.findViewById(R.id.editButton);*/
            gHGAmountTextView = view.findViewById(R.id.gHGAmountTextView);
            travelledKmText = view.findViewById(R.id.travelledKmText);
            typeOfTransportText = view.findViewById(R.id.typeOfTransportText);
            ghglabelTextView = view.findViewById(R.id.ghglabelTextView);
            imageView = view.findViewById(R.id.imageView);
            moreImageView = view.findViewById(R.id.moreImageView);
            editImageView = view.findViewById(R.id.editImageView);
            daysTextView = view.findViewById(R.id.daysTextView);
            textView = view.findViewById(R.id.textView);
        }
    }

    public AdapterDailyGHGChallenge(Context context, ArrayList<DailyEngagementModel> dailyEngagementModels, boolean isToday) {
        this.context = context;
        this.dailyEngagementModels = dailyEngagementModels;
        this.isToday = isToday;
        //viewBinderHelper.setOpenOnlyOne(true);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_daily_ghg_coins, parent, false);
        return new MyViewHolder(itemView);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DailyEngagementModel dailyEngagementModel = dailyEngagementModels.get(position);

        /*viewBinderHelper.bind(holder.swipeRevealLayout, String.valueOf(dailyEngagementModel.id));

        if ((dailyEngagementModel.creationTimestamp * 1000) > (Calendar.getInstance().getTimeInMillis() - (24 * 60 * 60 * 1000))) {
            viewBinderHelper.unlockSwipe(String.valueOf(dailyEngagementModel.id));
        } else {
            viewBinderHelper.lockSwipe(String.valueOf(dailyEngagementModel.id));
        }*/

        //holder.editButton.setVisibility(View.VISIBLE);

        if (dailyEngagementModel.travel_type.equalsIgnoreCase("0")) {
            holder.textView.setText(context.getResources().getString(R.string.str_personal));
        } else {
            holder.textView.setText(context.getResources().getString(R.string.str_work));
        }

        if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("0")) {
            holder.typeOfTransportText.setText(context.getString(R.string.my_car_text));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.car));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("1")) {
            holder.typeOfTransportText.setText(context.getString(R.string.public_tran_text));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.publictransport));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("2")) {
            holder.typeOfTransportText.setText(context.getString(R.string.car_pool_t));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.carpool));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("3")) {
            holder.typeOfTransportText.setText(context.getString(R.string.motor_bike_t));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.motorbike));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("4")) {
            holder.typeOfTransportText.setText(context.getString(R.string.bike_text));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.bike));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("5")) {
            holder.typeOfTransportText.setText(context.getString(R.string.walking_text));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.walk));
        } else if (dailyEngagementModel.mode_of_transportation.equalsIgnoreCase("6")) {
            holder.typeOfTransportText.setText(context.getString(R.string.flight));
            holder.imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.planev1));
        }

        if (isOnBoardingEdit || isOnBoarding) {
            holder.daysTextView.setVisibility(View.VISIBLE);
        } else {
            holder.daysTextView.setVisibility(View.GONE);
        }

        holder.daysTextView.setText(getSelectedDays(dailyEngagementModel));

        holder.travelledKmText.setText(round(Double.parseDouble(dailyEngagementModel.travel_kilometers), 2) + context.getString(R.string.kms));

        if (dailyEngagementModel.ghg_emission == null || dailyEngagementModel.ghg_emission.equalsIgnoreCase("")) {
            holder.gHGAmountTextView.setVisibility(View.INVISIBLE);
            holder.ghglabelTextView.setVisibility(View.INVISIBLE);
        } else {
            holder.ghglabelTextView.setVisibility(View.VISIBLE);
            holder.gHGAmountTextView.setVisibility(View.VISIBLE);
            holder.gHGAmountTextView.setText(round(Double.parseDouble(dailyEngagementModel.ghg_emission), 2) + context.getString(R.string.gm));
        }

        /*holder.editButton.setOnClickListener(view -> {
            if (isOnBoarding) {
                EditDailyEntryLocal editDailyEntryLocal = (EditDailyEntryLocal) context;
                editDailyEntryLocal.editLocal(position);
            }else{
                EditDailyEntry editDailyEntryLocal = (EditDailyEntry) context;
                editDailyEntryLocal.editDaily(dailyEngagementModel);
            }
        });

        holder.deleteButton.setOnClickListener(view -> {
            showAlert(dailyEngagementModel, position);
        });*/

        if (isToday) {
            holder.moreImageView.setVisibility(View.VISIBLE);
        } else {
            holder.moreImageView.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(view -> {
            if (isToday || isOnBoarding) {
                showAlertForactions(dailyEngagementModel, position);
            }
        });

        if (isOnBoardingEdit || isOnBoarding) {
            holder.editImageView.setVisibility(View.VISIBLE);
        } else {
            holder.editImageView.setVisibility(View.GONE);
        }

        holder.editImageView.setOnClickListener(view -> {
            showAlertForactions(dailyEngagementModel, position);
        });
    }

    @Override
    public int getItemCount() {
        return dailyEngagementModels.size();
    }

    public interface DeleteDailyEntry {
        void delete(DailyEngagementModel dailyEngagementModel);
    }

    public interface DeleteDailyEntryLocal {
        void deleteLocal(int position);
    }

    public interface EditDailyEntryLocal {
        void editLocal(int position);
    }

    public interface EditDailyEntry {
        void editDaily(DailyEngagementModel dailyEngagementModel);
    }

    private void showAlert(DailyEngagementModel redemOptionModel, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(context.getString(R.string.delete_entry_text))
                .setCancelable(false)
                .setPositiveButton(context.getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    if (!isOnBoarding) {
                        DeleteDailyEntry redeemCoins = (DeleteDailyEntry) context;
                        redeemCoins.delete(redemOptionModel);
                    } else {
                        DeleteDailyEntryLocal deleteLocal = (DeleteDailyEntryLocal) context;
                        deleteLocal.deleteLocal(position);
                    }
                })
                .setNegativeButton(context.getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void showAlertForactions(DailyEngagementModel dailyEngagementModel, int position) {
        String[] actions = {context.getResources().getString(R.string.str_edit), context.getResources().getString(R.string.delete), context.getResources().getString(R.string.cancel)};

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setItems(actions, (dialog, which) -> {
            dialog.dismiss();

            if (which == 0) {
                if (isOnBoarding || isOnBoardingEdit) {
                    EditDailyEntryLocal editDailyEntryLocal = (EditDailyEntryLocal) context;
                    editDailyEntryLocal.editLocal(position);
                } else {
                    EditDailyEntry editDailyEntryLocal = (EditDailyEntry) context;
                    editDailyEntryLocal.editDaily(dailyEngagementModel);
                }
            } else if (which == 1) {
                showAlert(dailyEngagementModel, position);
            }
        });
        builder.show();
    }
}

