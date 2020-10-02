package com.luta.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class FurnaceSelectImage extends AppCompatActivity {
    private RelativeLayout standardEffeciencyView, midEfficiencyView, hignEfficiencyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_select_image);

        setIdsAndClicks();
    }

    private void setIdsAndClicks() {

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView furnaceInfoIconHigh = findViewById(R.id.furnaceInfoIconHigh);
        ImageView furnaceInfoIconMid = findViewById(R.id.furnaceInfoIconMid);
        ImageView furnaceInfoIconStandard = findViewById(R.id.furnaceInfoIconStandard);
        TextView getReportButton = findViewById(R.id.getReportButton);
        standardEffeciencyView = findViewById(R.id.standardEffeciencyView);
        midEfficiencyView = findViewById(R.id.midEfficiencyView);
        hignEfficiencyView = findViewById(R.id.hignEfficiencyView);


        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        getReportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FurnaceSelectImage.this, EnergyReport.class);
                startActivity(intent);
            }
        });

        furnaceInfoIconMid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(FurnaceSelectImage.this, 1);
            }
        });

        furnaceInfoIconHigh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(FurnaceSelectImage.this, 2);
            }
        });

        furnaceInfoIconStandard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(FurnaceSelectImage.this, 0);
            }
        });

        standardEffeciencyView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setViewBackground(0);
            }
        });

        midEfficiencyView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setViewBackground(1);
            }
        });

        hignEfficiencyView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setViewBackground(2);
            }
        });

    }

    private void setViewBackground(int j) {
        standardEffeciencyView.setBackgroundResource(R.drawable.grey_box);
        midEfficiencyView.setBackgroundResource(R.drawable.grey_box);
        hignEfficiencyView.setBackgroundResource(R.drawable.grey_box);

        if (j == 0) {
            standardEffeciencyView.setBackgroundResource(R.drawable.unselected_button);
        } else if (j == 1) {
            midEfficiencyView.setBackgroundResource(R.drawable.unselected_button);
        } else if (j == 2) {
            hignEfficiencyView.setBackgroundResource(R.drawable.unselected_button);
        }

    }


    public void showDialog(Activity activity, int i) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.activity_popup_info);

        final ImageView cancel = dialog.findViewById(R.id.cancelIcon);
        ImageView imageView1 = dialog.findViewById(R.id.imageView);

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        if (i == 0) {
            imageView1.setImageResource((R.drawable.standard_efficiency_description));
        } else if (i == 1) {
            imageView1.setImageResource((R.drawable.mid_efficiency_description));
        } else if (i == 2) {
            imageView1.setImageResource((R.drawable.high_efficiency_description));
        }

        dialog.show();
    }

}
