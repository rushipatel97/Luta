package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;

public class FurnaceHeatPump extends BaseActivity implements ResponseInterface {
    ImageView backIcon;
    ImageView gasBackupIv;
    ImageView electricBackupIv;
    TextView skipTextView;
    TextView nextButton;
    private int whichIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_heat_pump);
        setIds();
        setClickListener();
    }

    private void setClickListener() {
        backIcon.setOnClickListener(v -> finish());

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        gasBackupIv.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });
        electricBackupIv.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });
        nextButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, DailyGHGV1.class);
            startActivity(intent);
        });
    }

    private void setIds() {
        backIcon = findViewById(R.id.backIcon);
        gasBackupIv = findViewById(R.id.gasBackupIv);
        electricBackupIv = findViewById(R.id.electricBackupIv);
        skipTextView = findViewById(R.id.skipTextView);
        nextButton = findViewById(R.id.nextButton);
    }

    private void setView() {
        gasBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        if (whichIndex == 0) {
            gasBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else {
            electricBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}