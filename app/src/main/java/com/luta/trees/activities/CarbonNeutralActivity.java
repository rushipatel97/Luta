package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.trees.R;

public class CarbonNeutralActivity extends AppCompatActivity {
    String carbonImpact = "";
    int treeToCarbonNeutral = 0;
    String averageimpact = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carbon_neutral);
        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView carbonNeutralImageView = findViewById(R.id.carbonNeutralImageView);
        TextView carbonFootPrintTextView = findViewById(R.id.carbonFootPrintTextView);
        TextView treeCountNeutralTextView = findViewById(R.id.treeCountNeutralTextView);
        TextView carbonNeutralInfoTv2 = findViewById(R.id.carbonNeutralInfoTv2);
        TextView carbonNeutralInfoTv3 = findViewById(R.id.carbonNeutralInfoTv3);

        backIcon.setOnClickListener(view -> finish());
        carbonImpact = getIntent().getStringExtra("footprint");
        treeToCarbonNeutral = getIntent().getIntExtra("treetocarbonneutral", 0);
        averageimpact = getIntent().getStringExtra("averageimpact");
        carbonFootPrintTextView.setText(getString(R.string.str_your_carbon_impact_is) + carbonImpact + getString(R.string.str_kg));
        treeCountNeutralTextView.setText(getString(R.string.str_plant2) + treeToCarbonNeutral + getString(R.string.str_tree_s_to_offset_your_carbon_impact));
        carbonNeutralInfoTv2.setText(getString(R.string.str_your_average_footprint_is_of) + carbonImpact + getString(R.string.str_kg_annually));
        carbonNeutralInfoTv3.setText(getString(R.string.str_community_hub_average_footprint_is_of) + averageimpact + getString(R.string.str_kg_annually));

        if (treeToCarbonNeutral > 0) {
            carbonNeutralImageView.setVisibility(View.VISIBLE);
        } else {
            carbonNeutralImageView.setVisibility(View.GONE);
        }
        carbonNeutralImageView.setOnClickListener(view -> {
            Intent intent = new Intent(this, DonationsScreen.class);
            intent.putExtra("treeToCarbonNeutral", treeToCarbonNeutral);
            startActivity(intent);
        });
    }
}