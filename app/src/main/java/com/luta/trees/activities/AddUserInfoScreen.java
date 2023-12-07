package com.luta.trees.activities;

import android.app.Dialog;
import android.content.Intent;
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

        String fullNameStr = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        String emailStr = LutaPreferences.getInstance().getPref().getString(Commons.email, "");
        nameEditText.setText(fullNameStr);
        emailEditText.setText(emailStr);

        ArrayList<String> provinces = new ArrayList<>();
        provinces.add("Alberta");
        provinces.add("British Columbia");
        provinces.add("Manitoba");
        provinces.add("New Brunswick");
        provinces.add("Newfoundland and Labrador");
        provinces.add("Northwest Territories");
        provinces.add("Nova Scotia");
        provinces.add("Nunavut");
        provinces.add("Ontario");
        provinces.add("Prince Edward Island");
        provinces.add("Quebec");
        provinces.add("Saskatchewan");
        provinces.add("Yukon");

        stateEditText.setOnClickListener(view -> provinceSpinner.performClick());

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);
        isFromCarbonNeutral = getIntent().getBooleanExtra("isFromCarbonNeutral", false);
        isFromMyAction = getIntent().getBooleanExtra("isFromMyAction", false);

        amountForCarbonNeutral = getIntent().getDoubleExtra("amount", 0.0);
        no_off_trees = getIntent().getStringExtra("number_of_trees");

        if (isFromCarbonNeutral && !isFromMyAction) {
            showPlantInfoTextView1.setText("Congratulations for going carbon neutral by planting " + no_off_trees + " trees. Planting trees is one way to help compensate for carbon emissions that cannot be reduced. Your card will be charged for $" + (int) Math.round(amountForCarbonNeutral) + ".");
            showPlantInfoTextView2.setVisibility(View.GONE);
            showPlantInfoTextView3.setVisibility(View.GONE);
        } else {
            showPlantInfoTextView1.setText("Congratulations you are planting " + no_off_trees + " tree(s). Your card will be charged for $" + (int) Math.round(amountForCarbonNeutral) + ".");
            showPlantInfoTextView2.setVisibility(View.GONE);
            showPlantInfoTextView3.setVisibility(View.GONE);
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
                    showPlantInfoTextView1.setText("Congratulations for going carbon neutral by planting " + no_off_trees + " trees. Planting trees is one way to help compensate for carbon emissions that cannot be reduced. Your card will be charged for $" + Integer.parseInt(String.valueOf(amountForCarbonNeutral)));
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
            String countryEditTextStr = "Canada";
            String stateEditTextStr = stateEditText.getText().toString().trim();
            String cityEditTextStr = cityEditText.getText().toString().trim();
            String postalCodeEditTextStr = postalCodeEditText.getText().toString().trim();

            if (nameEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter name");
                return;
            }

            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter email address");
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
                showMessage("Please enter address");
                return;
            }

            /*if (countryEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter country");
                return;
            }*/

            if (cityEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter city");
                return;
            }

            if (stateEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please select state");
                return;
            }

            if (postalCodeEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter Zip Code/Postal Code");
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

        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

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