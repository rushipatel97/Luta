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
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

public class UpdateProfile extends BaseActivity implements ResponseInterface {

    private EditText userNameEditText;
    private EditText postalCodeEditText;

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
        TextView updateButton = findViewById(R.id.updateButton);
        backIcon.setOnClickListener(view -> finish());

        String postalCode = LutaPreferences.getInstance().getPref().getString(Commons.postalCode, "");
        String userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");

        userNameEditText.setText(userName);

        if (postalCode == null || postalCode.equalsIgnoreCase("0")) {
            postalCodeEditText.setText("");
        } else {
            postalCodeEditText.setText(postalCode);
        }


        updateButton.setOnClickListener(view -> {
            String userNameString = userNameEditText.getText().toString().trim();
            String postalCodeString = postalCodeEditText.getText().toString().trim();

            if (userNameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_un_t), false);
                return;
            }
            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(UpdateProfile.this, getString(R.string.enter_pc_t), false);
                return;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(UpdateProfile.this, userId, UsergetApi);
        });

        backIcon.setOnClickListener(view -> finish());
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(UsergetApi)) {
            UserModel userModel = UserModel.getUserModel(jsonElement);

            if (userModel != null) {
                userModel.postalcode = postalCodeEditText.getText().toString().trim();
                userModel.full_name = userNameEditText.getText().toString().trim();

                LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();

                updateUser(this, userModel, UserPutApi);
            }
        } else if (apiTag.equalsIgnoreCase(UserPutApi)) {
            showMessage(getString(R.string.updated_txt));
            finish();
        }
    }
}