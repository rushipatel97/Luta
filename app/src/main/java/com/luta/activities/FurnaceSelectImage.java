package com.luta.activities;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class FurnaceSelectImage extends AppCompatActivity {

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

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        furnaceInfoIconMid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(FurnaceSelectImage.this,1 );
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
                showDialog(FurnaceSelectImage.this,0);
            }
        });

    }

    public void showDialog(Activity activity, int i) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.activity_popup_info);

        final TextView cancel = dialog.findViewById(R.id.cancelText);
        final ImageView imageView1 = dialog.findViewById(R.id.imageView);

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
        } else
            imageView1.setImageResource((R.drawable.high_efficiency_description));

        dialog.show();
    }

}
