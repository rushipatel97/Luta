package com.luta.fragments;

import static com.luta.utils.Commons.showSnackbar;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.luta.R;
import com.luta.activities.AskQuestionScreenV2;
import com.luta.activities.BottomNavigation;
import com.luta.activities.TrendingHashTagQuestions;
import com.luta.adapters.AdapterFeedQAndA;
import com.luta.models.QuestionModel;
import com.luta.models.TrendingHashTagModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class AskV1 extends Fragment {

    private View view;
    private RecyclerView recyclerView;
    private UserModel userModel;
    private ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private ArrayList<TrendingHashTagModel> trendingHashTagModels = new ArrayList<>();
    private ChipGroup chipGroup;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.activity_questions_v1, container, false);

        setids();
        return view;
    }

    private void setids() {
        recyclerView = view.findViewById(R.id.recyclerView);
        TextView askButton = view.findViewById(R.id.askButton);
        chipGroup = view.findViewById(R.id.chipGroup);

        askButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(getActivity(), getString(R.string.login_first_t), false);
                return;
            }

            Intent intent = new Intent(getActivity(), AskQuestionScreenV2.class);
            intent.putExtra("userModel", userModel);
            requireActivity().startActivityForResult(intent, 112);
        });
    }

    public void setAdapter(ArrayList<QuestionModel> questionModels, UserModel userModel) {
        this.userModel = userModel;

        if (questionModels.size() > 0) {
            questionModels.add(1, new QuestionModel());
        }

        this.questionModels = questionModels;

        ((BottomNavigation) requireActivity()).usersuggestion(getActivity(), "usersuggestion");
    }

    public void setConnections(ArrayList<UserModel> connectionsList) {
        AdapterFeedQAndA adapterAskLutaCommunity = new AdapterFeedQAndA(getActivity(), questionModels, true);
        adapterAskLutaCommunity.connectionsList = connectionsList;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(adapterAskLutaCommunity);
    }

    public void setTrending(ArrayList<TrendingHashTagModel> trendingHashTagModels) {
        this.trendingHashTagModels = trendingHashTagModels;

        Typeface typeface = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            typeface = requireActivity().getResources().getFont(R.font.poppins_medium);
        }

        chipGroup.removeAllViews();
        chipGroup.removeAllViewsInLayout();

        for (int i = 0; i < trendingHashTagModels.size(); i++) {
            TextView textView = new TextView(getActivity());
            textView.setText(trendingHashTagModels.get(i).hashtag);
            textView.setBackground(getActivity().getDrawable(R.drawable.chip_background));
            textView.setPadding(15, 10, 15, 10);
            textView.setTextSize(13);
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
            textView.setTextColor(Color.parseColor("#006AC3"));

            textView.setOnClickListener(view -> {
                Intent intent = new Intent(getActivity(), TrendingHashTagQuestions.class);
                intent.putExtra("hashtag", textView.getText().toString().trim());
                startActivity(intent);
            });
            chipGroup.addView(textView);
        }
    }

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);

        if (menuVisible && isVisible()) {
            if (trendingHashTagModels == null || trendingHashTagModels.size() == 0) {
                ((BottomNavigation) requireActivity()).gettrendinghashtag(getActivity(), "hashTagsList");
            }
        }
    }
}
