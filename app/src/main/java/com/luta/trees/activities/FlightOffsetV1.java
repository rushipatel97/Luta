package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addFlight;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FlightModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.Calendar;

public class FlightOffsetV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.flight_offet_v1);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        boolean isEdit = getIntent().getBooleanExtra("isEdit", false);
        boolean inAppEdit = getIntent().getBooleanExtra("inAppEdit", false);

        backIcon.setOnClickListener(view -> finish());

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(sixTo10TextView, oneTo5TextView);
        });

        nextButton.setOnClickListener(view -> {

            if (whichIndex == 1) {
                LutaPreferences.getInstance().getEditor().putLong(Commons.flighDate, Calendar.getInstance().getTimeInMillis() / 1000).apply();
                boolean isFlightModel = getIntent().getBooleanExtra("isFlightModel", false);
                if (isFlightModel) {
                    FlightModel flightModel = getIntent().getParcelableExtra("flightModel");
                    flightModel.offset = "1";
                    if (isEdit) {
                        FlightModel model = getIntent().getParcelableExtra("model");
                        flightModel.id = model.id;
                        updateFlightAudit(this, flightModel, addFlight);
                    } else {
                        addFlightAudit(this, flightModel, addFlight);
                    }
                }

                /*setResult(RESULT_OK);
                finish();*/
            } else {

                boolean isFlightModel = getIntent().getBooleanExtra("isFlightModel", false);

                if (isFlightModel) {
                    FlightModel flightModel = getIntent().getParcelableExtra("flightModel");
                    flightModel.offset = "0";
                    if (isEdit) {
                        FlightModel model = getIntent().getParcelableExtra("model");
                        flightModel.id = model.id;
                        updateFlightAudit(this, flightModel, addFlight);
                    } else {
                        addFlightAudit(this, flightModel, addFlight);
                    }
                } else {
                    Intent intent = new Intent(this, FlightSelectV1.class);
                    intent.putExtra("isEdit", isEdit);
                    intent.putExtra("inAppEdit", inAppEdit);
                    if (isEdit) {
                        FlightModel model = getIntent().getParcelableExtra("model");
                        intent.putExtra("model", model);
                    }
                    startActivityForResult(intent, 112);
                }
            }
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addFlight)) {
            setResult(RESULT_OK);
            finish();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 112 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }

    private void setView(ImageView imageView, ImageView unselected) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }
}