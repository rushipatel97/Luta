package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.R.layout.activity_book_test_drive_address;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.PostalModel;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class BookTestDriveAddress extends BaseActivity implements ResponseInterface {

    private String carMake;
    private String carModel;
    String postalCodeString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(activity_book_test_drive_address);

        AutoMobileAuditModel automobileAudit = getIntent().getParcelableExtra("automobileAudit");

        if (automobileAudit != null) {

            /*if (automobileAudit.vincentric_ev_phev_car != null && automobileAudit.selected_car_id !=
                    automobileAudit.vincentric_ev_phev_car.id) {
                carMake = automobileAudit.vincentric_ev_phev_car.car_make;
                carModel = automobileAudit.vincentric_ev_phev_car.car_model;
            }else if (automobileAudit.vincentric_gasoline_car != null && automobileAudit.selected_car_id !=
                    automobileAudit.vincentric_gasoline_car.id){
                carMake = automobileAudit.vincentric_gasoline_car.car_make;
                carModel = automobileAudit.vincentric_gasoline_car.car_model;
            }*/

            carMake = automobileAudit.selected_car_make;
            carModel = automobileAudit.selected_car_model;

            if (carMake == null) {
                carMake = "";
            }

            if (carModel == null) {
                carModel = "";
            }
        }

        setId();
    }

    private void setId() {
        TextView nextButton = findViewById(R.id.nextButton);
        EditText postalEditText = findViewById(R.id.postalEditText);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {
            postalCodeString = postalEditText.getText().toString().trim();

            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDriveAddress.this, getString(R.string.postal_code_t), false);
                return;
            }
            checkPostalCode(this, postalCodeString, "postalCode");
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("postalCode")) {

            ArrayList<PostalModel> postalModels = PostalModel.getPostal(jsonElement);

            if (postalModels.size() > 0) {
                Intent intent = new Intent(BookTestDriveAddress.this, BookTestDrive.class);
                intent.putExtra("postalCodeString", postalCodeString);
                intent.putExtra("carMake", carMake);
                intent.putExtra("carModel", carModel);
                intent.putExtra("state", postalModels.get(0).state_name);
                startActivity(intent);
            } else {
                Commons.showSnackbar(this, getString(R.string.no_dealer), false);
            }
        }
    }
}