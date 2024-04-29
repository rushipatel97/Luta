package com.luta.trees.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterParticipants;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class ParticipantsScreen extends BaseActivity implements ResponseInterface {
    private RecyclerView participantsRv;
    TextView noDataTextView;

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
        SegmentedButtonGroup tabsView = findViewById(R.id.tabsView);
        tabsView.setPosition(0, true);
        tabsView.setOnPositionChangedListener(position -> {
            int challengeId = getIntent().getIntExtra("challengeId", 0);

            if (position == 0) {
                getParticipants(this, challengeId, 0, "getParticipants");
            } else {
                getParticipants(this, challengeId, 1, "getParticipants");
            }
        });
        backIcon.setOnClickListener(v -> finish());
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getParticipants")) {
            ArrayList<UserModel> participantListModel = UserModel.getUserModelList3(jsonElement);
            if (participantListModel.isEmpty()) {
                noDataTextView.setVisibility(View.VISIBLE);
                participantsRv.setVisibility(View.GONE);

                noDataTextView.setText(getString(R.string.str_no_participants));
            } else {
                noDataTextView.setVisibility(View.GONE);
                participantsRv.setVisibility(View.VISIBLE);

                AdapterParticipants adapterParticipants = new AdapterParticipants(this, participantListModel);
                participantsRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
                participantsRv.setAdapter(adapterParticipants);
            }
        }
    }
}