package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.isLutaDemoEnable;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.BuyNowModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class AddUserInfoScreen extends BaseActivity implements ResponseInterface {
    private boolean isFirst = true;
    private boolean isFromCarbonNeutral = false;
    private boolean isFromMyAction = false;
    RelativeLayout showPlantInfoRelativeLayout;
    double amountForCarbonNeutral = 0.0;
    String no_off_trees;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        ImageView backIcon = findViewById(R.id.backIcon);
        AppCompatButton addAddress = findViewById(R.id.addAddress);

        backIcon.setOnClickListener(v -> finish());

        EditText nameEditText = findViewById(R.id.nameEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText phoneNumEditText = findViewById(R.id.phoneNumEditText);
        //EditText shippingNameEditText = findViewById(R.id.shippingNameEditText);
        EditText line1EditText = findViewById(R.id.line1EditText);
        //EditText line2EditText = findViewById(R.id.line2EditText);
        EditText countryEditText = findViewById(R.id.countryEditText);
        EditText stateEditText = findViewById(R.id.stateEditText);
        EditText cityEditText = findViewById(R.id.cityEditText);
        EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        NDSpinner provinceSpinner = findViewById(R.id.provinceSpinner);
        showPlantInfoRelativeLayout = findViewById(R.id.showPlantInfoRelativeLayout);
        TextView showPlantInfoTextView1 = findViewById(R.id.showPlantInfoTextView1);
        TextView showPlantInfoTextView3 = findViewById(R.id.showPlantInfoTextView3);
        TextView showPlantInfoTextView2 = findViewById(R.id.showPlantInfoTextView2);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                addAddress.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }

        String fullNameStr = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        String emailStr = LutaPreferences.getInstance().getPref().getString(Commons.email, "");
        nameEditText.setText(fullNameStr);
        emailEditText.setText(emailStr);

        ArrayList<String> provinces = new ArrayList<>();
        provinces.add(getString(R.string.str_alberta));
        provinces.add(getString(R.string.str_british_columbia));
        provinces.add(getString(R.string.str_manitoba));
        provinces.add(getString(R.string.str_new_brunswick));
        provinces.add(getString(R.string.str_newfoundland_and_labrador));
        provinces.add(getString(R.string.str_northwest_territories));
        provinces.add(getString(R.string.str_nova_scotia));
        provinces.add(getString(R.string.str_nunavut));
        provinces.add(getString(R.string.str_ontario));
        provinces.add(getString(R.string.str_prince_edward_island));
        provinces.add(getString(R.string.str_quebec));
        provinces.add(getString(R.string.str_saskatchewan));
        provinces.add(getString(R.string.str_yukon));

        stateEditText.setOnClickListener(view -> provinceSpinner.performClick());

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);
        isFromCarbonNeutral = getIntent().getBooleanExtra("isFromCarbonNeutral", false);
        isFromMyAction = getIntent().getBooleanExtra("isFromMyAction", false);

        amountForCarbonNeutral = getIntent().getDoubleExtra("amount", 0.0);
        no_off_trees = getIntent().getStringExtra("number_of_trees");

        showPlantInfoTextView2.setVisibility(View.GONE);
        showPlantInfoTextView3.setVisibility(View.GONE);

        if (Commons.isRogersEnable() || isLutaDemoEnable()) {
            if (isFromCarbonNeutral && !isFromMyAction) {
                if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting) + " " + no_off_trees + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for));
                } else {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting) + " " + no_off_trees + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for));
                }

            } else {
                if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_you_are_planting) + no_off_trees + getString(R.string.str_tree_s_your_card_will_be_charged_for));
                } else {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_you_are_planting) + no_off_trees + getString(R.string.str_tree_s_your_card_will_be_charged_for));
                }

            }
        } else {
            if (isFromCarbonNeutral && !isFromMyAction) {
                if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting) + " " + no_off_trees + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for) + (int) Math.round(amountForCarbonNeutral) + " $.");
                } else {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting) + " " + no_off_trees + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for) + (int) Math.round(amountForCarbonNeutral) + ".");
                }
            } else {
                if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_you_are_planting) + no_off_trees + getString(R.string.str_tree_s_your_card_will_be_charged_for) + (int) Math.round(amountForCarbonNeutral) + " $.");
                } else {
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_you_are_planting) + no_off_trees + getString(R.string.str_tree_s_your_card_will_be_charged_for) + (int) Math.round(amountForCarbonNeutral) + ".");
                }
            }
        }


        showPlantInfoTextView3.setOnClickListener(view -> {
            line1EditText.clearFocus();
            cityEditText.clearFocus();
            postalCodeEditText.clearFocus();
            final Dialog dialog = new Dialog(AddUserInfoScreen.this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.popup_select_qty_tree);
            ImageView closeImageView = dialog.findViewById(R.id.closeImageView);
            EditText treeQtyEditText = dialog.findViewById(R.id.treeQtyEditText);
            AppCompatButton submitQtyBtn = dialog.findViewById(R.id.submitQtyBtn);
            closeImageView.setOnClickListener(view1 -> {
                Commons.hideKeyboard(AddUserInfoScreen.this);
                dialog.dismiss();
            });
            submitQtyBtn.setOnClickListener(view1 -> {
                String noOfTrees = treeQtyEditText.getText().toString().trim();
                if (!noOfTrees.isEmpty()) {
                    no_off_trees = noOfTrees;
                    Double tempAmount = getIntent().getDoubleExtra("originalAmount", 0.0);
                    amountForCarbonNeutral = tempAmount * Double.valueOf(no_off_trees);
                    //showPlantInfoTextView1.setText("Congratulations for going carbon neutral by planting " + no_off_trees + " trees. Planting trees is one way to help compensate for carbon emissions that cannot be reduced. Your card will be charged for $" + Integer.parseInt(String.valueOf(amountForCarbonNeutral)));
                    showPlantInfoTextView1.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting) + no_off_trees + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for) + (int) Math.round(amountForCarbonNeutral) + ".");
                    setResult(RESULT_OK);
                    Commons.hideKeyboard(this);
                    dialog.dismiss();
                }
            });
            dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
            dialog.show();
        });
        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                stateEditText.setText(provinces.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        addAddress.setOnClickListener(v -> {

            String nameEditTextStr = nameEditText.getText().toString().trim();
            String emailEditTextStr = emailEditText.getText().toString().trim();
            //String phoneNumEditTextStr = phoneNumEditText.getText().toString().trim();
            // String shippingNameEditTextStr = shippingNameEditText.getText().toString().trim();
            String line1EditTextStr = line1EditText.getText().toString().trim();
            //String line2EditTextStr = line2EditText.getText().toString().trim();
            //String countryEditTextStr = countryEditText.getText().toString().trim();
            String countryEditTextStr = getString(R.string.str_canada);
            String stateEditTextStr = stateEditText.getText().toString().trim();
            String cityEditTextStr = cityEditText.getText().toString().trim();
            String postalCodeEditTextStr = postalCodeEditText.getText().toString().trim();

            if (nameEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_enter_name));
                return;
            }

            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_enter_email_address));
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailEditTextStr).matches()) {
                showMessage(getString(R.string.email_te));
                return;
            }

            /*if (phoneNumEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter phone number");
                return;
            }

            if (phoneNumEditTextStr.length() < 10) {
                showMessage("Please enter valid phone number");
                return;
            }*/

            /*if (shippingNameEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter shipping name");
                return;
            }*/

            if (line1EditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_enter_address));
                return;
            }

            /*if (countryEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter country");
                return;
            }*/

            if (cityEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_enter_city));
                return;
            }

            if (stateEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_select_state));
                return;
            }

            if (postalCodeEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.str_please_enter_zip_code_postal_code));
                return;
            }

            int id = getIntent().getIntExtra("id", 0);
            int quantity = getIntent().getIntExtra("quantity", 0);

            BuyNowModel buyNowModel = new BuyNowModel();
            buyNowModel.name = nameEditTextStr;
            buyNowModel.emailaddress = emailEditTextStr;
            buyNowModel.phonenumber = "";
            buyNowModel.billing_name = "";
            buyNowModel.billing_street = line1EditTextStr;
            buyNowModel.billing_apt = "";
            buyNowModel.billing_country = countryEditTextStr;
            buyNowModel.billing_state = stateEditTextStr;
            buyNowModel.billing_city = cityEditTextStr;
            buyNowModel.billing_postal_code = postalCodeEditTextStr;
            buyNowModel.quantity = quantity;
            buyNowModel.fk_donation_id = id;

            if (Commons.isRogersEnable() || isLutaDemoEnable()) {

                buyNowModel.card_name = "";
                buyNowModel.card_number = "";
                buyNowModel.card_exp_month = "";
                buyNowModel.card_exp_year = "";
                buyNowModel.card_cvv = "";

                if (isFromCarbonNeutral) {
                    buyNowModel.number_of_trees = Integer.parseInt(no_off_trees);
                    buyNowModel.amount = amountForCarbonNeutral;
                    buyNowForCarbonNeutral(this, buyNowModel, "buyNowForCarbonNeutral");
                } else {
                    buyNowModel.number_of_trees = 0;
                    buyNowModel.amount = 0.0;
                    buyNow(this, buyNowModel, "buyNow");
                }
            } else {
                if (isFromCarbonNeutral) {
                    buyNowModel.number_of_trees = Integer.parseInt(no_off_trees);
                    buyNowModel.amount = amountForCarbonNeutral;
                    Intent intent = new Intent(this, AddPaymentScreen.class);
                    intent.putExtra("buyNowModel", buyNowModel);
                    intent.putExtra("isFromCarbonNeutral", isFromCarbonNeutral);
                    intent.putExtra("amount", amountForCarbonNeutral);
                    intent.putExtra("number_of_trees", no_off_trees);
                    startActivityForResult(intent, 111);
                } else {
                    buyNowModel.number_of_trees = 0;
                    buyNowModel.amount = 0.0;
                    Intent intent = new Intent(this, AddPaymentScreen.class);
                    intent.putExtra("buyNowModel", buyNowModel);
                    intent.putExtra("amount", getIntent().getDoubleExtra("amount", 0.0));
                    intent.putExtra("number_of_trees", getIntent().getStringExtra("number_of_trees"));
                    startActivityForResult(intent, 111);
                }
            }


        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("buyNow")) {
            String msg = Commons.getJsonString(jsonElement.getAsJsonObject(), "msg");
            if (msg.equalsIgnoreCase("success") || msg.equalsIgnoreCase("succeed")) {
                showMessage(getResources().getString(R.string.str_thank_you_your_payment));
                setResult(RESULT_OK);

                String number_of_trees = getIntent().getStringExtra("number_of_trees");
                if (number_of_trees.equalsIgnoreCase("")) {
                    number_of_trees = "0";
                }

                Intent intent = new Intent(this, ThankYouScreen.class);
                intent.putExtra("isRedeemTrees", true);
                intent.putExtra("numberOfTrees", Integer.parseInt(number_of_trees));
                startActivity(intent);
                finish();
            } else {
                showMessage(msg);
            }
        } else if (apiTag.equalsIgnoreCase("buyNowForCarbonNeutral")) {
            String msg = Commons.getJsonString(jsonElement.getAsJsonObject(), "msg");
            if (msg.equalsIgnoreCase("success") || msg.equalsIgnoreCase("succeed")) {
                showMessage(getResources().getString(R.string.str_thank_you_your_payment));
                setResult(RESULT_OK);
                Intent intent = new Intent(this, HomeScreen.class);
                intent.putExtra("isFromCarbonNeutralPayment", true);
                intent.putExtra("number_of_trees", no_off_trees);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            } else {
                showMessage(msg);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 111 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}