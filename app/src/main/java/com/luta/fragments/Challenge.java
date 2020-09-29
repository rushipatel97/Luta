package com.luta.fragments;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.AddCar;

public class Challenge extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_challenge, container, false);

        setId();

        return view;
    }

    private void setId() {
        TextView addDataButton = view.findViewById(R.id.addDataButton);

        addDataButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog((Activity) getContext());
            }
        });
    }

    public void showDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        RelativeLayout myCarView = dialog.findViewById(R.id.myCarView);
        RelativeLayout publicTransportView = dialog.findViewById(R.id.publicTransportView);
        RelativeLayout carPoolView = dialog.findViewById(R.id.carPoolView);
        RelativeLayout motorBikeView = dialog.findViewById(R.id.motorBikeView);
        RelativeLayout bikeView = dialog.findViewById(R.id.bikeView);
        RelativeLayout walkView = dialog.findViewById(R.id.walkView);

        cancelIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        myCarView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), AddCar.class);
                startActivity(intent);
            }
        });

        carPoolView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), AddCar.class);
                startActivity(intent);
            }
        });

        dialog.show();
    }


}

