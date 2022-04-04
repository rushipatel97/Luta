package com.luta.carbon.calculator.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.RBCHomeScreen;

public class Resources extends Fragment {

    // private RecyclerView recyclerView;
    public WebView myWebView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_store, container, false);

        myWebView = view.findViewById(R.id.webView);

        //recyclerView = view.findViewById(R.id.resourcesRecyclerView);

      /*  RelativeLayout storeRelativeLayout = view.findViewById(R.id.storeRelativeLayout);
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
        });*/

        myWebView.setWebViewClient(new WebViewClient() {
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return false; // then it is not handled by default action
            }
        });

        myWebView.getSettings().setJavaScriptEnabled(true);
        myWebView.loadUrl("https://lutaapp.myshopify.com");

        return view;
    }

    /*public void setAdapter(ArrayList<DealsModel> newsLetterModels) {

        AdapterResources adapterResources = new AdapterResources(getActivity(), newsLetterModels);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(adapterResources);
    }*/

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        if (getActivity() != null && !getActivity().isDestroyed() && ((RBCHomeScreen) getActivity()) != null) {
            ((RBCHomeScreen) getActivity()).isResourcesTab = menuVisible && isVisible();
        }
    }
}