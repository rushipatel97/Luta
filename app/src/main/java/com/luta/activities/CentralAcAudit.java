package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import static com.luta.utils.Commons.airPostApi;
import static com.luta.utils.Commons.airconditionPutApi;
import static com.luta.utils.Commons.userId;

public class CentralAcAudit extends BaseActivity implements ResponseInterface {

    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;
    private int furanceAge = 0;
    private String stateName;
    private String cityName;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_central_ac_audit);

        stateName = getIntent().getStringExtra("stateName");
        cityName = getIntent().getStringExtra("cityName");

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);

        setIds();
    }

    private void setIds() {
        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        fifteenPlusText = findViewById(R.id.fifteenPlusText);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {

            AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();

            if (this.airConditionAuditModel != null) {
                this.airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
                this.airConditionAuditModel.current_furnace_age = furanceAge;
                this.airConditionAuditModel.state_name = stateName;
                this.airConditionAuditModel.city_name = cityName;
                this.airConditionAuditModel.postal_code = "";
                this.airConditionAuditModel.status = "0";
            } else {
                airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
                airConditionAuditModel.current_furnace_age = furanceAge;
                airConditionAuditModel.state_name = stateName;
                airConditionAuditModel.city_name = cityName;
                airConditionAuditModel.postal_code = "";
                airConditionAuditModel.status = "0";
            }
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            if (this.airConditionAuditModel != null) {
                if (userId == 0) {
                    Intent intent = new Intent(this, SignUpScreen.class);
                    intent.putExtra("isFromReportAdd", true);
                    intent.putExtra("isAcAuditSignup", true);
                    intent.putExtra("isFromEdit", true);
                    intent.putExtra("airConditionAuditModel", this.airConditionAuditModel);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    return;
                }
                updateAirConditionAuditById(this, this.airConditionAuditModel.id,
                        this.airConditionAuditModel, airconditionPutApi);
            } else {
                if (userId == 0) {
                    Intent intent = new Intent(this, SignUpScreen.class);
                    intent.putExtra("isFromReportAdd", true);
                    intent.putExtra("isAcAuditSignup", true);
                    intent.putExtra("isFromEdit", false);
                    intent.putExtra("airConditionAuditModel", airConditionAuditModel);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    return;
                }
                addAirConditionAudit(this, airConditionAuditModel, airPostApi);
            }
        });

        oneTo5TextView.setOnClickListener(view -> setRadioButtons(0));

        sixTo10TextView.setOnClickListener(view -> setRadioButtons(1));

        elevenTo15TextView.setOnClickListener(view -> setRadioButtons(2));

        fifteenPlusText.setOnClickListener(view -> setRadioButtons(3));

        if (airConditionAuditModel != null) {
            setRadioButtons(airConditionAuditModel.current_furnace_age);
        }
    }

    private void setRadioButtons(int i) {
        furanceAge = i;

        oneTo5TextView.setImageResource(R.drawable.unselected_radio_button);
        sixTo10TextView.setImageResource(R.drawable.unselected_radio_button);
        elevenTo15TextView.setImageResource(R.drawable.unselected_radio_button);
        fifteenPlusText.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            oneTo5TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            sixTo10TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            elevenTo15TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            fifteenPlusText.setImageResource(R.drawable.selected_radio_button);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(airPostApi) || apiTag.equalsIgnoreCase(airconditionPutApi)) {
            this.airConditionAuditModel = AirConditionAuditModel.airConditionAuditModel(jsonElement);

            Intent intent = new Intent(CentralAcAudit.this, EnergyReport.class);
            intent = getIntent(intent);
            startActivity(intent);
            finish();
        }
    }

    private Intent getIntent(Intent intent) {
        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }
}