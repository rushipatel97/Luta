package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.airconditionPutApi;
import static com.luta.trees.utils.Commons.furancePutApi;
import static com.luta.trees.utils.Commons.treesValue;
import static com.luta.trees.utils.Commons.updateUser;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterSustainability;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.SustainabilityLocalModel;
import com.luta.trees.models.SustainabilityModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class ImpactMyActionsScreen extends BaseActivity implements ResponseInterface, AdapterSustainability.UpgradeImpact {

    private RecyclerView recyclerView;
    private AirConditionAuditModel airConditionAuditModel;
    private FurnaceAuditModel furnaceAuditModel;
    private UserModel userModel;
    private boolean refreshUser;
    private boolean isFurnaceUpdated;
    private boolean isAcUpdated;
    private YeartodateModel yeartodateModel;
    private TextView furnaceTextView;
    private TextView furnaceSavingsTextView;
    private TextView acSavingsTextView;
    private TextView plantedTreesSavingsTextView;
    private TextView impactReducedTextView;
    private TextView totalImpactTextView;
    private TextView netImpactTextView;
    private RelativeLayout rel1;
    private RelativeLayout rel2;
    private RelativeLayout rel3;
    private String netImpactValue;
    private String totalImpactValue;
    private ImageView imageView1;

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
        totalImpactTextView = findViewById(R.id.totalImpactTextView);
        netImpactTextView = findViewById(R.id.netImpactTextView);
        rel1 = findViewById(R.id.rel1);
        rel2 = findViewById(R.id.rel2);
        rel3 = findViewById(R.id.rel3);
        imageView1 = findViewById(R.id.imageView1);
        RelativeLayout rell2 = findViewById(R.id.rell2);
        RelativeLayout rell1 = findViewById(R.id.rell1);

        backIcon.setOnClickListener(view -> finish());

        yeartodateModel = getIntent().getParcelableExtra("yeartodateModel");
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        userModel = getIntent().getParcelableExtra("userModel");
        refreshUser = getIntent().getBooleanExtra("refreshUser", false);
        netImpactValue = getIntent().getStringExtra("netImpactValue");
        totalImpactValue = getIntent().getStringExtra("totalImpactValue");

        if (totalImpactValue == null) {
            double totalImpact = getNetImpact();
            totalImpactValue = String.valueOf(totalImpact);
            totalImpactTextView.setText((int) Math.ceil((totalImpact))  + getString(R.string.kg));
        } else {
            totalImpactTextView.setText(totalImpactValue);
        }

        if (netImpactValue == null)  {
            if (yeartodateModel != null) {
                double netImpact = Double.parseDouble(totalImpactValue) - Double.parseDouble(yeartodateModel.tree_saving);
                netImpactTextView.setText((int) Math.ceil((netImpact))  + getString(R.string.kg));
            }
        } else {
            netImpactTextView.setText(netImpactValue);
        }

        setYearToDate();

        imageView1.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo_plant_tree));
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            imageView1.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo_plant_tree));
        }
        rell2.setOnClickListener(view -> {
            showNetDialogForPopUp();
        });

        rell1.setOnClickListener(view -> {
            showDialogForPopUp();
        });

        if (refreshUser) {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, UsergetApi);
        } else {
            getsustainbilityledger(this, "sustainability");
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(UsergetApi)) {
            userModel = UserModel.getUserModel(jsonElement);
            getsustainbilityledger(this, "sustainability");
        } else if (apiTag.equalsIgnoreCase("sustainability")) {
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

            ArrayList<SustainabilityLocalModel> sustainabilityLocalModels = new ArrayList<>();

            if (sustainabilityModels.size() > 0) {
                /*if (checkLocationPermission(this)) {
                    if (!sustainabilityModels.get(0).daily_travel_message.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(4, false, false, sustainabilityModels.get(0).daily_travel_message));
                    }
                } else {
                    if (!sustainabilityModels.get(0).daily_travel_hint.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(4, true, false, sustainabilityModels.get(0).daily_travel_hint));
                    }
                }*/

                if (!sustainabilityModels.get(0).public_transport_hint.equalsIgnoreCase("")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(5, false, false, sustainabilityModels.get(0).public_transport_hint));
                }

                if (!sustainabilityModels.get(0).daily_commute_hint.equalsIgnoreCase("")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(6, false, false, sustainabilityModels.get(0).daily_commute_hint));
                }

                if (userModel.eat_meat.equalsIgnoreCase("0")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(8, false, false, sustainabilityModels.get(0).food_hint));
                }

                if (userModel.eat_meat.equalsIgnoreCase("1") && !sustainabilityModels.get(0).no_red_meat_lover_message.equalsIgnoreCase("")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(8, false, false, sustainabilityModels.get(0).no_red_meat_lover_message));
                }

                if (userModel.air_travel_every_year.equalsIgnoreCase("0")) {
                    if (!sustainabilityModels.get(0).air_travel_message.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(7, false, false, sustainabilityModels.get(0).air_travel_message));
                    }
                } else {
                    if (!sustainabilityModels.get(0).air_travel_hint.equalsIgnoreCase("")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(7, false, false, sustainabilityModels.get(0).air_travel_hint));
                    }
                }

                if (!sustainabilityModels.get(0).plant_trees_hint.equalsIgnoreCase("")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(3, true, true, processMessage(sustainabilityModels.get(0).plant_trees_hint)));
                }

                if (furnaceAuditModel != null && furnaceAuditModel.furance_type.equalsIgnoreCase("3")) {
                    sustainabilityLocalModels.add(new SustainabilityLocalModel(2, false, false, getString(R.string.str_great_job_on_using_the_heat_pump_and_being_eco_friendly)));
                } else {
                    if (furnaceAuditModel != null && furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, false, false, getString(R.string.str_you_have_an_excellent_opportunity_to_potentially_lower_your_emissions_and_costs_by_upgrading_to_an_air_source_heat_pump)));
                    } else if (airConditionAuditModel != null && (airConditionAuditModel.current_furnace_age.equalsIgnoreCase("2") ||
                            airConditionAuditModel.current_furnace_age.equalsIgnoreCase("3"))) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, false, false, getString(R.string.str_you_have_an_excellent_opportunity_to_potentially_lower_your_emissions_and_costs_by_upgrading_to_an_air_source_heat_pump)));
                    }
                }

                /*if (airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
                    if (sustainabilityModels.get(0).isAcUpgradable) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, true, true, processMessage(sustainabilityModels.get(0).ac_hint)));
                    } else {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(2, false, true, sustainabilityModels.get(0).ac_message));
                    }
                }

                if (furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                    if (sustainabilityModels.get(0).isFurnaceUpgradable) {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(1, true, true, processMessage(sustainabilityModels.get(0).furance_hint)));
                    } else {
                        sustainabilityLocalModels.add(new SustainabilityLocalModel(1, false, true, sustainabilityModels.get(0).furance_message));
                    }
                }*/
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
                this.furnaceAuditModel.furance_type = "3";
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
        if (process.contains(getString(R.string.str_furnace_ghg_emission))) {
            double valueEstimatedGhgFurnace = 0.0;
            if (furnaceAuditModel != null) {
                double valueCurrentGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.existing_furance;
                double valueOptimalGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.new_furance;
                valueEstimatedGhgFurnace = valueCurrentGhgFurnace - valueOptimalGhgFurnace;
            }

            process = process.replace(getString(R.string.str_furnace_ghg_emission), String.valueOf((int) Math.ceil(valueEstimatedGhgFurnace)));
        } else if (process.contains(getString(R.string.str_ac_ghg_emission))) {
            double valueEstimatedGhgAC = 0.0;

            if (airConditionAuditModel != null) {
                double valueCurrentGhgAC = airConditionAuditModel.acAuditReportModel.existing_emmission;
                double valueOptimalGhgAc = airConditionAuditModel.acAuditReportModel.new_emmission;
                valueEstimatedGhgAC = valueCurrentGhgAC - valueOptimalGhgAc;
            }

            process = process.replace(getString(R.string.str_ac_ghg_emission), String.valueOf((int) Math.ceil((valueEstimatedGhgAC))));
        } else if (process.contains(getString(R.string.str_plant_trees2))) {
            double netImpact = getIntent().getDoubleExtra("netImpact", 0);
            if (userModel != null) {
                if (netImpact <= 0) {
                    process = getString(R.string.str_great_job_planting_trees_and_compensating_for_your_impact);
                } else {
                    int trees = (int) Math.ceil((netImpact / treesValue) /*- userModel.TreePlantedInfo*/);

                    if (trees <= 0) {
                        process = process.replace(getString(R.string.str_plant_trees2), "1");
                    } else {
                        process = process.replace(getString(R.string.str_plant_trees2), String.valueOf(trees));
                    }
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
                furnaceTextView.setText(getString(R.string.str_planted) + trees + getString(R.string.str_tree));
            } else {
                furnaceTextView.setText(getString(R.string.str_planted) + trees + getString(R.string.str_tree2));
            }

            int amount = (int) Math.ceil((treeSavings));
            if (amount > 0) {
                plantedTreesSavingsTextView.setText("-" + amount + getString(R.string.kg));
            } else {
                plantedTreesSavingsTextView.setText(amount + getString(R.string.kg));
            }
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
        /*if (Commons.checkLocationPermission(this) && userModel != null && !userModel.location_permission_give.equalsIgnoreCase("1")) {
         *//*userModel.location_permission_give = "1";
            updateUser(this, userModel, updateUser);*//*
            getsustainbilityledger(this, "sustainability");
        }*/
    }

    public void showNetDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_new_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private Double getNetImpact() {
        if (yeartodateModel != null) {
            double acSavings = 0;
            double furnaceSavings = 0;
            double treeSavings = 0;
            double foodSavings = 0;
            double flightSavings = 0;

            if (!yeartodateModel.ac_co2_consumption.equalsIgnoreCase("")) {
                acSavings = Math.ceil(Double.parseDouble(yeartodateModel.ac_co2_consumption));
            }

            if (!yeartodateModel.furance_co2_consumption.equalsIgnoreCase("")) {
                furnaceSavings = Math.ceil(Double.parseDouble(yeartodateModel.furance_co2_consumption));
            }

            if (!yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("")) {
                treeSavings = Math.ceil(Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption));
            }

            if (!yeartodateModel.food_co2_consumption.equalsIgnoreCase("")) {
                foodSavings = Math.ceil(Double.parseDouble(yeartodateModel.food_co2_consumption));
            }

            if (!yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("")) {
                flightSavings = Math.ceil(Double.parseDouble(yeartodateModel.air_travel_co2_consumption));
            }

            return acSavings + furnaceSavings + treeSavings + foodSavings + flightSavings;
        }
        return 0.0;
    }
}