package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.models.VincentricGasCostResponseModel;

import static com.luta.activities.AutomobileAudit.form;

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
        TextView titleCarName = findViewById(R.id.titleCarName);

        backIcon.setOnClickListener(view -> finish());

        VincentricGasCostResponseModel vincentricGasEvCostModel = getIntent().getParcelableExtra("vincentricGasEvCostModel");
        String period = getIntent().getStringExtra("period");
        String carName = getIntent().getStringExtra("carName");

        titleCarName.setText(carName);

        int years = 7;
        if (period.equalsIgnoreCase("36")) {
            years = 3;
        } else if (period.equalsIgnoreCase("60")) {
            years = 5;
        }

        if (vincentricGasEvCostModel != null) {
            feesTaxesAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Fees / years));
            financeAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Fin / years));
            fuelAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Fuel / years));
            insuranceAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Ins / years));
            maintenanceAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Maint / years));
            repairAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Rep / years));
            depreciationAmount.setText("\u20B9 " + form.format(vincentricGasEvCostModel.Dep / years));
        }
    }
}