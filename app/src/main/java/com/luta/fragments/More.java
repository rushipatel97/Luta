package com.luta.fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.AddCar;
import com.luta.activities.UpdateProfile;
import com.luta.activities.WebViewActivity;
import com.luta.activities.WelcomeScreen;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

public class More extends Fragment {

    private View view;
    private TextView userNameTextView;
    private TextView addCarText;
    private UserModel userModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_more, container, false);

        setIds();
        return view;
    }

    private void setIds() {
        TextView updateProfileText = view.findViewById(R.id.updateProfileText);
        addCarText = view.findViewById(R.id.addCarText);
        TextView privacyPolicyText = view.findViewById(R.id.privacyPolicyText);
        TextView termsAndCondiText = view.findViewById(R.id.termsAndCondiText);
        TextView faqsText = view.findViewById(R.id.faqsText);
        TextView contactUsText = view.findViewById(R.id.contactUsText);
        TextView logoutText = view.findViewById(R.id.logoutText);
        userNameTextView = view.findViewById(R.id.userNameTextView);
        RelativeLayout view2 = view.findViewById(R.id.view2);
        RelativeLayout view4 = view.findViewById(R.id.view4);
        RelativeLayout loginSignUpView = view.findViewById(R.id.loginSignUpView);
        RelativeLayout userInfoView = view.findViewById(R.id.userInfoView);

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            loginSignUpView.setVisibility(View.VISIBLE);
            view2.setVisibility(View.GONE);
            view4.setVisibility(View.GONE);
            userInfoView.setVisibility(View.GONE);
        } else {
            loginSignUpView.setVisibility(View.GONE);
            view2.setVisibility(View.VISIBLE);
            view4.setVisibility(View.VISIBLE);
            userInfoView.setVisibility(View.VISIBLE);
        }

        loginSignUpView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WelcomeScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            getActivity().finish();
        });

        updateProfileText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), UpdateProfile.class);
            startActivity(intent);
        });

        addCarText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AddCar.class);

            if (userModel.carModel != null) {
                intent.putExtra("updateCar", true);
                intent.putExtra("carModel", userModel.carModel);
            }
            getActivity().startActivityForResult(intent, 111);
        });

        privacyPolicyText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 1);
            startActivity(intent);
        });

        termsAndCondiText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 2);
            startActivity(intent);
        });

        faqsText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 3);
            startActivity(intent);
        });

        contactUsText.setOnClickListener(view -> {
            String[] address = {"help@lutaapp.com"};
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:")); // only email apps should handle this
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "From Luta User");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, address);
            emailIntent.putExtra(Intent.EXTRA_TEXT, "");
            try {
                startActivity(Intent.createChooser(emailIntent, "Send mail"));
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(getActivity(), "There is no email client installed.", Toast.LENGTH_SHORT).show();
            }
        });

        logoutText.setOnClickListener(view -> {
            showAlert();
        });
    }

    private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage("Are you sure you want to logout?")
                .setCancelable(false)
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.dismiss();

                        LutaPreferences.getInstance().getEditor().clear().apply();

                        Intent intent = new Intent(getActivity(), WelcomeScreen.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        getActivity().finish();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.dismiss();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);

        if (menuVisible && isVisible()) {
            String userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
            if (userNameTextView != null) {
                userNameTextView.setText(userName);
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        String userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        if (userNameTextView != null) {
            userNameTextView.setText(userName);
        }
    }

    public void setView(UserModel userModel) {
        this.userModel = userModel;

        if (userModel.carModel != null) {
            addCarText.setText("Update My Car");
        }
    }
}