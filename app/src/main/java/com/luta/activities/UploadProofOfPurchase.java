package com.luta.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.luta.R;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.NrCanAutoMobileAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

public class UploadProofOfPurchase extends AppCompatActivity {

    private int oldcarId;
    private int newcarId;
    private int oldvehicleType;
    private int newvehicleType;
    private String kilometer_per_year;
    private boolean isFromRewards;
    private boolean isAC;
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

        if (isAC) {
            AirConditionAuditModel airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
            if (airConditionAuditModel != null) {
                airId = airConditionAuditModel.id;
            }
        } else if (isFurnace) {
            FurnaceAuditModel furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
            if (furnaceAuditModel != null) {
                furanceId = furnaceAuditModel.id;
            }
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
            nrCanAutoMobileAuditModel.status = "1";
        }

        setIds();
    }

    private void setIds() {
        TextView uploadButton = findViewById(R.id.uploadButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        RelativeLayout uploadImageView = findViewById(R.id.uploadImageView);

        uploadButton.setOnClickListener(view -> {
            Commons.showSnackbar(this, "Please select atleast one receipt image first", false);
        });

        uploadImageView.setOnClickListener(view -> {
            ImagePicker.Companion.with(this).crop()
                    .compress(1024).maxResultSize(1080, 1080).start();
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