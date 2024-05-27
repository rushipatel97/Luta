package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.eGetMakeApi;
import static com.luta.trees.utils.Commons.gasolineGetMakeApi;
import static com.luta.trees.utils.Commons.pGetMakeApi;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class SurveyHeatCoolActivity1 extends BaseActivity {
    private ArrayList<String> financeUpgrade = new ArrayList<>();
    private ArrayList<String> userMakeList = new ArrayList<>();
    private NDSpinner financeUpgradeSpinner;
    private NDSpinner userMakeSpinner;
    private TextView financeUpgradeTv;
    private TextView userMakeTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_heat_cool1);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            finish();
        });

        financeUpgradeSpinner = findViewById(R.id.financeUpgradeSpinner);
        userMakeSpinner = findViewById(R.id.userMakeSpinner);
        financeUpgradeTv = findViewById(R.id.financeUpgradeTv);
        userMakeTv = findViewById(R.id.userMakeTv);
        setFinanceSelectionSpinner();
        setUserMakeSpinner();
    }

    private void setUserMakeSpinner() {
        userMakeList.add("One");
        userMakeList.add("Two");
        userMakeList.add("Three");

        ArrayAdapter<String> spinnerAdapter1 = new ArrayAdapter<>(this, R.layout.activity_spinner, userMakeList);
        spinnerAdapter1.setDropDownViewResource(R.layout.activity_spinner);
        userMakeSpinner.setAdapter(spinnerAdapter1);
        userMakeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                userMakeTv.setText(userMakeList.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void setFinanceSelectionSpinner() {
        financeUpgrade.add("My Self");
        financeUpgrade.add("Second Party");
        financeUpgrade.add("A third-party");

        ArrayAdapter<String> spinnerAdapter1 = new ArrayAdapter<>(this, R.layout.activity_spinner, financeUpgrade);
        spinnerAdapter1.setDropDownViewResource(R.layout.activity_spinner);
        financeUpgradeSpinner.setAdapter(spinnerAdapter1);
        financeUpgradeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                financeUpgradeTv.setText(financeUpgrade.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}