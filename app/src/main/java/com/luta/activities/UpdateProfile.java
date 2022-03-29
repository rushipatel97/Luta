package com.luta.activities;

import static com.luta.utils.Commons.UserPutApi;
import static com.luta.utils.Commons.UsergetApi;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.BranchModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import in.galaxyofandroid.spinerdialog.SpinnerDialog;

public class UpdateProfile extends BaseActivity implements ResponseInterface {

    private EditText userNameEditText;
    private EditText postalCodeEditText;
    private EditText branchEditText;
    private ArrayList<BranchModel> branchModels = new ArrayList<>();
    private boolean isFirst;
    //private NDSpinner branchSpinner;
    private String provinceEditTextStr = "";
    private UserModel userModel;
    private SpinnerDialog spinnerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        userNameEditText = findViewById(R.id.userNameEditText);
        postalCodeEditText = findViewById(R.id.postalCodeEditText);
        branchEditText = findViewById(R.id.branchEditText);
        //branchSpinner = findViewById(R.id.branchSpinner);

        TextView updateButton = findViewById(R.id.updateButton);
        backIcon.setOnClickListener(view -> finish());

        //UserModel userModel = getIntent().getParcelableExtra("userModel");

        branchEditText.setOnClickListener(view -> spinnerDialog.showSpinerDialog());

        updateButton.setOnClickListener(view -> {
            String userNameString = userNameEditText.getText().toString().trim();
            String postalCodeString = postalCodeEditText.getText().toString().trim();
            provinceEditTextStr = branchEditText.getText().toString().trim();

            if (userNameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_un_t), false);
                return;
            }
            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_pc_t), false);
                return;
            }

            String branchCode = "";
            for (int i = 0; i < branchModels.size(); i++) {
                String concated = branchModels.get(i).name + " (" + branchModels.get(i).code + ")";
                if (concated.equalsIgnoreCase(provinceEditTextStr)) {
                    branchCode = branchModels.get(i).code;
                    break;
                }
            }
            userModel.postalcode = postalCodeEditText.getText().toString().trim();
            userModel.full_name = userNameEditText.getText().toString().trim();
            userModel.branch_code = branchCode;

            LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
            LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();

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

            if (userModel.postalcode == null || userModel.postalcode.equalsIgnoreCase("0")) {
                postalCodeEditText.setText("");
            } else {
                postalCodeEditText.setText(userModel.postalcode);
            }
        } else if (apiTag.equalsIgnoreCase(UserPutApi)) {
            showMessage(getString(R.string.updated_txt));
            finish();
        } else if (apiTag.equalsIgnoreCase("branches")) {
            branchModels = BranchModel.getBranches(jsonElement);

            ArrayList<String> branchNames = new ArrayList<>();
            for (int i = 0; i < branchModels.size(); i++) {
                branchNames.add(branchModels.get(i).name + " (" + branchModels.get(i).code + ")");
            }
            showSPinner();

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
}