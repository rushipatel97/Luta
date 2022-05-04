package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.UserPutApi;
import static com.luta.carbon.calculator.utils.Commons.UsergetApi;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterBranches;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.BranchModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.util.ArrayList;

import in.galaxyofandroid.spinerdialog.SpinnerDialog;

public class UpdateProfile extends BaseActivity implements ResponseInterface, AdapterBranches.SelectBranch {

    private EditText userNameEditText;
    //private EditText postalCodeEditText;
    private EditText branchEditText;
    private ArrayList<BranchModel> branchModels = new ArrayList<>();
    private boolean isFirst;
    //private NDSpinner branchSpinner;
    private String provinceEditTextStr = "";
    private UserModel userModel;
    private SpinnerDialog spinnerDialog;
    private ArrayList<BranchModel> filterBranches;
    private Dialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        userNameEditText = findViewById(R.id.userNameEditText);
        //postalCodeEditText = findViewById(R.id.postalCodeEditText);
        branchEditText = findViewById(R.id.branchEditText);
        //branchSpinner = findViewById(R.id.branchSpinner);

        TextView updateButton = findViewById(R.id.updateButton);
        backIcon.setOnClickListener(view -> finish());

        //UserModel userModel = getIntent().getParcelableExtra("userModel");

        branchEditText.setOnClickListener(view -> showBranchSelection());

        updateButton.setOnClickListener(view -> {
            String userNameString = userNameEditText.getText().toString().trim();
            //String postalCodeString = postalCodeEditText.getText().toString().trim();
            provinceEditTextStr = branchEditText.getText().toString().trim();

            if (userNameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_un_t), false);
                return;
            }
           /* if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_pc_t), false);
                return;
            }*/

            String branchCode = "";
            for (int i = 0; i < branchModels.size(); i++) {
                String concated = branchModels.get(i).name + " (" + branchModels.get(i).code + ")";
                if (concated.equalsIgnoreCase(provinceEditTextStr)) {
                    branchCode = branchModels.get(i).code;
                    break;
                }
            }
            //userModel.postalcode = postalCodeEditText.getText().toString().trim();
            userModel.full_name = userNameEditText.getText().toString().trim();
            userModel.username = userNameEditText.getText().toString().trim();
            userModel.branch_code = branchCode;

            LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
            LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.full_name).apply();
            //LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();

            updateUser(this, userModel, UserPutApi);
        });

        backIcon.setOnClickListener(view -> finish());

        getBranches(this, "branches");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(UsergetApi)) {
            userModel = UserModel.getUserModel(jsonElement);

            userNameEditText.setText(userModel.username);
            if (userModel != null) {
                String branchCode = "";
                for (int i = 0; i < branchModels.size(); i++) {
                    if (userModel.branch_code.equalsIgnoreCase(branchModels.get(i).code)) {
                        branchCode = branchModels.get(i).name + " (" + branchModels.get(i).code + ")";
                        break;
                    }
                }

                branchEditText.setText(branchCode);
            } else {
                branchEditText.setText("");
            }

            /*if (userModel.postalcode == null || userModel.postalcode.equalsIgnoreCase("0")) {
                postalCodeEditText.setText("");
            } else {
                postalCodeEditText.setText(userModel.postalcode);
            }*/
        } else if (apiTag.equalsIgnoreCase(UserPutApi)) {
            showMessage(getString(R.string.updated_txt));
            finish();
        } else if (apiTag.equalsIgnoreCase("branches")) {
            branchModels = BranchModel.getBranches(jsonElement);

            ArrayList<String> branchNames = new ArrayList<>();
            for (int i = 0; i < branchModels.size(); i++) {
                branchNames.add(branchModels.get(i).name + " (" + branchModels.get(i).code + ")");
            }
            //showSPinner();

            /*isFirst = true;
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, branchNames);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            branchSpinner.setAdapter(spinnerAdapter);

            branchSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    branchEditText.setText(branchNames.get(i));
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });*/

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(UpdateProfile.this, userId, UsergetApi);
        }
    }

    private void showSPinner() {
        ArrayList<String> branchNames = new ArrayList<>();
        for (int i = 0; i < branchModels.size(); i++) {
            branchNames.add(branchModels.get(i).name + " (" + branchModels.get(i).code + ")");
        }

        //spinnerDialog = new SpinnerDialog(this, branchNames, "Select Branch", "Close");// With No Animation
        spinnerDialog = new SpinnerDialog(this, branchNames, "Select Branch"/*, R.style.DialogAnimations_SmileWindow*/, "");// With 	Animation

        spinnerDialog.setCancellable(true); // for cancellable
        spinnerDialog.setShowKeyboard(false);// for open keyboard by default

        spinnerDialog.bindOnSpinerListener((item, position) -> branchEditText.setText(branchNames.get(position)));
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
        branchEditText.setText(name);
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