package com.luta.activities;

import static com.luta.utils.Commons.airPostApi;
import static com.luta.utils.Commons.furancePostApi;
import static com.luta.utils.Commons.showSnackbar;
import static com.luta.utils.Commons.signupApi;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.util.Patterns;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.BranchModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.luta.utils.NDSpinner;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class SignUpScreen extends BaseActivity implements ResponseInterface {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    private FurnaceAuditModel furnaceAuditModel;
    private AirConditionAuditModel airConditionAuditModel;
    private AutoMobileAuditModel autoMobileAuditModel;
    private boolean isFromReportAdd;
    private boolean isFuranceSignup;
    private boolean isAcAuditSignup;
    private boolean isAutomobileAuditSignup;
    private EditText provinceEditText;
    private NDSpinner provinceSpinner;
    private boolean isFirst;
    private ArrayList<BranchModel> branchModels = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_screen);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        setIds();
    }

    private void setIds() {

        TextView dontHaveAnAccount = findViewById(R.id.dontHaveAnAccount);
        TextView termsAndConditionsText = findViewById(R.id.termsAndConditionsText);
        AutoScrollViewPager viewPager = findViewById(R.id.topImageView);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator);
        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        EditText userNameEditText = findViewById(R.id.userNameEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        //EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        ImageView backImageView = findViewById(R.id.backImageView);
        provinceEditText = findViewById(R.id.provinceEditText);
        provinceSpinner = findViewById(R.id.provinceSpinner);

        provinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        String textDontHave = "<font color=#C3C3C3>" + getString(R.string.already_account)
                + "</font><font color=#0150A5>" + getString(R.string.login_now) + "</font>";
        dontHaveAnAccount.setText(Html.fromHtml(textDontHave));

        String termsAndCondi = "<font color=#C3C3C3>" + getString(R.string.agree_to_our)
                + "</font><font color=#0150A5>" + getString(R.string.t_c) + "</font>";
        termsAndConditionsText.setText(Html.fromHtml(termsAndCondi));

        backImageView.setOnClickListener(view -> onBackPressed());

        isFromReportAdd = getIntent().getBooleanExtra("isFromReportAdd", false);
        isFuranceSignup = getIntent().getBooleanExtra("isFuranceSignup", false);
        isAcAuditSignup = getIntent().getBooleanExtra("isAcAuditSignup", false);
        isAutomobileAuditSignup = getIntent().getBooleanExtra("isAutomobileAuditSignup", false);

        if (isFuranceSignup) {
            furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        } else if (isAcAuditSignup) {
            airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        } else if (isAutomobileAuditSignup) {
            autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        }

        if (isFromReportAdd) {
            dontHaveAnAccount.setVisibility(View.INVISIBLE);
        } else {
            dontHaveAnAccount.setVisibility(View.VISIBLE);
        }

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        ImagesArray.addAll(Arrays.asList(IMAGES));

        viewPager.setAdapter(new SlidingImage_Adapter(this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        dontHaveAnAccount.setOnClickListener(view -> {
            Intent intent = new Intent(this, LoginScreen.class);
            startActivity(intent);
        });

        termsAndConditionsText.setOnClickListener(view -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("webview", 2);
            startActivity(intent);
        });

        signUpButtonButton.setOnClickListener(view -> {

            String userNameStr = userNameEditText.getText().toString().trim();
            String emailStr = emailEditText.getText().toString().trim();
            String passwordStr = passwordEditText.getText().toString().trim();
            String provinceEditTextStr = provinceEditText.getText().toString().trim();
            //String postalStr = postalCodeEditText.getText().toString().trim();

            if (userNameStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_user_name), false);
                return;
            }

            if (provinceEditTextStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.select_branch_name), false);
                return;
            }

            if (emailStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_email_txt), false);
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                showSnackbar(SignUpScreen.this, getString(R.string.email_te), false);
                return;
            }

            if (passwordStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_pw_t), false);
                return;
            }

            if (passwordStr.length() < 6){
                showSnackbar(SignUpScreen.this, getString(R.string.password_validation2), false);
                return;
            }

            Pattern regex = Pattern.compile("[^a-z0-9 ]", Pattern.CASE_INSENSITIVE);
            Matcher matcher = regex.matcher(passwordStr);
            if(!matcher.find()) {
                showSnackbar(SignUpScreen.this, getString(R.string.password_validation), false);
                return;
            }

            /*if (postalStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, "Please enter postal code", false);
                return;
            }*/

            int deepLinkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.deepLink, 0);

            String branchCode = "";
            for (int i = 0; i < branchModels.size(); i++) {
                String concated = branchModels.get(i).name + " (" + branchModels.get(i).code + ")";
                if (concated.equalsIgnoreCase(provinceEditTextStr)) {
                    branchCode = branchModels.get(i).code;
                    break;
                }
            }

            UserModel userModel = new UserModel();
            userModel.username = userNameStr;
            userModel.full_name = userNameStr;
            userModel.profile_image = "";
            userModel.email_address = emailStr;
            userModel.branch_code = branchCode;
            //userModel.postalcode = postalStr;
            userModel.password = passwordStr;
            userModel.city = "";
            userModel.province = "";
            userModel.refer_user_id = deepLinkUserId;
            signUpApiCall(this, userModel, signupApi);
        });

        getBranches(this, "branches");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(signupApi)) {
            LutaPreferences.getInstance().getEditor().putInt(Commons.deepLink, 0).apply();
            if (isFromReportAdd) {
                boolean success = callWhenNotLoggedin(jsonElement);
                if (!success) {
                    return;
                }
                if (isAcAuditSignup) {
                    addAirConditionAudit(this, airConditionAuditModel, airPostApi);
                } else if (isAutomobileAuditSignup) {
                    addAutoMobileAudit(this, autoMobileAuditModel, Commons.postAutomobileAPi);
                } else if (isFuranceSignup) {
                    addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
                }
            } else {
                parseLoginSignup(jsonElement, false);
            }
        } else if (apiTag.equalsIgnoreCase(furancePostApi)) {
            showSnackbar(this, "Audit Submitted", true);
            this.furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);
            Intent intent = new Intent(this, EnergyReport.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("furnaceAuditModel", furnaceAuditModel);
            intent.putExtra("furanceshow", true);
            startActivity(intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(Commons.postAutomobileAPi)) {
            showSnackbar(this, "Audit Submitted", true);
            this.autoMobileAuditModel = AutoMobileAuditModel.autoMobileAuditModel(jsonElement);

            Intent intent = new Intent(this, EnergyReport.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
            intent.putExtra("showAuto", true);
            startActivity(intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(airPostApi)) {
            showSnackbar(this, "Audit Submitted", true);
            this.airConditionAuditModel = AirConditionAuditModel.airConditionAuditModel(jsonElement);

            Intent intent = new Intent(this, EnergyReport.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("airConditionAuditModel", airConditionAuditModel);
            intent.putExtra("acaudit", true);
            startActivity(intent);
            finish();
        } else if (apiTag.equalsIgnoreCase("branches")) {
            branchModels = BranchModel.getBranches(jsonElement);

            ArrayList<String> branchNames = new ArrayList<>();
            for (int i = 0; i < branchModels.size(); i++) {
                branchNames.add(branchModels.get(i).name + " (" + branchModels.get(i).code + ")");
            }

            isFirst = true;
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, branchNames);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            provinceSpinner.setAdapter(spinnerAdapter);

            provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    provinceEditText.setText(branchNames.get(i));
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
    }
}