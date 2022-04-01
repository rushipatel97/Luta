package com.luta.activities;

import static com.luta.utils.Commons.airconditionPutApi;
import static com.luta.utils.Commons.furancePutApi;
import static com.luta.utils.Commons.treesValue;
import static com.luta.utils.Commons.updateUser;

import android.content.Intent;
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
import com.luta.models.SustainabilityLocalModel;
import com.luta.models.SustainabilityModel;
import com.luta.models.UserModel;
import com.luta.models.YeartodateModel;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class ImpactMyActionsScreen extends BaseActivity implements ResponseInterface, AdapterSustainability.UpgradeImpact {

    private RecyclerView recyclerView;
    private AirConditionAuditModel airConditionAuditModel;
    private FurnaceAuditModel furnaceAuditModel;
    private UserModel userModel;
    private boolean isFurnaceUpdated;
    private boolean isAcUpdated;
    private YeartodateModel yeartodateModel;
    private TextView furnaceTextView;
    private TextView furnaceSavingsTextView;
    private TextView acSavingsTextView;
    private TextView plantedTreesSavingsTextView;
    private TextView impactReducedTextView;
    private RelativeLayout rel1;
    private RelativeLayout rel2;
    private RelativeLayout rel3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activty_impact_v1);

        recyclerView = findViewById(R.id.recyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);

        furnaceTextView = findViewById(R.id.furnaceTextView);
        furnaceSavingsTextView = findViewById(R.id.furnaceSavingsTextView);
        acSavingsTextView = findViewById(R.id.acSavingsTextView);
        plantedTreesSavingsTextView = findViewById(R.id.plantedTreesSavingsTextView);
        impactReducedTextView = findViewById(R.id.impactReducedTextView);
        rel1 = findViewById(R.id.rel1);
        rel2 = findViewById(R.id.rel2);
        rel3 = findViewById(R.id.rel3);

        backIcon.setOnClickListener(view -> finish());

        yeartodateModel = getIntent().getParcelableExtra("yeartodateModel");
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        userModel = getIntent().getParcelableExtra("userModel");

        setYearToDate();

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

            /*ArrayList<String> messages = new ArrayList<>();
            ArrayList<Boolean> bools = new ArrayList<>();
            ArrayList<Boolean> actionable = new ArrayList<>();*/

            ArrayList<SustainabilityLocalModel> sustainabilityLocalModels = new ArrayList<>();

            if (sustainabilityModels.size() > 0) {
                if (furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                    if (sustainabilityModels.get(0).isFurnaceUpgradable) {
                      /*  messages.add(processMessage(sustainabilityModels.get(0).furance_hint));
                        bools.add(true);
                        actionable.add(true);*/

                        sustainabilityLocalModels.add(new SustainabilityLocalModel(1, true, true, processMessage(sustainabilityModels.get(0).furance_hint)));
                    } else {
/*                        actionable.add(true);
                        bools.add(false);
                        messages.add(processMessage(sustainabilityModels.get(0).furance_message));*/

                        sustainabilityLocalModels.add(new SustainabilityLocalModel(1, false, true, sustainabilityModels.get(0).furance_message));
                    }
                }

                if (airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
                    if (sustainabilityModels.get(0).isAcUpgradable) {
                   /*     bools.add(true);
                        actionable.add(true);
                        messages.add(processMessage(sustainabilityModels.get(0).ac_hint));*/

                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, true, true, processMessage(sustainabilityModels.get(0).ac_hint)));
                    } else {
 /*                       bools.add(false);
                        actionable.add(true);
                        messages.add(processMessage(sustainabilityModels.get(0).ac_message));*/

                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, false, true, sustainabilityModels.get(0).ac_message));
                    }
                }

                if (!sustainabilityModels.get(0).plant_trees_hint.equalsIgnoreCase("")) {
                    /*bools.add(true);
                    actionable.add(true);
                    messages.add(processMessage(sustainabilityModels.get(0).plant_trees_hint));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(3, true, true, processMessage(sustainabilityModels.get(0).plant_trees_hint)));
                }

                //if (!sustainabilityModels.get(0).daily_travel_hint.equalsIgnoreCase("")) {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add(sustainabilityModels.get(0).daily_travel_hint);*/

                if (userModel.location_permission_give.equalsIgnoreCase("1")) {
                    if (!sustainabilityModels.get(0).daily_travel_message.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(4, false, false, sustainabilityModels.get(0).daily_travel_message));
                    }
                } else {
                    if (!sustainabilityModels.get(0).daily_travel_hint.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(4, true, false, sustainabilityModels.get(0).daily_travel_hint));
                    }
                }
                // }

                if (!sustainabilityModels.get(0).public_transport_hint.equalsIgnoreCase("")) {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add((sustainabilityModels.get(0).public_transport_hint));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(5, false, false, sustainabilityModels.get(0).public_transport_hint));
                }

                if (!sustainabilityModels.get(0).daily_commute_hint.equalsIgnoreCase("")) {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add((sustainabilityModels.get(0).daily_commute_hint));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(6, false, false, sustainabilityModels.get(0).daily_commute_hint));
                }

                if (userModel.air_travel_every_year.equalsIgnoreCase("0")) {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add((sustainabilityModels.get(0).air_travel_message));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(7, false, false, sustainabilityModels.get(0).air_travel_message));
                } else {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add((sustainabilityModels.get(0).air_travel_hint));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(7, false, false, sustainabilityModels.get(0).air_travel_hint));
                }

                if (!userModel.eat_meat.equalsIgnoreCase("0")) {
                    /*bools.add(false);
                    actionable.add(false);
                    messages.add((sustainabilityModels.get(0).food_hint));*/

                    sustainabilityLocalModels.add(new SustainabilityLocalModel(8, false, false, sustainabilityModels.get(0).food_hint));
                }
            }

            AdapterSustainability adapterSustainability = new AdapterSustainability(this, sustainabilityLocalModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterSustainability);

            Intent intent = new Intent();
            intent.putExtra("isFurnace", isFurnaceUpdated);
            intent.putExtra("isAc", isAcUpdated);
            intent.putExtra("furnaceAuditModel", furnaceAuditModel);
            intent.putExtra("airConditionAuditModel", airConditionAuditModel);
            intent.putExtra("yeartodateModel", yeartodateModel);
            setResult(RESULT_OK, intent);
        } else if (apiTag.equalsIgnoreCase(airconditionPutApi)) {
            isAcUpdated = true;
            getAirConditionAudit(this, Commons.airGetApiUpdate);
        } else if (apiTag.equalsIgnoreCase(Commons.airGetApiUpdate)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }

            getsustainbilityledger(this, "sustainability");
            //getyeartodateconsumption(this, "yearTodate");
        } else if (apiTag.equalsIgnoreCase(furancePutApi)) {
            isFurnaceUpdated = true;
            getFurnaceAudit(this, Commons.furanceGetApiUpdate);
        } else if (apiTag.equalsIgnoreCase(Commons.furanceGetApiUpdate)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }

            getsustainbilityledger(this, "sustainability");
            //getyeartodateconsumption(this, "yearTodate");
        } else if (apiTag.equalsIgnoreCase("yearTodate")) {
            ArrayList<YeartodateModel> yeartodateModels = YeartodateModel.getYearToDateList(jsonElement);

            if (yeartodateModels.size() > 0) {
                yeartodateModel = yeartodateModels.get(0);
            }
            setYearToDate();
            getsustainbilityledger(this, "sustainability");
        } else if (apiTag.equalsIgnoreCase(updateUser)) {
            getsustainbilityledger(this, "sustainability");
        }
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
        }
    }

    private String processMessage(String process) {
        if (process.contains("furnace_ghg_emission")) {
            double valueEstimatedGhgFurnace = 0.0;
            if (furnaceAuditModel != null) {
                double valueCurrentGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.existing_furance;
                double valueOptimalGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.new_furance;
                valueEstimatedGhgFurnace = valueCurrentGhgFurnace - valueOptimalGhgFurnace;
            }

            process = process.replace("furnace_ghg_emission", String.valueOf((int) Math.ceil(valueEstimatedGhgFurnace)));
        } else if (process.contains("ac_ghg_emission")) {
            double valueEstimatedGhgAC = 0.0;

            if (airConditionAuditModel != null) {
                double valueCurrentGhgAC = airConditionAuditModel.acAuditReportModel.existing_emmission;
                double valueOptimalGhgAc = airConditionAuditModel.acAuditReportModel.new_emmission;
                valueEstimatedGhgAC = valueCurrentGhgAC - valueOptimalGhgAc;
            }

            process = process.replace("ac_ghg_emission", String.valueOf((int) Math.ceil((valueEstimatedGhgAC))));
        } else if (process.contains("plant_trees")) {
            double netImpact = getIntent().getDoubleExtra("netImpact", 0);
            if (userModel != null) {
                int trees = (int) Math.ceil((netImpact / treesValue) /*- userModel.TreePlantedInfo*/);

                if (trees <= 0) {
                    process = process.replace("plant_trees", "1");
                } else {
                    process = process.replace("plant_trees", String.valueOf(trees));
                }
            }
        }
        return process;
    }

    private void setYearToDate() {
        double acSavings = 0;
        double furnaceSavings = 0;
        double treeSavings = 0;

        if (yeartodateModel != null) {
            /*if (!yeartodateModel.ac_saving.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_saving);
            }

            if (!yeartodateModel.furnace_saving.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furnace_saving);
            }*/

            if (!yeartodateModel.tree_saving.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.tree_saving);
            }
        }

        double totalImpact = acSavings + furnaceSavings + treeSavings;
        impactReducedTextView.setText((int) Math.ceil((totalImpact)) + getString(R.string.kg));

        if (treeSavings > 0) {
            rel1.setVisibility(View.VISIBLE);

            int trees = (int) Math.ceil((treeSavings / treesValue));
            if (trees == 1) {
                furnaceTextView.setText("Planted " + trees + " Tree");
            } else {
                furnaceTextView.setText("Planted " + trees + " Trees");
            }

            plantedTreesSavingsTextView.setText((int) Math.ceil((treeSavings)) + getString(R.string.kg));
        } else {
            rel1.setVisibility(View.GONE);
        }

        /*if (acSavings > 0) {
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
        }*/
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (Commons.checkLocationPermission(this) && userModel != null && !userModel.location_permission_give.equalsIgnoreCase("1")) {
            userModel.location_permission_give = "1";
            updateUser(this, userModel, updateUser);
        }
    }
}