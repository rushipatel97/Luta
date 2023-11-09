package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.AddUserInfoScreen;
import com.luta.trees.activities.DonationsScreen;
import com.luta.trees.interfaces.PlanSelectionInterface;
import com.luta.trees.models.CampaignModel;
import com.luta.trees.models.DonationsModel;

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
        private final RadioButton radioButton;

        MyViewHolder(View view) {
            super(view);
            titleTextView = view.findViewById(R.id.titleTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            numberofTreesTextView = view.findViewById(R.id.numberofTreesTextView);
            quantityEditText = view.findViewById(R.id.quantityEditText);
            radioButton = view.findViewById(R.id.radioButton);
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
            holder.numberofTreesTextView.setText("Plant " + donationsModel.number_of_trees + " tree for $" + String.format("%.0f", donationsModel.amount));
        } else {
            holder.numberofTreesTextView.setText("Plant " + donationsModel.number_of_trees + " trees for $" + String.format("%.0f", donationsModel.amount));
        }

        holder.quantityEditText.setText(donationsModel.quantity == 0 ? "1" : donationsModel.quantity + "");

        holder.itemView.setOnClickListener(v -> {
            Boolean isCheck = holder.radioButton.isChecked();
            PlanSelectionInterface planSelectionInterface = (PlanSelectionInterface) context;
            if (!isCheck) {
                //holder.radioButton.setChecked(true);
                selectedIndex = holder.getAbsoluteAdapterPosition();
                int quantity = 1;
               /* if (!holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("") && !holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("0")) {
                    quantity = Integer.parseInt(holder.quantityEditText.getText().toString().trim());
                } else {
                    ((DonationsScreen) context).showMessage("Please enter quantity");
                    return;
                }*/
                donations.get(selectedIndex).quantity = quantity;
                planSelectionInterface.selectedPlanInfo(selectedIndex, donationsModel.id, quantity, donationsModel.number_of_trees, (quantity * donationsModel.amount));
                notifyItemChanged(selectedIndex);
            } else {
               // holder.radioButton.setChecked(false);
                selectedIndex = -1;
                planSelectionInterface.selectedPlanInfo(selectedIndex, donationsModel.id, 0, donationsModel.number_of_trees, 0.0);
                notifyDataSetChanged();
            }
           /* if (selectedIndex == -1) {
                ((DonationsScreen) context).showMessage("Please select any one");
                return;
            }

            if (selectedIndex != holder.getAbsoluteAdapterPosition()) {
                ((DonationsScreen) context).showMessage("Please select this option to continue");
                return;
            }

            int quantity = 1;
            if (!holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("") && !holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("0")) {
                quantity = Integer.parseInt(holder.quantityEditText.getText().toString().trim());
            } else {
                ((DonationsScreen) context).showMessage("Please enter quantity");
                return;
            }

            Intent intent = new Intent(context, AddUserInfoScreen.class);
            intent.putExtra("id", donationsModel.id);
            intent.putExtra("quantity", quantity);
            intent.putExtra("number_of_trees", donationsModel.number_of_trees);
            intent.putExtra("amount", (quantity * donationsModel.amount));
            ((Activity) (context)).startActivityForResult(intent, 121);*/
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
                    /*if (!holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("") && !holder.quantityEditText.getText().toString().trim().equalsIgnoreCase("0")) {
                        quantity = Integer.parseInt(holder.quantityEditText.getText().toString().trim());
                    }*/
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

