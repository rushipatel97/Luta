package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class CreateHeatCoolActivity2 extends BaseActivity {
    private int fromWhichScreen = 0;
    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    private TextView headerTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_heat_cool2);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        TextView option1Button = findViewById(R.id.option1Button);
        TextView option2Button = findViewById(R.id.option2Button);
        TextView option3Button = findViewById(R.id.option3Button);
        TextView titleTv = findViewById(R.id.titleTv);
        TextView subTitleTv = findViewById(R.id.subTitleTv);

        headerTv = findViewById(R.id.headerTv);

        backIcon.setOnClickListener(v -> {
            finish();
        });
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
            option1Button.setText(getResources().getString(R.string.str_know_more_about_heat_pumps));
            option2Button.setText(getResources().getString(R.string.str_know_more_about_incentives));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
            option1Button.setText(getResources().getString(R.string.str_know_more_about_solar));
            option2Button.setText(getResources().getString(R.string.str_know_more_about_incentives_solar));
            titleTv.setText(getResources().getString(R.string.str_recommendation_info_solar));
            subTitleTv.setText(getResources().getString(R.string.str_create_view_info2_solar));
        } else if (fromWhichScreen == 2) {
            option1Button.setVisibility(View.GONE);
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
            option2Button.setText(getResources().getString(R.string.str_learn_about_ev));
            option3Button.setText(getResources().getString(R.string.str_learn_about_incentives));
            titleTv.setText(getResources().getString(R.string.str_recommendation_info_ev));
            subTitleTv.setText(getResources().getString(R.string.str_create_view_info2_ev));
        }
    }
}