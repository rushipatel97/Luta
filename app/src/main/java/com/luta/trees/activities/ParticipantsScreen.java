package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterChallenges;
import com.luta.trees.adapters.AdapterParticipants;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class ParticipantsScreen extends BaseActivity implements ResponseInterface {
    private RecyclerView participantsRv;
    TextView noDataTextView;
    private SegmentedButtonGroup tabsView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_participants_screen);
        init();

    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        participantsRv = findViewById(R.id.participantsRv);
        noDataTextView = findViewById(R.id.noDataTextView);
        tabsView = findViewById(R.id.tabsView);
        tabsView.setPosition(0, true);
        tabsView.setOnPositionChangedListener(position -> {
            if (position == 0) {
                noDataTextView.setVisibility(View.VISIBLE);
                participantsRv.setVisibility(View.GONE);
                noDataTextView.setText(getString(R.string.str_no_data_found));
            } else {
                noDataTextView.setVisibility(View.GONE);
                participantsRv.setVisibility(View.VISIBLE);
                int challengeId = getIntent().getIntExtra("challengeId", 0);

                getParticipants(this, challengeId, "getParticipants");
            }
        });
        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getParticipants")) {
            ArrayList<UserModel> participantListModel = UserModel.getUserModelList3(jsonElement);
            if (participantListModel.isEmpty()) {
                noDataTextView.setVisibility(View.VISIBLE);
                noDataTextView.setText(getString(R.string.str_no_participants));
            } else {
                AdapterParticipants adapterParticipants = new AdapterParticipants(this, participantListModel);
                participantsRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
                participantsRv.setAdapter(adapterParticipants);
            }
        }
    }
}