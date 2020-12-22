package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.activities.Deals;
import com.luta.activities.WebViewActivity;
import com.luta.adapters.AdapterResources;
import com.luta.models.DealsModel;
import com.luta.models.NewsLetterModel;

import java.util.ArrayList;

public class Resources extends Fragment {

    // private RecyclerView recyclerView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_store, container, false);

        //recyclerView = view.findViewById(R.id.resourcesRecyclerView);

        RelativeLayout storeRelativeLayout = view.findViewById(R.id.storeRelativeLayout);
        RelativeLayout dealsPromotions = view.findViewById(R.id.dealsPromotions);

        dealsPromotions.setOnClickListener(view1 -> {
            Intent intent = new Intent(getActivity(), Deals.class);
            startActivity(intent);
        });

        storeRelativeLayout.setOnClickListener(view1 -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("url", "https://lutaapp.myshopify.com");
            intent.putExtra("webview", 6);
            startActivity(intent);
        });

        return view;
    }

    /*public void setAdapter(ArrayList<DealsModel> newsLetterModels) {

        AdapterResources adapterResources = new AdapterResources(getActivity(), newsLetterModels);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(adapterResources);
    }*/
}