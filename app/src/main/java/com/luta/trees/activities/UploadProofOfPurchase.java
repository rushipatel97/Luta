package com.luta.trees.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.luta.trees.R;
import com.luta.trees.models.NrCanAutoMobileAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class UploadProofOfPurchase extends AppCompatActivity {

    private int oldcarId;
    private int newcarId;
    private int oldvehicleType;
    private int newvehicleType;
    private String kilometer_per_year;
    private boolean isFromRewards;
    private boolean isAC;
    private boolean isOnlyRewards;
    private boolean isFurnace;
    private NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    private int airId;
    private int furanceId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_receipt);

        isFromRewards = getIntent().getBooleanExtra("isFromRewards", false);
        isFurnace = getIntent().getBooleanExtra("isFurnace", false);
        isAC = getIntent().getBooleanExtra("isAC", false);
        isOnlyRewards = getIntent().getBooleanExtra("isOnlyRewards", false);

        if (isOnlyRewards) {

        } else if (isAC) {
            airId = getIntent().getIntExtra("airConditionId", 0);
        } else if (isFurnace) {
            furanceId = getIntent().getIntExtra("furanceId", 0);
        } else if (isFromRewards) {
            oldcarId = getIntent().getIntExtra("carId", 0);
            oldvehicleType = getIntent().getIntExtra("vehicleType", 0);
            newcarId = getIntent().getIntExtra("newcarId", 0);
            newvehicleType = getIntent().getIntExtra("newvehicleType", 0);
            kilometer_per_year = getIntent().getStringExtra("kms");

            nrCanAutoMobileAuditModel = new NrCanAutoMobileAuditModel();
            nrCanAutoMobileAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            nrCanAutoMobileAuditModel.new_nr_can_car_id = newcarId;
            nrCanAutoMobileAuditModel.old_nr_can_car_id = oldcarId;
            nrCanAutoMobileAuditModel.new_nr_can_car_type = String.valueOf(newvehicleType);
            nrCanAutoMobileAuditModel.old_nr_can_car_type = String.valueOf(oldvehicleType);
            nrCanAutoMobileAuditModel.kilometer_per_year = kilometer_per_year;
            nrCanAutoMobileAuditModel.status = "0";
        }

        setIds();
    }

    private void setIds() {
        TextView uploadButton = findViewById(R.id.uploadButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        RelativeLayout uploadImageView = findViewById(R.id.uploadImageView);

        uploadButton.setOnClickListener(view -> {
            Commons.showSnackbar(this, getString(R.string.image_first_t), false);
        });

        uploadImageView.setOnClickListener(view -> {
            ImagePicker.Companion.with(this).crop()
                    .compress(1024).maxResultSize(1080, 1080).start();
        });
        TextView skipTextView = findViewById(R.id.skipTextView);

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        backIcon.setOnClickListener(view -> finish());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {

            if (data != null) {
                Uri fileUri = data.getData();
                Intent intent = new Intent(this, SelectUploadedImages.class);
                intent.putExtra("fileUri", fileUri);
                intent.putExtra("isOnlyRewards", isOnlyRewards);
                intent.putExtra("isFromRewards", isFromRewards);
                intent.putExtra("isFurnace", isFurnace);
                intent.putExtra("isAC", isAC);
                intent.putExtra("airId", airId);
                intent.putExtra("furanceId", furanceId);
                intent.putExtra("nrCanAutoMobileAuditModel", nrCanAutoMobileAuditModel);
                startActivity(intent);
                finish();
            }
        }
    }
}