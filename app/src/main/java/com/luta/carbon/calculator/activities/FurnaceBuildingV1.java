package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.userId;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

public class FurnaceBuildingV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private ImageView oneTo5TextView;
    private ImageView sixTo10TextView;
    private ImageView elevenTo15TextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.furnace_building_type_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        TextView nextButton = findViewById(R.id.nextButton);

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });

        elevenTo15TextView.setOnClickListener(view -> {
            whichIndex = 2;
            setView();
        });

        nextButton.setOnClickListener(view -> {
            FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
            furnaceAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            furnaceAuditModel.current_furnace_age = "0";
            furnaceAuditModel.current_furnace_type = "0";
            furnaceAuditModel.state_name = "";
            furnaceAuditModel.city_name = "";
            furnaceAuditModel.postal_code = "";
            furnaceAuditModel.status = "0";
            furnaceAuditModel.user_control_furnace = "0";
            furnaceAuditModel.user_building_livein = String.valueOf(whichIndex);

            addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
        });

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(Commons.furancePostApi)) {
            FurnaceAuditModel furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);
            LutaPreferences.getInstance().getEditor().putInt(Commons.furanceId, furnaceAuditModel.id).apply();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceAdded, true).apply();

            Intent intent = new Intent(this, ACControlV1.class);
            startActivity(intent);
        }
    }

    private void setView() {
        oneTo5TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        sixTo10TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        elevenTo15TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));

        if (whichIndex == 0) {
            oneTo5TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 1) {
            sixTo10TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else {
            elevenTo15TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }
}