package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.AddCar;
import com.luta.activities.UpdateProfile;
import com.luta.activities.WebViewActivity;

public class More extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_more, container, false);

        setIds();
        return view;
    }

    private void setIds(){
        TextView updateProfileText = view.findViewById(R.id.updateProfileText);
        TextView addCarText = view.findViewById(R.id.addCarText);
        TextView privacyPolicyText = view.findViewById(R.id.privacyPolicyText);
        TextView termsAndCondiText = view.findViewById(R.id.termsAndCondiText);
        TextView faqsText = view.findViewById(R.id.faqsText);
        TextView contactUsText = view.findViewById(R.id.contactUsText);
        TextView logoutText = view.findViewById(R.id.logoutText);

        updateProfileText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UpdateProfile.class);
                startActivity(intent);
            }
        });

        addCarText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AddCar.class);
                intent.putExtra("updateCar",false);
                startActivity(intent);
            }
        });

        privacyPolicyText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), WebViewActivity.class);
                intent.putExtra("webview",1);
                startActivity(intent);

            }
        });

        termsAndCondiText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), WebViewActivity.class);
                intent.putExtra("webview",2);
                startActivity(intent);
            }
        });

        faqsText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), WebViewActivity.class);
                intent.putExtra("webview",3);
                startActivity(intent);
            }
        });

        contactUsText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setType("text/html");
                intent.putExtra(Intent.EXTRA_EMAIL, "help@lutaapp.com");
                startActivity(Intent.createChooser(intent, "New Message"));
            }
        });

        logoutText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

    }


    }

