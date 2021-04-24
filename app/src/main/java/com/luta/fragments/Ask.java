package com.luta.fragments;

import android.content.Intent;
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

import com.luta.R;
import com.luta.activities.AskQuestionScreen;
import com.luta.adapters.AdapterAskLutaCommunity;
import com.luta.models.QuestionModel;
import com.luta.models.UserModel;

import java.util.ArrayList;

public class Ask extends Fragment {

    private View view;
    private RecyclerView queRecyclerView;
    private UserModel userModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_ask, container, false);

        setids();
        return view;
    }

    private void setids() {
        queRecyclerView = view.findViewById(R.id.queRecyclerView);
        TextView askButton = view.findViewById(R.id.askButton);

        askButton.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AskQuestionScreen.class);
            intent.putExtra("userModel", userModel);
            startActivity(intent);
        });
    }

    public void setAdapter(ArrayList<QuestionModel> questionModels, UserModel userModel) {
        this.userModel = userModel;
        AdapterAskLutaCommunity adapterAskLutaCommunity = new AdapterAskLutaCommunity(getActivity(), questionModels);
        queRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        queRecyclerView.setAdapter(adapterAskLutaCommunity);
    }
}
