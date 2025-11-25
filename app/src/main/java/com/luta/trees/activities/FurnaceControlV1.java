package com.luta.trees.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceControlV1 extends BaseActivity {

    private int whichIndex = 1;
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
        setContentView(R.layout.furnace_control_v1);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView infoTextView = findViewById(R.id.infoTextView);
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> finish());
        TextView skipTextView = findViewById(R.id.skipTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(sixTo10TextView, oneTo5TextView);
        });

        infoTextView.setOnClickListener(view -> {
            showDialogForNo();
        });

        if (isUpdateIntro) {
            if (furnaceUpdateModel.current_furnace_age != null && furnaceUpdateModel.current_furnace_age.equalsIgnoreCase("0") || furnaceUpdateModel.current_furnace_age.equalsIgnoreCase("")) {
                sixTo10TextView.performClick();
            } else {
                oneTo5TextView.performClick();
            }
        }

        nextButton.setOnClickListener(view -> {

            if (whichIndex == 1) {
                Intent intent = new Intent(this, FurnaceAgeV1.class);
                intent.putExtra("isUpdateIntro", isUpdateIntro);
                intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
                startActivityForResult(intent, 122);
            } else {
                Intent intent = new Intent(this, FurnaceBuildingV1.class);
                intent.putExtra("isUpdateIntro", isUpdateIntro);
                intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
                startActivityForResult(intent, 122);
            }
        });
    }

    private void setView(ImageView imageView, ImageView unselected) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    public void showDialogForNo() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_info_no, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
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