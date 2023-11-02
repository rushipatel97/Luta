package com.luta.trees.fragments;

import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.checkTime;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.trees.R;
import com.luta.trees.activities.ACControlV1;
import com.luta.trees.activities.CarbonNeutralActivity;
import com.luta.trees.activities.DailyGHGAutomated;
import com.luta.trees.activities.DailyGHGV1;
import com.luta.trees.activities.EnergyReport;
import com.luta.trees.activities.FlightDetailsScreen;
import com.luta.trees.activities.FoodControlV1;
import com.luta.trees.activities.FoodDetailsScreen;
import com.luta.trees.activities.FurnaceControlV1;
import com.luta.trees.activities.ImpactMyActionsScreen;
import com.luta.trees.activities.InterviewPreviewScreen;
import com.luta.trees.activities.RBCHomeScreen;
import com.luta.trees.activities.UserInformationScreen;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.CarbonNeutralModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class Impact extends Fragment {

    private View view;
    private YeartodateModel yeartodateModel;
    private FurnaceAuditModel furnaceAuditModel;
    private CarbonNeutralModel carbonNeutralModel;
    private AirConditionAuditModel airConditionAuditModel;
    private TextView addYourFlightTextView;
    private TextView addYourFoodTextView;
    private TextView totalImpactTextView;
    private TextView netImpactTextView;
    private TextView furnaceValueTextView;
    private TextView acValueTextView;
    private TextView dailyValueTextView;
    private TextView carbonValueTextView;
    private TextView foodValueTextView;
    private TextView flightValueTextView;
    public double netImpact = 0.0;
    private UserModel userModel;
    private static int IntervalCount = 2;
    private RelativeLayout rel4;
    private RelativeLayout rel5;
    private ImageView furnaceImageView;
    private ImageView acImageView;
    private RelativeLayout rel2;
    private RelativeLayout rel1;
    public ImageView myactions;
    public boolean refreshUser;
    double footPrint = 0;
    double averageimpact = 0;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_impact_v1, container, false);

        setIds();

        return view;
    }

    private void setIds() {
        myactions = view.findViewById(R.id.myactions);
        rel1 = view.findViewById(R.id.rel1);
        rel2 = view.findViewById(R.id.rel2);
        RelativeLayout rel3 = view.findViewById(R.id.rel3);
        RelativeLayout rel6 = view.findViewById(R.id.rel6);

        rel4 = view.findViewById(R.id.rel4);
        rel5 = view.findViewById(R.id.rel5);

        addYourFlightTextView = view.findViewById(R.id.addYourFlightTextView);
        addYourFoodTextView = view.findViewById(R.id.addYourFoodTextView);
        totalImpactTextView = view.findViewById(R.id.totalImpactTextView);
        netImpactTextView = view.findViewById(R.id.netImpactTextView);
        furnaceValueTextView = view.findViewById(R.id.furnaceValueTextView);
        acValueTextView = view.findViewById(R.id.acValueTextView);
        dailyValueTextView = view.findViewById(R.id.dailyValueTextView);
        carbonValueTextView = view.findViewById(R.id.carbonValueTextView);
        foodValueTextView = view.findViewById(R.id.foodValueTextView);
        flightValueTextView = view.findViewById(R.id.flightValueTextView);
        furnaceImageView = view.findViewById(R.id.furnaceImageView);
        acImageView = view.findViewById(R.id.acImageView);
        ImageView foodImageView = view.findViewById(R.id.foodImageView);
        ImageView flightImageView = view.findViewById(R.id.flightImageView);

        RelativeLayout rell1 = view.findViewById(R.id.rell1);
        RelativeLayout rell2 = view.findViewById(R.id.rell2);

        rell1.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showDialogForPopUp();
        });

        rell2.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showNetDialogForPopUp();
        });

        rel1.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (isCompleteInterview()) {
                    if (((RBCHomeScreen) getActivity()).furnaceAuditModel != null && ((RBCHomeScreen) getActivity()).furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                        Intent intent = new Intent(getActivity(), EnergyReport.class);
                        intent.putExtra("isFuranceAdded", true);
                        intent.putExtra("isAirConditionAdded", false);
                        intent.putExtra("furnaceAuditModel", ((RBCHomeScreen) getActivity()).furnaceAuditModel);
                        intent.putExtra("furanceshow", true);
                        startActivityForResult(intent, 133);
                    } else {
                        Intent intent = new Intent(getActivity(), FurnaceControlV1.class);
                        intent.putExtra("isUpdateIntro", true);
                        intent.putExtra("furnaceUpdateModel", furnaceAuditModel);
                        startActivityForResult(intent, 133);
                    }
                }

            }
        });

        rel2.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (isCompleteInterview()) {
                    if (((RBCHomeScreen) getActivity()).airConditionAuditModel != null && ((RBCHomeScreen) getActivity()).airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
                        Intent intent = new Intent(getActivity(), EnergyReport.class);
                        intent.putExtra("isFuranceAdded", false);
                        intent.putExtra("isAirConditionAdded", true);
                        intent.putExtra("airConditionAuditModel", ((RBCHomeScreen) getActivity()).airConditionAuditModel);
                        intent.putExtra("acaudit", true);
                        startActivityForResult(intent, 134);
                    } else {
                        Intent intent = new Intent(getActivity(), ACControlV1.class);
                        intent.putExtra("isUpdateIntro", true);
                        intent.putExtra("acUpdateModel", airConditionAuditModel);
                        startActivityForResult(intent, 134);
                    }
                }

            }
        });

        rel3.setOnClickListener(view -> {
            if (isCompleteInterview()) {
                Intent intent = new Intent(getActivity(), DailyGHGAutomated.class);
                startActivity(intent);
            }

        });
        rel6.setOnClickListener(view -> {
            if (isCompleteInterview() && carbonNeutralModel != null) {
                Intent intent = new Intent(getActivity(), CarbonNeutralActivity.class);
                intent.putExtra("footprint", String.valueOf(footPrint));
                intent.putExtra("treetocarbonneutral", carbonNeutralModel.treetocarbonneutral);
                intent.putExtra("averageimpact", String.valueOf(averageimpact));
                startActivity(intent);
            }

        });

        rel4.setOnClickListener(view -> {
           /* if (addYourFoodTextView.getVisibility() == View.VISIBLE) {
                Intent intent = new Intent(getActivity(), FoodEatV1.class);
                startActivityForResult(intent, 121);

                return;
            }*/
            if (isCompleteInterview()) {
                Intent intent = new Intent(getActivity(), FoodDetailsScreen.class);
                intent.putExtra("foodValue", foodValueTextView.getText().toString().trim());
                startActivityForResult(intent, 121);
            }

        });

        rel5.setOnClickListener(view -> {
            /*if (addYourFlightTextView.getVisibility() == View.VISIBLE) {
                Intent intent = new Intent(getActivity(), FlightWeekV1.class);
                startActivityForResult(intent, 122);
            }*/
            if (isCompleteInterview()) {
                Intent intent = new Intent(getActivity(), FlightDetailsScreen.class);
                startActivityForResult(intent, 122);
            }


            /*Intent intent = new Intent(getActivity(), FlightControlV1.class);
            intent.putExtra("isUpdateBoarding", true);
            startActivity(intent);*/
        });

        myactions.setOnClickListener(view -> {
            /*boolean isFirstActionClick = LutaPreferences.getInstance().getPref().getBoolean("isFirstActionClick", false);
            if (!isFirstActionClick) {
                LutaPreferences.getInstance().getEditor().putBoolean("isFirstActionClick", true).apply();

                AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
                builder.setMessage(getString(R.string.my_actions_plant_trees))
                        .setCancelable(false)
                        .setPositiveButton("Okay", (dialog, id) -> {
                            dialog.dismiss();

                            performClick();
                        });
                AlertDialog alert = builder.create();
                alert.show();
            } else {*/
            if (isCompleteInterview()) {
                performClick();
            }

            // }
        });

        /*furnaceImageView.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), FurnaceControlV1.class);
            intent.putExtra("isUpdateIntro", true);
            intent.putExtra("furnaceUpdateModel", furnaceAuditModel);
            startActivityForResult(intent, 133);
        });

        acImageView.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ACControlV1.class);
            intent.putExtra("isUpdateIntro", true);
            intent.putExtra("acUpdateModel", airConditionAuditModel);
            startActivityForResult(intent, 134);
        });*/
    }

    private boolean isCompleteInterview() {
        boolean furnaceAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.furnaceAdded, false);
        boolean acAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.acAdded, false);
        boolean dailyGhgAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.dailyGhgAdded, false);
        boolean flightAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.flightAdded, false);
        boolean foodAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.foodAdded, false);
        boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);

        if (!userInfoAdded) {
            Intent intent = new Intent(getActivity(), UserInformationScreen.class);
            startActivity(intent);
            return false;
        }

        if (!furnaceAdded) {
            Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
            startActivity(intent);
            return false;

        }

        if (!acAdded) {
            Intent intent = new Intent(getActivity(), ACControlV1.class);
            startActivity(intent);
            return false;
        }

        if (!dailyGhgAdded) {
            Intent intent = new Intent(getActivity(), DailyGHGV1.class);
            startActivity(intent);
            return false;
        }

        if (!foodAdded) {
            Intent intent = new Intent(getActivity(), FoodControlV1.class);
            startActivity(intent);
            return false;
        }
        return true;
    }

    public void setData(ArrayList<YeartodateModel> yeartodateModels) {
        if (yeartodateModels.size() > 0) {
            yeartodateModel = yeartodateModels.get(0);
        }
        setData();
    }

    public void setUser(UserModel userModel) {
        this.userModel = userModel;
        setData();
    }

    public void setFurnace(FurnaceAuditModel furnaceAuditModel) {
        this.furnaceAuditModel = furnaceAuditModel;

        /*if (furnaceAuditModel != null && furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
            furnaceImageView.setVisibility(View.VISIBLE);
        } else {
            furnaceImageView.setVisibility(View.GONE);
        }*/
        furnaceImageView.setVisibility(View.VISIBLE);
        setData();
    }

    public void setAc(AirConditionAuditModel airConditionAuditModel) {
        this.airConditionAuditModel = airConditionAuditModel;

        /*if (airConditionAuditModel != null && airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
            acImageView.setVisibility(View.VISIBLE);
        }else if (airConditionAuditModel != null && airConditionAuditModel.user_control_ac.equalsIgnoreCase("2")) {
            rel2.setVisibility(View.GONE);
            RelativeLayout.LayoutParams linearParams = new RelativeLayout.LayoutParams(
                    new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            dpToPx(95, getActivity())));
            linearParams.setMargins(dpToPx(22, getActivity()), dpToPx(20, getActivity()), dpToPx(22, getActivity()), dpToPx(90, getActivity()));
            linearParams.addRule(RelativeLayout.BELOW, R.id.rel5);

            rel1.setLayoutParams(linearParams);
            rel1.requestLayout();
        } else {
            acImageView.setVisibility(View.GONE);
        }*/
        acImageView.setVisibility(View.VISIBLE);
        setData();
    }

    public void setVisibilityFood(ArrayList<FoodModel> foodModels) {
        /*if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {
            if (foodModels.size() == 0) {
                addYourFoodTextView.setVisibility(View.VISIBLE);
            } else {
                FoodModel foodModel = foodModels.get(foodModels.size() - 1);
                if (checkTime(foodModel.creationTimestamp)) {
                    addYourFoodTextView.setVisibility(View.VISIBLE);
                } else {
                    addYourFoodTextView.setVisibility(View.GONE);
                }
            }
        } else {
            addYourFoodTextView.setVisibility(View.GONE);
        }*/

        /*if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {
            if (foodModels.size() == 0) {
                addYourFoodTextView.setVisibility(View.VISIBLE);
            } else {
                FoodModel foodModel = foodModels.get(foodModels.size() - 1);
                if (DateUtils.isToday(foodModel.creationTimestamp)) {
                    addYourFoodTextView.setVisibility(View.GONE);
                } else {
                    addYourFoodTextView.setVisibility(View.VISIBLE);
                }
            }
        } else {
            addYourFoodTextView.setVisibility(View.GONE);
        }*/
    }

    public void setVisibilityFlight(ArrayList<FlightModel> flightModels) {
        /*if (userModel != null && userModel.air_travel_every_year.equalsIgnoreCase("1")) {
            if (flightModels.size() == 0) {
                addYourFlightTextView.setVisibility(View.VISIBLE);
            } else {
                FlightModel flightModel = flightModels.get(flightModels.size() - 1);
                if (checkTime(flightModel.creationTimestamp)) {
                    addYourFlightTextView.setVisibility(View.VISIBLE);
                } else {
                    addYourFlightTextView.setVisibility(View.GONE);
                }
            }
        } else {
            addYourFlightTextView.setVisibility(View.GONE);
        }*/

        /*if (userModel != null && userModel.air_travel_every_year.equalsIgnoreCase("1")) {

            long l = LutaPreferences.getInstance().getPref().getLong(Commons.flighDate, 0);

            if (!DateUtils.isToday(l)) {
                if (flightModels.size() == 0) {
                    addYourFlightTextView.setVisibility(View.VISIBLE);
                } else {
                    FlightModel flightModel = flightModels.get(flightModels.size() - 1);
                    if (DateUtils.isToday(flightModel.creationTimestamp)) {
                        addYourFlightTextView.setVisibility(View.GONE);
                    } else {
                        addYourFlightTextView.setVisibility(View.VISIBLE);
                    }
                }
            } else {
                addYourFlightTextView.setVisibility(View.GONE);
            }

        } else {
            addYourFlightTextView.setVisibility(View.GONE);
        }*/
    }

    public void setVisibilityForFoodFLight(ArrayList<FoodModel> foodModels, ArrayList<FlightModel> flightModels) {
        /*setVisibilityFood(foodModels);
        setVisibilityFLight(flightModels);*/

        /*if (checkTime()) {
            setVisibilityFood(foodModels);

            setVisibilityFlight(flightModels);
        } else {
            addYourFlightTextView.setVisibility(View.GONE);
            addYourFoodTextView.setVisibility(View.GONE);
        }*/
        setData();
    }

    public void setCarbonNeutral(CarbonNeutralModel carbonNeutralModel) {
        this.carbonNeutralModel = carbonNeutralModel;
        setData();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 133 && resultCode == Activity.RESULT_OK) {
            //Refresh

            ((RBCHomeScreen) getActivity()).getFurnaceAudit(getActivity(), "furnaceAudit");
        } else if (requestCode == 134 && resultCode == Activity.RESULT_OK) {
            ((RBCHomeScreen) getActivity()).getAirConditionAudit(getActivity(), "acAuditUpdate");
        } else if (requestCode == 121 && resultCode == Activity.RESULT_OK) {
            //addYourFoodTextView.setVisibility(View.GONE);
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            ((RBCHomeScreen) requireActivity()).getUserDetailsById(getActivity(), userId, UsergetApi);
            ((RBCHomeScreen) requireActivity()).getFood(getActivity(), Commons.getFoodRefresh);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 122 && resultCode == Activity.RESULT_OK) {
            //addYourFlightTextView.setVisibility(View.GONE);
            ((RBCHomeScreen) requireActivity()).getFlightAudit(getActivity(), Commons.getFlightRefresh);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 128 && resultCode == Activity.RESULT_OK) {
            if (data != null) {
                boolean isFurnace = data.getBooleanExtra("isFurnace", false);
                boolean isAc = data.getBooleanExtra("isAc", false);

                if (isAc) {
                    airConditionAuditModel = data.getParcelableExtra("airConditionAuditModel");
                    ((RBCHomeScreen) requireActivity()).airConditionAuditModel = airConditionAuditModel;
                }

                if (isFurnace) {
                    furnaceAuditModel = data.getParcelableExtra("furnaceAuditModel");
                    ((RBCHomeScreen) requireActivity()).furnaceAuditModel = furnaceAuditModel;
                }

                if (isFurnace || isAc) {
                    yeartodateModel = data.getParcelableExtra("yeartodateModel");
                    ((RBCHomeScreen) requireActivity()).yeartodateModel = yeartodateModel;
                    ((RBCHomeScreen) requireActivity()).updateHomeScreen(yeartodateModel);
                    setData();
                }
            }
        }
    }

    private void setData() {
        double valueEstimatedGhgFurnace = 0;
        if (yeartodateModel != null) {
            valueEstimatedGhgFurnace = yeartodateModel.furance_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.furance_co2_consumption);
        }

        double valueEstimatedGhgAC = 0;
        if (yeartodateModel != null) {
            valueEstimatedGhgAC = yeartodateModel.ac_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.ac_co2_consumption);
        }

        double averageValue = 0;
        if (yeartodateModel != null) {
            averageValue = yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption);
        }

        double foodValue = 0;
        if (yeartodateModel != null) {
            foodValue = yeartodateModel.food_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.food_co2_consumption);
        }

        double flightValue = 0;
        if (yeartodateModel != null) {
            flightValue = yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.air_travel_co2_consumption);
        }

        double totalImpact = getNetImpact();
        if (yeartodateModel != null) {
            netImpact = totalImpact - Double.parseDouble(yeartodateModel.tree_saving);
            netImpactTextView.setText((int) Math.ceil((netImpact)) + getActivity().getString(R.string.kg));
        } else {
            netImpactTextView.setText("0.0" + getActivity().getString(R.string.kg));
        }

        if (carbonNeutralModel != null &&
                carbonNeutralModel.footprint != 0) {
            footPrint = carbonNeutralModel.footprint;
            DecimalFormat df = new DecimalFormat("#.##");
            String formattedValue = df.format(footPrint);
            footPrint = Double.parseDouble(formattedValue);

            if (carbonNeutralModel.averageimpact != 0) {
                String averageImpactValue = df.format(carbonNeutralModel.averageimpact);
                averageimpact = Double.parseDouble(averageImpactValue);
            }
        }
        totalImpactTextView.setText((int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg));

        furnaceValueTextView.setText((int) Math.ceil(valueEstimatedGhgFurnace) + getActivity().getString(R.string.kg));
        acValueTextView.setText((int) Math.ceil(valueEstimatedGhgAC) + getActivity().getString(R.string.kg));
        foodValueTextView.setText((int) Math.ceil(foodValue) + getActivity().getString(R.string.kg));
        flightValueTextView.setText((int) Math.ceil(flightValue) + getActivity().getString(R.string.kg));
        dailyValueTextView.setText((int) Math.ceil(averageValue) + getActivity().getString(R.string.kg));
        carbonValueTextView.setText(footPrint + getActivity().getString(R.string.kg));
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

    private void performClick() {

        Intent intent = new Intent(getActivity(), ImpactMyActionsScreen.class);
        intent.putExtra("yeartodateModel", yeartodateModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("netImpact", netImpact);
        intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
        intent.putExtra("refreshUser", refreshUser);
        startActivityForResult(intent, 128);

        refreshUser = false;
    }
}