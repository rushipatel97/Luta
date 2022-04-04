package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import static com.luta.carbon.calculator.utils.Commons.airPostApi;
import static com.luta.carbon.calculator.utils.Commons.airconditionPutApi;
import static com.luta.carbon.calculator.utils.Commons.userId;

public class CentralAcAudit extends BaseActivity implements ResponseInterface {

    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;
    private int furanceAge = 0;
    private String stateName;
    private String cityName;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    private boolean directAddImage;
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
        directAddImage = getIntent().getBooleanExtra("directAddImage", false);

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
                this.airConditionAuditModel.current_furnace_age = String.valueOf(furanceAge);
                this.airConditionAuditModel.state_name = stateName;
                this.airConditionAuditModel.city_name = cityName;
                this.airConditionAuditModel.postal_code = "";
                this.airConditionAuditModel.status = "0";
            } else {
                airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
                airConditionAuditModel.current_furnace_age = String.valueOf(furanceAge);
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
                    startActivity(intent);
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
                    startActivity(intent);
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
            setRadioButtons(Integer.parseInt(airConditionAuditModel.current_furnace_age));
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

            LutaPreferences.getInstance().getEditor().putInt(Commons.airConditionId, this.airConditionAuditModel.id).apply();

            if (directAddImage) {
                Intent intent = new Intent(this, UploadProofOfPurchase.class);
                intent.putExtra("airConditionId", airConditionAuditModel.id);
                intent.putExtra("isAC", true);
                startActivity(intent);
            } else {
                Intent intent = new Intent(CentralAcAudit.this, EnergyReport.class);
                intent = getIntent(intent);
                intent.putExtra("acaudit", true);
                intent.putExtra("isFromEditOrAdd", true);
                startActivity(intent);
            }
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