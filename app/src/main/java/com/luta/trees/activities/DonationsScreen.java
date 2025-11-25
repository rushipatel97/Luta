package com.luta.trees.activities;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterDonations;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.PlanSelectionInterface;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.DonationsModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class DonationsScreen extends BaseActivity implements ResponseInterface, PlanSelectionInterface {

    private RecyclerView recyclerView;
    private TextView buyNowTextView;
    int treeToCarbonNeutral = 1;
    int id, quantity;
    String number_of_trees;
    Double amount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donations);

        ImageView backIcon = findViewById(R.id.backIcon);
        buyNowTextView = findViewById(R.id.buyNowTextView);
        backIcon.setOnClickListener(view -> finish());
        treeToCarbonNeutral = getIntent().getIntExtra("treeToCarbonNeutral", 1);
        recyclerView = findViewById(R.id.recyclerView);
        buyNowTextView.setOnClickListener(view -> {
            if (buyNowTextView.getText().toString().equals(getResources().getString(R.string.str_buy_now))) {
                openEnterQuantityDialog();
            }

        });
    }

    private void openEnterQuantityDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_enter_qty_buy_now);
        ImageView closeImageView = dialog.findViewById(R.id.closeImageView);
        EditText enterQtyEditText = dialog.findViewById(R.id.enterQtyEditText);
        TextView pricePerQtyTextView = dialog.findViewById(R.id.pricePerQtyTextView);
        TextView totalPriceTextView = dialog.findViewById(R.id.totalPriceTextView);
        TextView numberOfTreesTextView = dialog.findViewById(R.id.numberOfTreesTextView);
        TextView totalNumberOfTreesTextView = dialog.findViewById(R.id.totalNumberOfTreesTextView);
        AppCompatButton nextQtyBtn = dialog.findViewById(R.id.nextQtyBtn);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextQtyBtn.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        closeImageView.setOnClickListener(view1 -> {
            Commons.hideKeyboard(this);
            dialog.dismiss();
        });

        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        String amountStr = decimalFormat.format(amount / Integer.parseInt(number_of_trees));

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            pricePerQtyTextView.setText(amountStr + "$");
        } else {
            pricePerQtyTextView.setText("$" + amountStr);
        }

        numberOfTreesTextView.setText(number_of_trees);
        enterQtyEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // This method is not used in this example.
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // This method is not used in this example.
            }

            @Override
            public void afterTextChanged(Editable s) {
                String inputText = s.toString();
                if (!inputText.isEmpty()) {
                    quantity = Integer.parseInt(inputText);
                    double totalAmount = quantity * amount;

                    String totalAmountStr = decimalFormat.format(totalAmount);
                    String totalStr = decimalFormat.format(quantity * Integer.parseInt(number_of_trees));

                    if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                        totalPriceTextView.setText(totalAmountStr + "$");
                    } else {
                        totalPriceTextView.setText("$" + totalAmountStr);
                    }
                    totalNumberOfTreesTextView.setText("" + totalStr);
                }
            }
        });
        enterQtyEditText.setText("1");
        nextQtyBtn.setOnClickListener(view1 -> {
            if (!enterQtyEditText.getText().toString().trim().isEmpty()) {
                String totalNOfTrees = String.valueOf(Integer.parseInt(number_of_trees) * quantity);
                Intent intent = new Intent(this, AddUserInfoScreen.class);
                intent.putExtra("id", id);
                intent.putExtra("quantity", quantity);
                intent.putExtra("number_of_trees", totalNOfTrees);
                intent.putExtra("amount", (quantity * amount));
                startActivityForResult(intent, 121);
                Commons.hideKeyboard(this);
                dialog.dismiss();
            }

        });
        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getAllDonationOptions")) {

            ArrayList<DonationsModel> donations = DonationsModel.getDonations(jsonElement);
            for (DonationsModel donation : donations) {
                if (donation.quantity == 0) {
                    donation.quantity = treeToCarbonNeutral;
                }
            }
            AdapterDonations adapterCampaign = new AdapterDonations(this, donations);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterCampaign);
            buyNowTextView.setText(getResources().getString(R.string.str_select_option));
            buyNowTextView.setBackgroundTintList(getResources().getColorStateList(R.color.grey));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getAllDonationOptions(this, "getAllDonationOptions");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }

    @Override
    public void selectedPlanInfo(int selectedIndex, int id, int quantity, String number_of_trees, Double amount) {
        if (selectedIndex == -1) {
            buyNowTextView.setText(getResources().getString(R.string.str_select_option));
            buyNowTextView.setBackgroundTintList(getResources().getColorStateList(R.color.grey));
        } else {
            buyNowTextView.setText(getResources().getString(R.string.str_buy_now));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    buyNowTextView.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                }
            }
            //buyNowTextView.setBackgroundTintList(getResources().getColorStateList(R.color.appColor));
            this.id = id;
            this.quantity = quantity;
            this.number_of_trees = number_of_trees;
            this.amount = amount;
        }

    }
}