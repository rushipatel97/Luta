package com.luta.trees.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.models.ElectrificationJourneyModel;
import com.luta.trees.models.SurveyHeatCoolModel;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;
import java.util.Arrays;

public class AdapterElectrificationJourney extends RecyclerView.Adapter<AdapterElectrificationJourney.MyViewHolder> {

    private Context context;
    private ArrayList<ElectrificationJourneyModel> models;
    private OnItemSelectedListener listener;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView queOneTitleTv;
        private TextView recomSelectionFirstTv;
        private TextView recomSelectionSecondTv;
        private TextView recomSelectionThirdTv;
        private TextView recomSelectionFourthTv;
        private LinearLayout queOneOptionLayout;
        private LinearLayout queFirstOption;
        private LinearLayout queSecondOption;
        private LinearLayout queThirdOption;
        private LinearLayout queFourthOption;
        private RelativeLayout queSecondOptionSelectionLayout;
        private RelativeLayout queThreeOptionSelectionLayout;
        private ImageView recomSelectionFirstIv;
        private ImageView recomSelectionSecondIv;
        private ImageView recomSelectionThirdIv;
        private ImageView recomSelectionFourthIv;


        MyViewHolder(View view) {
            super(view);
            queOneTitleTv = view.findViewById(R.id.queOneTitleTv);
            queOneOptionLayout = view.findViewById(R.id.queOneOptionLayout);
            recomSelectionFirstIv = view.findViewById(R.id.recomSelectionFirstIv);
            recomSelectionFirstTv = view.findViewById(R.id.recomSelectionFirstTv);
            recomSelectionSecondIv = view.findViewById(R.id.recomSelectionSecondIv);
            recomSelectionSecondTv = view.findViewById(R.id.recomSelectionSecondTv);
            recomSelectionThirdIv = view.findViewById(R.id.recomSelectionThirdIv);
            recomSelectionThirdTv = view.findViewById(R.id.recomSelectionThirdTv);
            recomSelectionFourthIv = view.findViewById(R.id.recomSelectionFourthIv);
            recomSelectionFourthTv = view.findViewById(R.id.recomSelectionFourthTv);
            queSecondOptionSelectionLayout = view.findViewById(R.id.queSecondOptionSelectionLayout);
            queThreeOptionSelectionLayout = view.findViewById(R.id.queThreeOptionSelectionLayout);
            queFirstOption = view.findViewById(R.id.queFirstOption);
            queSecondOption = view.findViewById(R.id.queSecondOption);
            queThirdOption = view.findViewById(R.id.queThirdOption);
            queFourthOption = view.findViewById(R.id.queFourthOption);
        }
    }

    public AdapterElectrificationJourney(Context context, ArrayList<ElectrificationJourneyModel> models, OnItemSelectedListener listener) {
        this.context = context;
        this.models = models;
        this.listener = listener;
    }

    public interface OnItemSelectedListener {
        void onItemSelected(int id, String selectedAnswerNumber);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_survey_heat_cool, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ElectrificationJourneyModel model = models.get(position);
        holder.queOneTitleTv.setText(model.title);
        holder.queSecondOptionSelectionLayout.setVisibility(View.GONE);
        holder.queThreeOptionSelectionLayout.setVisibility(View.GONE);

        holder.queOneOptionLayout.setVisibility(View.VISIBLE);

        holder.recomSelectionFirstTv.setVisibility(View.VISIBLE);
        holder.recomSelectionSecondTv.setVisibility(View.VISIBLE);
        holder.recomSelectionThirdTv.setVisibility(View.GONE);
        holder.recomSelectionFourthTv.setVisibility(View.GONE);

        holder.queFirstOption.setVisibility(View.VISIBLE);
        holder.queSecondOption.setVisibility(View.VISIBLE);
        holder.queThirdOption.setVisibility(View.GONE);
        holder.queFourthOption.setVisibility(View.GONE);

        holder.recomSelectionFirstIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        holder.recomSelectionSecondIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));

        holder.recomSelectionFirstIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));
        holder.recomSelectionSecondIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));

        holder.recomSelectionFirstTv.setTextColor(context.getResources().getColor(R.color.textGrey));
        holder.recomSelectionSecondTv.setTextColor(context.getResources().getColor(R.color.textGrey));

        holder.recomSelectionFirstTv.setText(context.getResources().getString(R.string.yes));
        holder.recomSelectionSecondTv.setText(context.getResources().getString(R.string.no));

        if (model.user_submitted_answer == 1) {
            listener.onItemSelected(model.id, "1");
            selectOption(1, holder, context);
        } else {
            listener.onItemSelected(model.id, "0");
            selectOption(2, holder, context);
        }


        holder.queFirstOption.setOnClickListener(v -> {
            listener.onItemSelected(model.id, "1");

            selectOption(1, holder, context);
        });
        holder.queSecondOption.setOnClickListener(v -> {
            listener.onItemSelected(model.id, "0");

            selectOption(2, holder, context);
        });


    }

    private void selectOption(int selectedOption, MyViewHolder holder, Context context) {
        // Reset all image views and text views to unselected state
        holder.recomSelectionFirstIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        holder.recomSelectionSecondIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        holder.recomSelectionThirdIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));
        holder.recomSelectionFourthIv.setImageDrawable(context.getResources().getDrawable(R.drawable.unselected_radio_button));

        holder.recomSelectionFirstIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));
        holder.recomSelectionSecondIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));
        holder.recomSelectionThirdIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));
        holder.recomSelectionFourthIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey4)));

        holder.recomSelectionFirstTv.setTextColor(context.getResources().getColor(R.color.textGrey));
        holder.recomSelectionSecondTv.setTextColor(context.getResources().getColor(R.color.textGrey));
        holder.recomSelectionThirdTv.setTextColor(context.getResources().getColor(R.color.textGrey));
        holder.recomSelectionFourthTv.setTextColor(context.getResources().getColor(R.color.textGrey));

        // Set the selected option's image view and text view to selected state
        switch (selectedOption) {
            case 1:
                holder.recomSelectionFirstIv.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
                holder.recomSelectionFirstIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                holder.recomSelectionFirstTv.setTextColor(context.getResources().getColor(R.color.appColor));
                break;
            case 2:
                holder.recomSelectionSecondIv.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
                holder.recomSelectionSecondIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                holder.recomSelectionSecondTv.setTextColor(context.getResources().getColor(R.color.appColor));
                break;
            case 3:
                holder.recomSelectionThirdIv.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
                holder.recomSelectionThirdIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                holder.recomSelectionThirdTv.setTextColor(context.getResources().getColor(R.color.appColor));
                break;
            case 4:
                holder.recomSelectionFourthIv.setImageDrawable(context.getResources().getDrawable(R.drawable.selected_radio_button));
                holder.recomSelectionFourthIv.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                holder.recomSelectionFourthTv.setTextColor(context.getResources().getColor(R.color.appColor));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

