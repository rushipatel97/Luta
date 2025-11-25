package com.luta.trees.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.BuyNowModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.FourDigitCardFormatWatcher;
import com.luta.trees.utils.LutaPreferences;

public class AddPaymentScreen extends BaseActivity implements ResponseInterface {

    private BuyNowModel buyNowModel;
    private Boolean isFromCarbonNeutral;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_info);

        ImageView backIcon = findViewById(R.id.backIcon);
        AppCompatButton saveCardTextView = findViewById(R.id.saveCardTextView);

        backIcon.setOnClickListener(v -> finish());

        EditText entercardHolderTextView = findViewById(R.id.entercardHolderTextView);
        EditText enterCardNumberTextView = findViewById(R.id.enterCardNumberTextView);
        EditText enterexpiryTextView = findViewById(R.id.enterexpiryTextView);
        EditText entercvvTextView = findViewById(R.id.entercvvTextView);
        TextView amountTextView = findViewById(R.id.amountTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                saveCardTextView.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        enterCardNumberTextView.addTextChangedListener(new FourDigitCardFormatWatcher());
        isFromCarbonNeutral = getIntent().getBooleanExtra("isFromCarbonNeutral", false);
        enterexpiryTextView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (editable.length() > 0 && (editable.length() % 3) == 0) {
                    final char c = editable.charAt(editable.length() - 1);
                    if ('/' == c) {
                        editable.delete(editable.length() - 1, editable.length());
                    }
                }
                if (editable.length() > 0 && (editable.length() % 3) == 0) {
                    char c = editable.charAt(editable.length() - 1);
                    if (Character.isDigit(c) && TextUtils.split(editable.toString(), String.valueOf("/")).length <= 2) {
                        editable.insert(editable.length() - 1, String.valueOf("/"));
                    }
                }
            }
        });

        buyNowModel = getIntent().getParcelableExtra("buyNowModel");

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            amountTextView.setText((int) Math.round(getIntent().getDoubleExtra("amount", 0.0)) + "$");
        } else {
            amountTextView.setText("$" + (int) Math.round(getIntent().getDoubleExtra("amount", 0.0)));
        }

        saveCardTextView.setOnClickListener(v -> {

            String entercardHolderTextViewStr = entercardHolderTextView.getText().toString().trim();
            String enterCardNumberTextViewStr = enterCardNumberTextView.getText().toString().trim();
            String enterexpiryTextViewStr = enterexpiryTextView.getText().toString().trim();
            String entercvvTextViewStr = entercvvTextView.getText().toString().trim();

            enterCardNumberTextViewStr = enterCardNumberTextViewStr.replaceAll(" ", "");

            if (enterCardNumberTextViewStr.equalsIgnoreCase("")) {
                Toast.makeText(this, getResources().getString(R.string.str_please_enter_card_number), Toast.LENGTH_SHORT).show();
                return;
            }
            if (enterexpiryTextViewStr.equalsIgnoreCase("") || enterexpiryTextViewStr.length() < 5) {
                Toast.makeText(this, getResources().getString(R.string.str_please_enter_expiry), Toast.LENGTH_SHORT).show();
                return;
            }
            if (entercvvTextViewStr.equalsIgnoreCase("")) {
                Toast.makeText(this, getResources().getString(R.string.str_please_enter_security_code), Toast.LENGTH_SHORT).show();
                return;
            }
            if (entercardHolderTextViewStr.equalsIgnoreCase("")) {
                Toast.makeText(this, getResources().getString(R.string.str_please_enter_card_holder_name), Toast.LENGTH_SHORT).show();
                return;
            }

            String month = enterexpiryTextViewStr.split("/")[0];

            if (month.equalsIgnoreCase("")) {
                month = "0";
            }

            buyNowModel.card_name = entercardHolderTextViewStr;
            buyNowModel.card_number = enterCardNumberTextViewStr;
            buyNowModel.card_exp_month = String.valueOf(Integer.parseInt(month));
            buyNowModel.card_exp_year = "20" + enterexpiryTextViewStr.split("/")[1];
            buyNowModel.card_cvv = entercvvTextViewStr;

            if (isFromCarbonNeutral) {
                Gson gson = new Gson();
                String json = gson.toJson(buyNowModel);
                Log.e("buyNowModel", ": " + json);
                buyNowForCarbonNeutral(this, buyNowModel, "buyNowForCarbonNeutral");
            } else {
                buyNow(this, buyNowModel, "buyNow");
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

                int quantity = buyNowModel.quantity * Integer.parseInt(number_of_trees);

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
                String number_of_trees = getIntent().getStringExtra("number_of_trees");
                showMessage(getResources().getString(R.string.str_thank_you_your_payment));
                setResult(RESULT_OK);
                Intent intent = new Intent(this, HomeScreen.class);
                intent.putExtra("isFromCarbonNeutralPayment", true);
                intent.putExtra("number_of_trees", number_of_trees);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            } else {
                showMessage(msg);
            }
        }
    }
}