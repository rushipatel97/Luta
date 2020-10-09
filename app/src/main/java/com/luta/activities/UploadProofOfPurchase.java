package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.R;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.NrCanAutoMobileAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

public class UploadProofOfPurchase extends AppCompatActivity {

    private int oldcarId;
    private int newcarId;
    private int oldvehicleType;
    private int newvehicleType;
    private String kilometer_per_year;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_receipt);

        boolean isFromRewards = getIntent().getBooleanExtra("isFromRewards", false);
        boolean isFurnace = getIntent().getBooleanExtra("isFurnace", false);

        if (isFurnace){

        }else if (isFromRewards){
            oldcarId = getIntent().getIntExtra("carId", 0);
            oldvehicleType = getIntent().getIntExtra("vehicleType", 0);
            newcarId = getIntent().getIntExtra("newcarId", 0);
            newvehicleType = getIntent().getIntExtra("newvehicleType", 0);
            kilometer_per_year = getIntent().getStringExtra("kms");

            NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel= new NrCanAutoMobileAuditModel();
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

    private void setIds(){
        TextView uploadButton = findViewById(R.id.uploadButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        uploadButton.setOnClickListener(view -> {
            Intent intent = new Intent(UploadProofOfPurchase.this,SelectUploadedImages.class);
            startActivity(intent);
        });

        backIcon.setOnClickListener(view -> finish());

    }
}