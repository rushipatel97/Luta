package com.luta.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.models.NewsLetterModel;

import java.util.ArrayList;
import com.luta.activities.AccountActivityRewards;
import com.luta.adapters.AdapterAccountActivity;
import com.luta.adapters.AdapterResources;

public class Resources extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_resources, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.resourcesRecyclerView);

        AdapterResources adapterResources = new AdapterResources(getActivity());
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(getActivity());
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterResources);

        return view;
    }

    public void setAdapter(ArrayList<NewsLetterModel> newsLetterModels){

    }
}