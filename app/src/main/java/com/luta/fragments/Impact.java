package com.luta.fragments;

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

import com.luta.R;
import com.luta.activities.DailyGHGAutomated;
import com.luta.activities.EnergyReport;
import com.luta.activities.FlightWeekV1;
import com.luta.activities.FoodEatV1;
import com.luta.activities.ImpactMyActionsScreen;
import com.luta.activities.RBCHomeScreen;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.FlightModel;
import com.luta.models.FoodModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.UserModel;
import com.luta.models.YeartodateModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;
import java.util.Calendar;

public class Impact extends Fragment {

    private View view;
    private YeartodateModel yeartodateModel;
    private FurnaceAuditModel furnaceAuditModel;
    private AirConditionAuditModel airConditionAuditModel;
    private TextView addYourFlightTextView;
    private TextView addYourFoodTextView;
    private TextView totalImpactTextView;
    private TextView netImpactTextView;
    private TextView furnaceValueTextView;
    private TextView acValueTextView;
    private TextView dailyValueTextView;
    private TextView foodValueTextView;
    private TextView flightValueTextView;
    private double netImpact = 0.0;
    private UserModel userModel;
    private static int IntervalCount = 2;
    private RelativeLayout rel4;
    private RelativeLayout rel5;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_impact_v1, container, false);

        setIds();

        return view;
    }

    private void setIds() {
        ImageView myactions = view.findViewById(R.id.myactions);
        RelativeLayout rel1 = view.findViewById(R.id.rel1);
        RelativeLayout rel2 = view.findViewById(R.id.rel2);
        RelativeLayout rel3 = view.findViewById(R.id.rel3);

        rel4 = view.findViewById(R.id.rel4);
        rel5 = view.findViewById(R.id.rel5);

        addYourFlightTextView = view.findViewById(R.id.addYourFlightTextView);
        addYourFoodTextView = view.findViewById(R.id.addYourFoodTextView);
        totalImpactTextView = view.findViewById(R.id.totalImpactTextView);
        netImpactTextView = view.findViewById(R.id.netImpactTextView);
        furnaceValueTextView = view.findViewById(R.id.furnaceValueTextView);
        acValueTextView = view.findViewById(R.id.acValueTextView);
        dailyValueTextView = view.findViewById(R.id.dailyValueTextView);
        foodValueTextView = view.findViewById(R.id.foodValueTextView);
        flightValueTextView = view.findViewById(R.id.flightValueTextView);

        RelativeLayout rell1 = view.findViewById(R.id.rell1);
        RelativeLayout rell2 = view.findViewById(R.id.rell2);

        rell1.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showDialogForPopUp();
        });

        rell2.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showNetDialogForPopUp();
        });

        rel4.setOnClickListener(view -> {
            if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {
                ((RBCHomeScreen) requireActivity()).showFoodDialogForPopUp();
            }
        });

        rel5.setOnClickListener(view -> {
            if (userModel != null && userModel.air_travel_every_year.equalsIgnoreCase("1")) {
                ((RBCHomeScreen) requireActivity()).showFlightDialogForPopUp();
            }
        });

        rel1.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (((RBCHomeScreen) getActivity()).furnaceAuditModel != null && ((RBCHomeScreen) getActivity()).furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                    Intent intent = new Intent(getActivity(), EnergyReport.class);
                    intent.putExtra("isFuranceAdded", true);
                    intent.putExtra("isAirConditionAdded", false);
                    intent.putExtra("furnaceAuditModel", ((RBCHomeScreen) getActivity()).furnaceAuditModel);
                    intent.putExtra("furanceshow", true);
                    startActivity(intent);
                }
            }
        });

        rel2.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (((RBCHomeScreen) getActivity()).airConditionAuditModel != null && ((RBCHomeScreen) getActivity()).airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
                    Intent intent = new Intent(getActivity(), EnergyReport.class);
                    intent.putExtra("isFuranceAdded", false);
                    intent.putExtra("isAirConditionAdded", true);
                    intent.putExtra("airConditionAuditModel", ((RBCHomeScreen) getActivity()).airConditionAuditModel);
                    intent.putExtra("acaudit", true);
                    startActivity(intent);
                }
            }
        });

        rel3.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), DailyGHGAutomated.class);
            startActivity(intent);
        });

        myactions.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), ImpactMyActionsScreen.class);
            intent.putExtra("yeartodateModel", yeartodateModel);
            intent.putExtra("furnaceAuditModel", furnaceAuditModel);
            intent.putExtra("airConditionAuditModel", airConditionAuditModel);
            intent.putExtra("netImpact", netImpact);
            intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
            startActivityForResult(intent, 128);
        });

        addYourFoodTextView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), FoodEatV1.class);
            startActivityForResult(intent, 121);
        });

        addYourFlightTextView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), FlightWeekV1.class);
            startActivityForResult(intent, 122);
        });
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
        setData();
    }

    public void setAc(AirConditionAuditModel airConditionAuditModel) {
        this.airConditionAuditModel = airConditionAuditModel;
        setData();
    }

    public void setVisibilityForFoodFLight(ArrayList<FoodModel> foodModels, ArrayList<FlightModel> flightModels) {

        if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {
            if (foodModels.size() == 0) {
                addYourFoodTextView.setVisibility(View.VISIBLE);
            } else {
                FoodModel foodModel = foodModels.get(foodModels.size() - 1);
                if (getDaysApi(foodModel.creationTimestamp) > IntervalCount) {
                    addYourFoodTextView.setVisibility(View.VISIBLE);
                } else {
                    addYourFoodTextView.setVisibility(View.GONE);
                }
            }
        } else {
            addYourFoodTextView.setVisibility(View.GONE);
        }

        if (userModel != null && userModel.air_travel_every_year.equalsIgnoreCase("1")) {
            if (flightModels.size() == 0) {
                addYourFlightTextView.setVisibility(View.VISIBLE);
            } else {
                FlightModel flightModel = flightModels.get(flightModels.size() - 1);
                if (getDaysApi(flightModel.creationTimestamp) > IntervalCount) {
                    addYourFlightTextView.setVisibility(View.VISIBLE);
                } else {
                    addYourFlightTextView.setVisibility(View.GONE);
                }
            }
        } else {
            addYourFlightTextView.setVisibility(View.GONE);
        }

        /*if (isFood) {
            if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {
                if (isOnboarding) {
                    addYourFoodTextView.setVisibility(View.VISIBLE);
                } else {
                    this.foodModel = foodModel;
                    if (createTimeStamp == 0) {
                        int days = getDays(isFood);
                        if (days > IntervalCount) {
                            addYourFoodTextView.setVisibility(View.VISIBLE);
                        } else {
                            addYourFoodTextView.setVisibility(View.GONE);
                        }
                    } else {
                        if (getDaysApi(createTimeStamp) > IntervalCount) {
                            addYourFoodTextView.setVisibility(View.VISIBLE);
                        } else {
                            addYourFoodTextView.setVisibility(View.GONE);
                        }
                    }
                }
            } else {
                addYourFoodTextView.setVisibility(View.GONE);
            }
        } else {
            if (userModel != null && userModel.air_travel_every_year.equalsIgnoreCase("1")) {
                if (isOnboarding) {
                    addYourFlightTextView.setVisibility(View.VISIBLE);
                } else {
                    this.flightModel = flightModel;
                    if (createTimeStamp == 0) {
                        int days = getDays(isFood);
                        if (days > IntervalCount) {
                            addYourFlightTextView.setVisibility(View.VISIBLE);
                        } else {
                            addYourFlightTextView.setVisibility(View.GONE);
                        }
                    } else {
                        if (getDaysApi(createTimeStamp) > IntervalCount) {
                            addYourFlightTextView.setVisibility(View.VISIBLE);
                        } else {
                            addYourFlightTextView.setVisibility(View.GONE);
                        }
                    }
                }
            } else {
                addYourFlightTextView.setVisibility(View.GONE);
            }
        }*/
        setData();
    }

    private int getDays(boolean isFood) {
        Calendar cal = Calendar.getInstance();

        long timestamp;
        if (isFood) {
            timestamp = LutaPreferences.getInstance().getPref().getLong(Commons.foodDate, 0);
        } else {
            timestamp = LutaPreferences.getInstance().getPref().getLong(Commons.flighDate, 0);
        }
        long diff = timestamp - cal.getTimeInMillis();
        long seconds = diff / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        //return (int) (hours / 24);
        return (int) (hours);
    }

    private int getDaysApi(long timestamp) {
        Calendar cal = Calendar.getInstance();

        long diff = timestamp - cal.getTimeInMillis();
        long seconds = diff / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        //return (int) (hours / 24);
        return (int) (hours);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode == Activity.RESULT_OK) {
            addYourFoodTextView.setVisibility(View.GONE);
            ((RBCHomeScreen) requireActivity()).getFood(getActivity(), Commons.getFood);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 122 && resultCode == Activity.RESULT_OK) {
            addYourFlightTextView.setVisibility(View.GONE);
            ((RBCHomeScreen) requireActivity()).getFlightAudit(getActivity(), Commons.getFlight);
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

        totalImpactTextView.setText((int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg));

        furnaceValueTextView.setText((int) Math.ceil(valueEstimatedGhgFurnace) + getActivity().getString(R.string.kg));
        acValueTextView.setText((int) Math.ceil(valueEstimatedGhgAC) + getActivity().getString(R.string.kg));
        foodValueTextView.setText((int) Math.ceil(foodValue) + getActivity().getString(R.string.kg));
        flightValueTextView.setText((int) Math.ceil(flightValue) + getActivity().getString(R.string.kg));
        dailyValueTextView.setText((int) Math.ceil(averageValue) + getActivity().getString(R.string.kg));
    }

    private Double getNetImpact() {
        if (yeartodateModel != null) {
            double acSavings = 0;
            double furnaceSavings = 0;
            double treeSavings = 0;
            double foodSavings = 0;
            double flightSavings = 0;

            if (!yeartodateModel.ac_co2_consumption.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_co2_consumption);
            }

            if (!yeartodateModel.furance_co2_consumption.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furance_co2_consumption);
            }

            if (!yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption);
            }

            if (!yeartodateModel.food_co2_consumption.equalsIgnoreCase("")) {
                foodSavings = Double.parseDouble(yeartodateModel.food_co2_consumption);
            }

            if (!yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("")) {
                flightSavings = Double.parseDouble(yeartodateModel.air_travel_co2_consumption);
            }

            return acSavings + furnaceSavings + treeSavings + foodSavings + flightSavings;
        }
        return 0.0;
    }
}