package com.luta.trees.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.interfaces.PlanSelectionInterface;
import com.luta.trees.models.DonationsModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AdapterDonations extends RecyclerView.Adapter<AdapterDonations.MyViewHolder> {

    private final Context context;
    private final ArrayList<DonationsModel> donations;
    private int selectedIndex = -1;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView titleTextView;
        private final TextView descriptionTextView;
        private final TextView numberofTreesTextView;
        private final EditText quantityEditText;
        private final ImageView greenImageView;
        private final RadioButton radioButton;

        MyViewHolder(View view) {
            super(view);
            titleTextView = view.findViewById(R.id.titleTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            numberofTreesTextView = view.findViewById(R.id.numberofTreesTextView);
            quantityEditText = view.findViewById(R.id.quantityEditText);
            radioButton = view.findViewById(R.id.radioButton);
            greenImageView = view.findViewById(R.id.greenImageView);
        }
    }

    public AdapterDonations(Context context, ArrayList<DonationsModel> donations) {
        this.context = context;
        this.donations = donations;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_donations, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DonationsModel donationsModel = donations.get(position);

        holder.titleTextView.setText(donationsModel.title);
        holder.descriptionTextView.setText(donationsModel.description);
        if (donationsModel.number_of_trees.equalsIgnoreCase("1")) {
            holder.numberofTreesTextView.setText(context.getResources().getString(R.string.str_plant2) + donationsModel.number_of_trees + context.getResources().getString(R.string.str_tree_for) + String.format("%.0f", donationsModel.amount));
        } else {
            holder.numberofTreesTextView.setText(context.getResources().getString(R.string.str_plant2) + donationsModel.number_of_trees + context.getResources().getString(R.string.str_tree_for2) + String.format("%.0f", donationsModel.amount));
        }
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            String imageFrench = BuildConfig.FLAVOR.toLowerCase() + "_logoforfrench";
            int imageResourceId=Commons.getDrawableResourceId(imageFrench, context);
            holder.greenImageView.setImageDrawable(context.getResources().getDrawable(imageResourceId));
        }else {
            String image = BuildConfig.FLAVOR.toLowerCase() + "_logofirebase";
            int imageResourceId=Commons.getDrawableResourceId(image, context);
            holder.greenImageView.setImageDrawable(context.getResources().getDrawable(imageResourceId));
        }
        holder.quantityEditText.setText(donationsModel.quantity == 0 ? "1" : donationsModel.quantity + "");

        holder.itemView.setOnClickListener(v -> {
            Boolean isCheck = holder.radioButton.isChecked();
            PlanSelectionInterface planSelectionInterface = (PlanSelectionInterface) context;
            if (!isCheck) {
                if (selectedIndex > -1) {
                    notifyItemChanged(selectedIndex);
                }
                selectedIndex = holder.getAbsoluteAdapterPosition();
                int quantity = 1;

                donations.get(selectedIndex).quantity = quantity;
                planSelectionInterface.selectedPlanInfo(selectedIndex, donationsModel.id, quantity, donationsModel.number_of_trees, (quantity * donationsModel.amount));
                notifyItemChanged(selectedIndex);
            }
        });

        if (selectedIndex == holder.getAbsoluteAdapterPosition()) {
            holder.radioButton.setChecked(true);
        } else {
            holder.radioButton.setChecked(false);
        }

        holder.radioButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (buttonView.isPressed()) {
                if (selectedIndex > -1) {
                    notifyItemChanged(selectedIndex);
                }
                selectedIndex = -1;
                if (isChecked) {
                    selectedIndex = holder.getAbsoluteAdapterPosition();
                    int quantity = 1;
                    donations.get(selectedIndex).quantity = quantity;
                    PlanSelectionInterface planSelectionInterface = (PlanSelectionInterface) context;
                    planSelectionInterface.selectedPlanInfo(selectedIndex, donationsModel.id, quantity, donationsModel.number_of_trees, (quantity * donationsModel.amount));
                }
                notifyItemChanged(selectedIndex);
            }
        });
    }

    @Override
    public int getItemCount() {
        return donations.size();
    }
}

