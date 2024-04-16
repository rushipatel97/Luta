package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.getAllActivityApi;
import static com.luta.trees.utils.Commons.getSystemLanguage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterAccountActivity;
import com.luta.trees.adapters.AdapterContests;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ContestModel;
import com.luta.trees.models.GetAllActivityAndGetEarningModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;

import java.util.ArrayList;

public class ContestsScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView activeRecyclerView;
    private RecyclerView pastRecyclerView;
    private RecyclerView futureRecyclerView;
    private TextView futurenodataTextView;
    private TextView pastnodataTextView;
    private TextView activenodataTextView;
    private ProgressDialog progressDialog;
    private ImageView currentRightArrowIv;
    private ImageView pastRightArrowIv;
    private ImageView futureRightArrowIv;
    private int apiCount = 0;
    private RelativeLayout topRelativeLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contests_screen);
        setIds();
    }

    private void setIds() {
        ImageView backButton = findViewById(R.id.backIcon);
        backButton.setOnClickListener(view -> finish());
        topRelativeLayout = findViewById(R.id.topRelativeLayout);
        String systemLanguage = getSystemLanguage();
        if (systemLanguage.equalsIgnoreCase("fr")) {
            int heightInPixels = Commons.dpToPixels(125, this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) topRelativeLayout.getLayoutParams();
            layoutParams.height = heightInPixels;
            topRelativeLayout.setLayoutParams(layoutParams);
        }
        View currentContests = findViewById(R.id.currentContests);
        View upcomingContests = findViewById(R.id.upcomingContests);
        View pastContests = findViewById(R.id.pastContests);
        activeRecyclerView = currentContests.findViewById(R.id.recyclerView);
        futureRecyclerView = upcomingContests.findViewById(R.id.recyclerView);
        pastRecyclerView = pastContests.findViewById(R.id.recyclerView);
        TextView currentTextView = currentContests.findViewById(R.id.textView);
        TextView futureTextView = upcomingContests.findViewById(R.id.textView);
        TextView pastTextView = pastContests.findViewById(R.id.textView);
        TextView youHaveText = findViewById(R.id.youHaveText);
        futurenodataTextView = upcomingContests.findViewById(R.id.nodataTextView);
        pastnodataTextView = pastContests.findViewById(R.id.nodataTextView);
        activenodataTextView = currentContests.findViewById(R.id.nodataTextView);
        //LinearLayoutCompat howToPlayButton = findViewById(R.id.howToPlay);
        ImageView howToPlayImageView = findViewById(R.id.howToPlayImageView);
        currentRightArrowIv = currentContests.findViewById(R.id.rightArrowIv);
        futureRightArrowIv = upcomingContests.findViewById(R.id.rightArrowIv);
        pastRightArrowIv = pastContests.findViewById(R.id.rightArrowIv);

        String userName = LutaPreferences.getInstance().getPref().getString(Commons.userName, "");

        youHaveText.setText(getString(R.string.str_hey)+" " + userName + getString(R.string.str_let_s_play));
        currentTextView.setText(getString(R.string.str_ongoing));
        futureTextView.setText(getString(R.string.str_upcoming));
        pastTextView.setText(getString(R.string.str_past));

        progressDialog = ProgressDialog.show(this);

        getActiveContest(this, "activeContest");
        getPastContest(this, "pastContest");
        getFutureContest(this, "futureContest");

        howToPlayImageView.setOnClickListener(v -> {
            Intent intent = new Intent(this, ContestInstructionsScreen.class);
            intent.putExtra("webview", 24);
            startActivity(intent);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("activeContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                activenodataTextView.setVisibility(View.VISIBLE);
            }

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 1);
            activeRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            activeRecyclerView.setAdapter(adapterContests);

            if (contestModels.size() > 1) {
                currentRightArrowIv.setVisibility(View.VISIBLE);
            }

            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("pastContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                pastnodataTextView.setVisibility(View.VISIBLE);
            }

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 2);
            pastRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            pastRecyclerView.setAdapter(adapterContests);

            if (contestModels.size() > 1) {
                pastRightArrowIv.setVisibility(View.VISIBLE);
            }

            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("futureContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                futurenodataTextView.setVisibility(View.VISIBLE);
            }

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 3);
            futureRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            futureRecyclerView.setAdapter(adapterContests);

            if (contestModels.size() > 1) {
                futureRightArrowIv.setVisibility(View.VISIBLE);
            }

            dismissDialog();
        }
    }

    private void dismissDialog() {
        apiCount = apiCount + 1;
        if (apiCount == 3) {
            if (!isFinishing() && !isDestroyed() && progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
        }
    }
}