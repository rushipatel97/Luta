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
import com.luta.trees.models.SurveyHeatCoolModel;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;
import java.util.Arrays;

public class AdapterSurveyHeatCool extends RecyclerView.Adapter<AdapterSurveyHeatCool.MyViewHolder> {

    private Context context;
    private ArrayList<SurveyHeatCoolModel> models;
    private OnItemSelectedListener listener;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView queOneTitleTv;
        private TextView recomSelectionFirstTv;
        private TextView recomSelectionSecondTv;
        private TextView recomSelectionThirdTv;
        private TextView recomSelectionFourthTv;
        private TextView financeUpgradeTv;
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
        private NDSpinner financeUpgradeSpinner;
        private EditText itemEdtText;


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
            financeUpgradeSpinner = view.findViewById(R.id.financeUpgradeSpinner);
            financeUpgradeTv = view.findViewById(R.id.financeUpgradeTv);
            queFirstOption = view.findViewById(R.id.queFirstOption);
            queSecondOption = view.findViewById(R.id.queSecondOption);
            queThirdOption = view.findViewById(R.id.queThirdOption);
            queFourthOption = view.findViewById(R.id.queFourthOption);
            itemEdtText = view.findViewById(R.id.itemEdtText);
        }
    }

    public AdapterSurveyHeatCool(Context context, ArrayList<SurveyHeatCoolModel> models, OnItemSelectedListener listener) {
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
        SurveyHeatCoolModel model = models.get(position);
        holder.queOneTitleTv.setText(model.question_title);

        if (model.option_type.equalsIgnoreCase("0")) {
            holder.queOneOptionLayout.setVisibility(View.VISIBLE);

            holder.recomSelectionFirstTv.setVisibility(View.VISIBLE);
            holder.recomSelectionSecondTv.setVisibility(View.VISIBLE);
            holder.recomSelectionThirdTv.setVisibility(View.VISIBLE);
            holder.recomSelectionFourthTv.setVisibility(View.VISIBLE);

            holder.queFirstOption.setVisibility(View.VISIBLE);
            holder.queSecondOption.setVisibility(View.VISIBLE);
            holder.queThirdOption.setVisibility(View.VISIBLE);
            holder.queFourthOption.setVisibility(View.VISIBLE);

            holder.queSecondOptionSelectionLayout.setVisibility(View.GONE);
            holder.queThreeOptionSelectionLayout.setVisibility(View.GONE);

            if (model.option_1.isEmpty()) {
                holder.recomSelectionFirstTv.setVisibility(View.GONE);
                holder.queFirstOption.setVisibility(View.GONE);
            }
            if (model.option_2.isEmpty()) {
                holder.recomSelectionSecondTv.setVisibility(View.GONE);
                holder.queSecondOption.setVisibility(View.GONE);
            }
            if (model.option_3.isEmpty()) {
                holder.recomSelectionThirdTv.setVisibility(View.GONE);
                holder.queThirdOption.setVisibility(View.GONE);
            }
            if (model.option_4.isEmpty()) {
                holder.recomSelectionFourthTv.setVisibility(View.GONE);
                holder.queFourthOption.setVisibility(View.GONE);
            }

            if (model.userAnswers == null && holder.queFirstOption.getVisibility() == View.VISIBLE) {
                listener.onItemSelected(model.id, model.option_1);
            } else {
                if (model.userAnswers.user_submitted_answer.equals(model.option_1)) {
                    listener.onItemSelected(model.id, model.option_1);

                    selectOption(1, holder, context);
                } else if (model.userAnswers.user_submitted_answer.equals(model.option_2)) {
                    listener.onItemSelected(model.id, model.option_2);

                    selectOption(2, holder, context);
                } else if (model.userAnswers.user_submitted_answer.equals(model.option_3)) {
                    listener.onItemSelected(model.id, model.option_3);

                    selectOption(3, holder, context);
                } else if (model.userAnswers.user_submitted_answer.equals(model.option_4)) {
                    listener.onItemSelected(model.id, model.option_4);

                    selectOption(4, holder, context);
                }
            }

            holder.recomSelectionFirstTv.setText(model.option_1);
            holder.recomSelectionSecondTv.setText(model.option_2);
            holder.recomSelectionThirdTv.setText(model.option_3);
            holder.recomSelectionFourthTv.setText(model.option_4);

            holder.queFirstOption.setOnClickListener(v -> {
                listener.onItemSelected(model.id, model.option_1);

                selectOption(1, holder, context);
            });
            holder.queSecondOption.setOnClickListener(v -> {
                listener.onItemSelected(model.id, model.option_2);

                selectOption(2, holder, context);
            });
            holder.queThirdOption.setOnClickListener(v -> {
                listener.onItemSelected(model.id, model.option_3);

                selectOption(3, holder, context);
            });
            holder.queFourthOption.setOnClickListener(v -> {
                listener.onItemSelected(model.id, model.option_4);

                selectOption(4, holder, context);
            });

        } else if (model.option_type.equalsIgnoreCase("1")) {
            holder.queOneOptionLayout.setVisibility(View.GONE);
            holder.queThreeOptionSelectionLayout.setVisibility(View.GONE);
            holder.queSecondOptionSelectionLayout.setVisibility(View.VISIBLE);
            ArrayList<String> spinnerArrayList = new ArrayList<>(Arrays.asList(model.option_1.split(",")));

            ArrayAdapter<String> spinnerAdapter1 = new ArrayAdapter<>(context, R.layout.activity_spinner, spinnerArrayList);
            spinnerAdapter1.setDropDownViewResource(R.layout.activity_spinner);
            holder.financeUpgradeSpinner.setAdapter(spinnerAdapter1);

            holder.financeUpgradeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    listener.onItemSelected(model.id, spinnerArrayList.get(i));

                    holder.financeUpgradeTv.setText(spinnerArrayList.get(i));
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            if (model.userAnswers != null) {
                for (int i = 0; i <= spinnerArrayList.size(); i++) {
                    if (model.userAnswers.user_submitted_answer.equals(spinnerArrayList.get(i))) {
                        holder.financeUpgradeSpinner.setSelection(i);
                        break;
                    }
                }
            }

        } else if (model.option_type.equalsIgnoreCase("2")) {
            holder.queOneOptionLayout.setVisibility(View.GONE);
            holder.queThreeOptionSelectionLayout.setVisibility(View.VISIBLE);
            holder.queSecondOptionSelectionLayout.setVisibility(View.GONE);

            if (model.userAnswers != null && !model.userAnswers.user_submitted_answer.isEmpty()) {
                holder.itemEdtText.setText(model.userAnswers.user_submitted_answer);
                listener.onItemSelected(model.id, model.userAnswers.user_submitted_answer);
            } else {
                listener.onItemSelected(model.id, "");
            }

            holder.itemEdtText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    listener.onItemSelected(model.id, s.toString());
                }
            });
        }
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

