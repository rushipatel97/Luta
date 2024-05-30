package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.airPostApi;
import static com.luta.trees.utils.Commons.furancePostApi;
import static com.luta.trees.utils.Commons.showSnackbar;
import static com.luta.trees.utils.Commons.signupApi;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterBranches;
import com.luta.trees.adapters.SlidingImage_Adapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.BranchModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import in.galaxyofandroid.spinerdialog.SpinnerDialog;
import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class SignUpScreen extends BaseActivity implements ResponseInterface, AdapterBranches.SelectBranch {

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
    private SpinnerDialog spinnerDialog;
    private ArrayList<BranchModel> branchModels = new ArrayList<>();
    private ArrayList<BranchModel> filterBranches;
    private Dialog dialog;
    private Boolean isShowPassword = false;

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
        //EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        EditText rbcemailEditText = findViewById(R.id.rbcemailEditText);
        //EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        ImageView backImageView = findViewById(R.id.backImageView);
        ImageView passwordToggleIV = findViewById(R.id.passwordToggleIV);
        provinceEditText = findViewById(R.id.provinceEditText);

        provinceEditText.setOnClickListener(view -> showBranchSelection());
        int appColor = getResources().getColor(R.color.appColor);
        String textDontHave = "<font color=#C3C3C3>" + getString(R.string.already_account)
                + "</font><font color=" + appColor + ">" + getString(R.string.login_now) + "</font>";
        dontHaveAnAccount.setText(Html.fromHtml(textDontHave));

        String termsAndCondi = "<font color=#C3C3C3>" + getString(R.string.agree_to_our)
                + "</font><font color=" + appColor + ">" + getString(R.string.t_c) + "</font>";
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
        passwordToggleIV.setOnClickListener(view -> {
            if (isShowPassword) {
                isShowPassword = false;
                passwordToggleIV.setImageDrawable(getResources().getDrawable(R.drawable.hide_password));
                passwordEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            } else {
                isShowPassword = true;
                passwordToggleIV.setImageDrawable(getResources().getDrawable(R.drawable.show_password));
                passwordEditText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
            passwordEditText.setSelection(passwordEditText.getText().length());
        });

        signUpButtonButton.setOnClickListener(view -> {

            String userNameStr = userNameEditText.getText().toString().trim();
            //String emailStr = emailEditText.getText().toString().trim();
            String rbcEmailStr = rbcemailEditText.getText().toString().trim();
            String passwordStr = passwordEditText.getText().toString().trim();
            //String provinceEditTextStr = provinceEditText.getText().toString().trim();
            //String postalStr = postalCodeEditText.getText().toString().trim();

            if (userNameStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_user_name), false);
                return;
            }

            /*if (provinceEditTextStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.select_branch_name), false);
                return;
            }*/

            if (rbcEmailStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_email_txt), false);
                return;
            }

            /*if (!Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                showSnackbar(SignUpScreen.this, getString(R.string.email_te), false);
                return;
            }*/

            if (passwordStr.equalsIgnoreCase("")) {
                showSnackbar(SignUpScreen.this, getString(R.string.enter_pw_t), false);
                return;
            }

            if (passwordStr.length() < 6) {
                showSnackbar(SignUpScreen.this, getString(R.string.password_validation2), false);
                return;
            }

            Pattern regex = Pattern.compile("[^a-z0-9 ]", Pattern.CASE_INSENSITIVE);
            Matcher matcher = regex.matcher(passwordStr);
            if (!matcher.find()) {
                showSnackbar(SignUpScreen.this, getString(R.string.password_validation), false);
                return;
            }

            int deepLinkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.deepLink, 0);

            String branchCode = "";
            /*for (int i = 0; i < branchModels.size(); i++) {
                String concated = branchModels.get(i).name + " (" + branchModels.get(i).code + ")";
                if (concated.equalsIgnoreCase(provinceEditTextStr)) {
                    branchCode = branchModels.get(i).code;
                    break;
                }
            }*/
            if(Commons.isEcoShiftEnable()){
                UserModel userModel = new UserModel();
                userModel.username = userNameStr;
                userModel.full_name = userNameStr;
                userModel.email_address = rbcEmailStr;
                userModel.password = String.valueOf(Math.random());
                userModel.refer_user_id = 0;
                userModel.is_verified = "1";

                signUpNewApiCall(this, userModel, "SignupApiCall");
            }else {
                UserModel userModel = new UserModel();
                userModel.username = userNameStr;
                userModel.full_name = userNameStr;
                userModel.profile_image = "";
                userModel.email_address = rbcEmailStr;
                userModel.rbc_email_address = rbcEmailStr;
                userModel.branch_code = branchCode;
                //userModel.postalcode = postalStr;
                userModel.password = passwordStr;
                userModel.city = "";
                userModel.province = "";
                userModel.refer_user_id = deepLinkUserId;
                signUpApiCall(this, userModel, signupApi);
            }

        });

        //getBranches(this, "branches");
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
                parseLoginSignup(this, jsonElement, false);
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

            // showSPinner();
        }else if(apiTag.equalsIgnoreCase("SignupApiCall")){
            parseLoginSignup(this, jsonElement, true);
        }
    }

    private void showSPinner() {
        ArrayList<String> branchNames = new ArrayList<>();
        for (int i = 0; i < branchModels.size(); i++) {
            branchNames.add(branchModels.get(i).name + " (" + branchModels.get(i).code + ")");
        }

        spinnerDialog = new SpinnerDialog(this, branchNames, getString(R.string.str_select_branch)/*, R.style.DialogAnimations_SmileWindow*/, "");// With 	Animation

        spinnerDialog.setCancellable(true); // for cancellable
        spinnerDialog.setShowKeyboard(false);// for open keyboard by default

        spinnerDialog.bindOnSpinerListener((item, position) -> provinceEditText.setText(branchNames.get(position)));
    }

    private void showBranchSelection() {
        dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_search_branch);

        RecyclerView recyclerView = dialog.findViewById(R.id.recyclerView);
        EditText searchEditText = dialog.findViewById(R.id.searchEditText);
        ImageView closeImageView = dialog.findViewById(R.id.closeImageView);

        closeImageView.setOnClickListener(view -> {
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        });

        filterBranches = new ArrayList<>(branchModels);

        AdapterBranches adapterBranches = new AdapterBranches(this, filterBranches);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterBranches);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                filterBranches.clear();
                filterBranches.addAll(getBranchesFromFilter(charSequence.toString()));
                adapterBranches.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    @Override
    public void selectBranch(String name) {
        provinceEditText.setText(name);
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    private ArrayList<BranchModel> getBranchesFromFilter(String text) {
        ArrayList<BranchModel> br = new ArrayList<>();
        for (int i = 0; i < branchModels.size(); i++) {
            if (branchModels.get(i).name.toLowerCase().contains(text.toLowerCase()) ||
                    branchModels.get(i).code.toLowerCase().contains(text.toLowerCase())) {
                br.add(branchModels.get(i));
            }
        }
        return br;
    }
}