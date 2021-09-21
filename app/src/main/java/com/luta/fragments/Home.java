package com.luta.fragments;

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
import com.luta.activities.BottomNavigation;
import com.luta.activities.EnergyReport;
import com.luta.activities.FurnaceAddress;
import com.luta.activities.RewardsScreen;
import com.luta.activities.SelectYourCar;
import com.luta.activities.WebViewActivity;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.NrCanAutoMobileAuditModel;

import static com.luta.utils.Commons.showSnackbar;

public class Home extends Fragment {

    private View view;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    ImageView editFurnaceIcon, centralAcEditIcon, autoMobileEditIcon;
    public TextView furnaceText, furnaceReportAuditText, centralAcText, centralAcTextReportAuditText, automobileText, automobileAuditReportText;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home, container, false);

        setIds();

        return view;
    }

    private void setIds() {
        RelativeLayout furnaceView = view.findViewById(R.id.furnaceView);
        RelativeLayout centralAcView = view.findViewById(R.id.centralAcView);
        RelativeLayout automobileView = view.findViewById(R.id.automobileView);
        RelativeLayout dailyGHGView = view.findViewById(R.id.dailyGHGView);
        RelativeLayout viewGHGCoinsView = view.findViewById(R.id.viewGHGCoinsView);
        RelativeLayout dealsPromotions = view.findViewById(R.id.dealsPromotions);
        RelativeLayout qaView = view.findViewById(R.id.qaView);
        RelativeLayout plantLutaTrees = view.findViewById(R.id.plantLutaTrees);

        editFurnaceIcon = view.findViewById(R.id.editFurnaceIcon);
        centralAcEditIcon = view.findViewById(R.id.centralAcEditIcon);
        autoMobileEditIcon = view.findViewById(R.id.autoMobileEditIcon);

        furnaceText = view.findViewById(R.id.furnaceText);
        furnaceReportAuditText = view.findViewById(R.id.furnaceReportAuditText);
        centralAcText = view.findViewById(R.id.centralAcText);
        centralAcTextReportAuditText = view.findViewById(R.id.centralAcTextReportAuditText);
        automobileText = view.findViewById(R.id.automobileText);
        automobileAuditReportText = view.findViewById(R.id.automobileAuditReportText);

        furnaceText.setText(getString(R.string.start_your_text));
        furnaceReportAuditText.setText(getString(R.string.furnace_audit_text));
        centralAcText.setText(getString(R.string.start_your_text));
        centralAcTextReportAuditText.setText(getString(R.string.central_ac_audit_text));
        automobileText.setText(getString(R.string.start_your_text));
        automobileAuditReportText.setText(getString(R.string.automobile_audit_textt));

        plantLutaTrees.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 21);
            startActivity(intent);
        });

        qaView.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setTab(3);
                ((BottomNavigation) getActivity()).setTitleTextAndIcons(3);
            }
        });

        dealsPromotions.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setTab(4);
                ((BottomNavigation) getActivity()).setTitleTextAndIcons(4);
            }
        });

        editFurnaceIcon.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), FurnaceAddress.class);
            intent = getIntent(intent);
            startActivity(intent);
        });

        centralAcEditIcon.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), FurnaceAddress.class);
            intent = getIntent(intent);
            intent.putExtra("isAcAudit", true);
            startActivity(intent);
        });

        autoMobileEditIcon.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), SelectYourCar.class);
            intent = getIntent(intent);
            intent.putExtra("automobileId", autoMobileAuditModel.id);
            intent.putExtra("isFromEdit", true);
            startActivity(intent);
        });

        furnaceView.setOnClickListener(view -> {
            if (isFuranceAdded) {
                startActivity(setIntent(1));
                return;
            }
            Intent intent = new Intent(getActivity(), FurnaceAddress.class);
            intent = getIntent(intent);
            startActivity(intent);
        });

        centralAcView.setOnClickListener(view -> {
            if (isAirConditionAdded) {
                startActivity(setIntent(2));
                return;
            }
            Intent intent = new Intent(getActivity(), FurnaceAddress.class);
            intent = getIntent(intent);
            intent.putExtra("isAcAudit", true);
            startActivity(intent);
        });

        automobileView.setOnClickListener(view -> {
            if (isAutoMobileAdded) {
                startActivity(setIntent(3));
                return;
            }
            Intent intent = new Intent(getActivity(), SelectYourCar.class);
            intent = getIntent(intent);
            startActivity(intent);
        });

        dailyGHGView.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setTab(2);
                ((BottomNavigation) getActivity()).setTitleTextAndIcons(2);
            }
        });

        viewGHGCoinsView.setOnClickListener(view -> {
            /*if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setTab(3);
                ((BottomNavigation) getActivity()).setTitleTextAndIcons(3);
            }*/
            Intent intent = new Intent(getActivity(), RewardsScreen.class);
            intent = getIntent(intent);
            intent.putExtra("nrCanAutoMobileAuditModel", nrCanAutoMobileAuditModel);
            startActivity(intent);
        });
    }

    public void setView(FurnaceAuditModel furnaceAuditModel, AirConditionAuditModel airConditionAuditModel,
                        AutoMobileAuditModel autoMobileAuditModel, NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel) {

        if (furnaceAuditModel != null) {
            isFuranceAdded = true;
            this.furnaceAuditModel = furnaceAuditModel;
        }

        if (airConditionAuditModel != null) {
            isAirConditionAdded = true;
            this.airConditionAuditModel = airConditionAuditModel;
        }

        if (autoMobileAuditModel != null) {
            isAutoMobileAdded = true;
            this.autoMobileAuditModel = autoMobileAuditModel;
        }

        if (nrCanAutoMobileAuditModel != null) {
            this.nrCanAutoMobileAuditModel = nrCanAutoMobileAuditModel;
        }

        if (isFuranceAdded) {
            furnaceText.setText(getResources().getString(R.string.view_y_t));
            furnaceReportAuditText.setText(getString(R.string.furnace_report_tetx));

            if (editFurnaceIcon.getVisibility() != View.VISIBLE) {
                editFurnaceIcon.setVisibility(View.VISIBLE);
            }

        } else {
            furnaceText.setText(getString(R.string.start_your_text));
            furnaceReportAuditText.setText(getString(R.string.furnace_audit_text));

            if (editFurnaceIcon.getVisibility() != View.GONE) {
                editFurnaceIcon.setVisibility(View.GONE);
            }
        }

        if (isAirConditionAdded) {
            centralAcText.setText(getString(R.string.view_your_text));
            centralAcTextReportAuditText.setText(getString(R.string.central_ac_report_text));

            if (centralAcEditIcon.getVisibility() != View.VISIBLE) {
                centralAcEditIcon.setVisibility(View.VISIBLE);
            }

        } else {
            centralAcText.setText(getString(R.string.start_your_text));
            centralAcTextReportAuditText.setText(getString(R.string.central_ac_audit));

            if (centralAcEditIcon.getVisibility() != View.GONE) {
                centralAcEditIcon.setVisibility(View.GONE);
            }
        }

        if (isAutoMobileAdded) {
            automobileText.setText(getString(R.string.view_your_text));
            automobileAuditReportText.setText(getString(R.string.automobile_audit_texttt));

            if (autoMobileEditIcon.getVisibility() != View.VISIBLE) {
                autoMobileEditIcon.setVisibility(View.VISIBLE);
            }

        } else {
            automobileText.setText(getString(R.string.start_your_text));
            automobileAuditReportText.setText(getString(R.string.automobile_text));

            if (autoMobileEditIcon.getVisibility() != View.GONE) {
                autoMobileEditIcon.setVisibility(View.GONE);
            }
        }
    }

    private Intent setIntent(int i) {
        Intent intent = new Intent(getActivity(), EnergyReport.class);
        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        intent.putExtra("whichView", i);
        if (i == 1) {
            intent.putExtra("furanceshow", true);
        } else if (i == 2) {
            intent.putExtra("acaudit", true);
        } else {
            intent.putExtra("showAuto", true);
        }
        return intent;
    }

    private Intent getIntent(Intent intent) {
        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }
}