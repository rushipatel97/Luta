package com.luta.activities;

import static com.luta.utils.Commons.airconditionPutApi;
import static com.luta.utils.Commons.furancePutApi;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterSustainability;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.SustainabilityModel;
import com.luta.models.UserModel;
import com.luta.models.YeartodateModel;

import java.util.ArrayList;

public class ImpactMyActionsScreen extends BaseActivity implements ResponseInterface, AdapterSustainability.UpgradeImpact {

    private RecyclerView recyclerView;
    private AirConditionAuditModel airConditionAuditModel;
    private FurnaceAuditModel furnaceAuditModel;
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activty_impact_v1);

        recyclerView = findViewById(R.id.recyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);

        TextView furnaceSavingsTextView = findViewById(R.id.furnaceSavingsTextView);
        TextView acSavingsTextView = findViewById(R.id.acSavingsTextView);
        TextView plantedTreesSavingsTextView = findViewById(R.id.plantedTreesSavingsTextView);
        TextView impactReducedTextView = findViewById(R.id.impactReducedTextView);
        RelativeLayout rel1 = findViewById(R.id.rel1);
        RelativeLayout rel2 = findViewById(R.id.rel2);
        RelativeLayout rel3 = findViewById(R.id.rel3);

        backIcon.setOnClickListener(view -> finish());

        YeartodateModel yeartodateModel = getIntent().getParcelableExtra("yeartodateModel");
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        userModel = getIntent().getParcelableExtra("userModel");

        double acSavings = 0;
        double furnaceSavings = 0;
        double treeSavings = 0;
        double foodSavings = 0;
        double flightSavings = 0;

        if (!yeartodateModel.ac_saving.equalsIgnoreCase("")) {
            acSavings = Double.parseDouble(yeartodateModel.ac_saving);
        }

        if (!yeartodateModel.furnace_saving.equalsIgnoreCase("")) {
            furnaceSavings = Double.parseDouble(yeartodateModel.furnace_saving);
        }

        if (!yeartodateModel.tree_saving.equalsIgnoreCase("")) {
            treeSavings = Double.parseDouble(yeartodateModel.tree_saving);
        }

        if (!yeartodateModel.food_co2_consumption.equalsIgnoreCase("")) {
            foodSavings = Double.parseDouble(yeartodateModel.food_co2_consumption);
        }

        if (!yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("")) {
            flightSavings = Double.parseDouble(yeartodateModel.air_travel_co2_consumption);
        }

        double totalImpact = acSavings + furnaceSavings + treeSavings + foodSavings + flightSavings;
        impactReducedTextView.setText(round(totalImpact, 2) + getString(R.string.kg));


        if (treeSavings > 0) {
            rel1.setVisibility(View.VISIBLE);
            plantedTreesSavingsTextView.setText(round(treeSavings, 2) + getString(R.string.kg));
        } else {
            rel1.setVisibility(View.GONE);
        }

        if (acSavings > 0) {
            rel2.setVisibility(View.VISIBLE);
            acSavingsTextView.setText(round(acSavings, 2) + getString(R.string.kg));
        } else {
            rel2.setVisibility(View.GONE);
        }

        if (furnaceSavings > 0) {
            rel3.setVisibility(View.VISIBLE);
            furnaceSavingsTextView.setText(round(furnaceSavings, 2) + getString(R.string.kg));
        } else {
            rel3.setVisibility(View.GONE);
        }

        getsustainbilityledger(this, "sustainability");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("sustainability")) {
            ArrayList<SustainabilityModel> sustainabilityModels = SustainabilityModel.getSustainabilityList(jsonElement);

            if (sustainabilityModels.size() > 0) {
                if (furnaceAuditModel != null) {
                    if (!furnaceAuditModel.current_furnace_type.equalsIgnoreCase("2")) {
                        sustainabilityModels.get(0).isFurnaceUpgradable = true;
                    }
                }

                if (airConditionAuditModel != null) {
                    if (!airConditionAuditModel.current_furnace_age.equalsIgnoreCase("0")) {
                        sustainabilityModels.get(0).isAcUpgradable = true;
                    }
                }
            }

            ArrayList<String> messages = new ArrayList<>();
            ArrayList<Boolean> bools = new ArrayList<>();
            if (sustainabilityModels.size() > 0) {
                if (sustainabilityModels.get(0).isFurnaceUpgradable) {
                    messages.add(sustainabilityModels.get(0).furnact_hint);
                    bools.add(true);
                } else {
                    bools.add(false);
                    messages.add(sustainabilityModels.get(0).furnact_message);
                }

                if (sustainabilityModels.get(0).isAcUpgradable) {
                    bools.add(true);
                    messages.add(sustainabilityModels.get(0).ac_hint);
                } else {
                    bools.add(false);
                    messages.add(sustainabilityModels.get(0).ac_message);
                }
                bools.add(true);

                messages.add("Plant Trees");

                if (userModel.eat_meat.equalsIgnoreCase("0")) {
                    bools.add(false);
                    messages.add(sustainabilityModels.get(0).food_message);
                } else {
                    bools.add(true);
                    messages.add(sustainabilityModels.get(0).food_hint);
                }

                if (userModel.air_travel_every_year.equalsIgnoreCase("0")) {
                    bools.add(false);
                    messages.add(sustainabilityModels.get(0).air_travel_message);
                } else {
                    bools.add(true);
                    messages.add(sustainabilityModels.get(0).air_travel_hint);
                }
            }

            AdapterSustainability adapterSustainability = new AdapterSustainability(this, messages, bools);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterSustainability);
        }
    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }

    @Override
    public void upgrade(int pos) {
        if (pos == 0) {
            if (this.furnaceAuditModel != null) {
                this.furnaceAuditModel.current_furnace_type = "2";
                updateFurnaceAuditById(this, this.furnaceAuditModel.id, this.furnaceAuditModel, furancePutApi);
            }
        } else if (pos == 1) {
            if (this.airConditionAuditModel != null) {
                this.airConditionAuditModel.current_furnace_age = "0";
                updateAirConditionAuditById(this, this.airConditionAuditModel.id, this.airConditionAuditModel, airconditionPutApi);
            }
        } else if (pos == 3) {

        } else if (pos == 4) {

        }
    }
}