package com.luta.trees.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceAgeV1 extends BaseActivity implements ResponseInterface {

    private int furanceAge = 0;
    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;
    boolean isUpdateIntro = false;
    FurnaceAuditModel furnaceUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", false);
        if (isUpdateIntro) {
            furnaceUpdateModel = getIntent().getParcelableExtra("furnaceUpdateModel");
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.furnace_age_earn_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        fifteenPlusText = findViewById(R.id.fifteenPlusText);
        TextView nextButton = findViewById(R.id.nextButton);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        oneTo5TextView.setOnClickListener(view -> setRadioButtons(0));

        sixTo10TextView.setOnClickListener(view -> setRadioButtons(1));

        elevenTo15TextView.setOnClickListener(view -> setRadioButtons(2));

        fifteenPlusText.setOnClickListener(view -> setRadioButtons(3));

        if (isUpdateIntro) {
            setRadioButtons(furnaceUpdateModel.current_furnace_age.equalsIgnoreCase("") ? 0 : Integer.parseInt(furnaceUpdateModel.current_furnace_age));
        }
        TextView skipTextView = findViewById(R.id.skipTextView);

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        nextButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, FurnaceSelectImagesV1.class);
            intent.putExtra("furanceAge", furanceAge);
            intent.putExtra("isUpdateIntro", isUpdateIntro);
            intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
            startActivityForResult(intent, 122);
        });

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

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
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 122 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}