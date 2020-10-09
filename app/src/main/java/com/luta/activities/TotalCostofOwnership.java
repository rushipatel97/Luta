package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.models.VincentricGasCostResponseModel;

public class TotalCostofOwnership extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_total_costof_ownership);

        ImageView backIcon = findViewById(R.id.backIcon);
        TextView feesTaxesAmount = findViewById(R.id.feesTaxesAmount);
        TextView financeAmount = findViewById(R.id.financeAmount);
        TextView fuelAmount = findViewById(R.id.fuelAmount);
        TextView insuranceAmount = findViewById(R.id.insuranceAmount);
        TextView maintenanceAmount = findViewById(R.id.maintenanceAmount);
        TextView repairAmount = findViewById(R.id.repairAmount);
        TextView depreciationAmount = findViewById(R.id.depreciationAmount);

        backIcon.setOnClickListener(view -> finish());

        VincentricGasCostResponseModel vincentricGasEvCostModel = getIntent().getParcelableExtra("vincentricGasEvCostModel");

        if (vincentricGasEvCostModel != null) {
            feesTaxesAmount.setText(vincentricGasEvCostModel.Fees + "");
            financeAmount.setText(vincentricGasEvCostModel.Fin + "");
            fuelAmount.setText(vincentricGasEvCostModel.Fuel + "");
            insuranceAmount.setText(vincentricGasEvCostModel.Ins + "");
            maintenanceAmount.setText(vincentricGasEvCostModel.Maint + "");
            repairAmount.setText(vincentricGasEvCostModel.Rep + "");
            depreciationAmount.setText(vincentricGasEvCostModel.Dep + "");
        }
    }
}