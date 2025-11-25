package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.getFlight;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterFlight;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class FlightDetailsScreen extends BaseActivity implements ResponseInterface {

    private UserModel userModel;
    private RecyclerView recyclerView;
    private TextView nodataTextView;
    private AppCompatButton thisweekResponseButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flight_details);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView infoImageView = findViewById(R.id.infoImageView);

        infoImageView.setOnClickListener(view -> {
            showFoodDialogForPopUp();
        });

        nodataTextView = findViewById(R.id.nodataTextView);
        recyclerView = findViewById(R.id.recyclerView);
        thisweekResponseButton = findViewById(R.id.thisweekResponseButton);
        ImageView settingsImageView = findViewById(R.id.settingsImageView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                thisweekResponseButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        settingsImageView.setOnClickListener(view -> {
            showDialogforOptions(this);
        });

        thisweekResponseButton.setOnClickListener(view -> {
            /*Intent intent = new Intent(this, FlightWeekV1.class);
            intent.putExtra("inAppEdit", true);
            startActivityForResult(intent, 121);*/

            Intent intent = new Intent(this, FlightSelectV1.class);
            intent.putExtra("inAppEdit", true);
            startActivityForResult(intent, 121);
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
            getFlightAudit(this, getFlight);
        } else if (apiTag.equalsIgnoreCase(getFlight)) {
            ArrayList<FlightModel> flightModels = FlightModel.getFlight(jsonElement);

            AdapterFlight adapterFood = new AdapterFlight(this, flightModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterFood);

            if (flightModels.size() > 0) {
                nodataTextView.setVisibility(View.GONE);
            } else {
                nodataTextView.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, "getProfile");
        }
    }

    public void showFoodDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_flight_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDialogforOptions(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_options_response);

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView cancelImageView = dialog.findViewById(R.id.cancelImageView);
        View viewLine = dialog.findViewById(R.id.viewLine);

        option2.setVisibility(View.GONE);
        viewLine.setVisibility(View.GONE);

        cancelImageView.setOnClickListener(view -> {
            dialog.dismiss();
        });

        option1.setOnClickListener(view -> {
            dialog.dismiss();

            Intent intent = new Intent(this, FlightControlV1.class);
            intent.putExtra("isUpdateBoarding", true);
            startActivityForResult(intent, 121);
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }
}