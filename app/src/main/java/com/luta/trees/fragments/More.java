package com.luta.trees.fragments;

import static com.luta.trees.utils.Commons.demoVideoUrl;
import static com.luta.trees.utils.Commons.demoVideoUrlForEcoShift;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.google.firebase.messaging.FirebaseMessaging;
import com.luta.trees.R;
import com.luta.trees.activities.AddCar;
import com.luta.trees.activities.IntroScreens;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.activities.RBCHomeScreen;
import com.luta.trees.activities.RedeemHistoryScreen;
import com.luta.trees.activities.UpdateProfile;
import com.luta.trees.activities.VideoScreen;
import com.luta.trees.activities.WebViewActivity;
import com.luta.trees.activities.WelcomeScreen;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import de.hdodenhof.circleimageview.CircleImageView;

public class More extends Fragment {

    private View view;
    private TextView userNameTextView;
    private TextView userEmailTextView;
    private TextView addCarText;
    private UserModel userModel;
    private CircleImageView userImageView;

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
        TextView changePasswordTextView = view.findViewById(R.id.changePasswordTextView);
        TextView referFriendTextView = view.findViewById(R.id.referFriendTextView);
        TextView editTextView = view.findViewById(R.id.editTextView);
        userNameTextView = view.findViewById(R.id.userNameTextView);
        userEmailTextView = view.findViewById(R.id.userEmailTextView);
        RelativeLayout view2 = view.findViewById(R.id.view2);
        RelativeLayout view4 = view.findViewById(R.id.view4);
        RelativeLayout loginSignUpView = view.findViewById(R.id.loginSignUpView);
        RelativeLayout userInfoView = view.findViewById(R.id.userInfoView);
        userImageView = view.findViewById(R.id.userImageView);
        TextView appTourTextView = view.findViewById(R.id.appTourTextView);
        TextView logPermissionText = view.findViewById(R.id.logPermissionText);
        TextView redeemHistoryTextView = view.findViewById(R.id.redeemHistoryTextView);
        TextView myProfileText = view.findViewById(R.id.myProfileText);
        View lineccccc = view.findViewById(R.id.lineccccc);
        ImageView redeemHistoryIv = view.findViewById(R.id.redeemHistoryIv);

        logPermissionText.setOnClickListener(view -> {
            //((RBCHomeScreen) getActivity()).requestGPermission()

            showDeleteAccount();
        });

        myProfileText.setOnClickListener(view -> {
            if (userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(getActivity(), OtherUserProfileScreen.class);
                intent.putExtra("userId", userModel.id);
                requireActivity().startActivityForResult(intent, 125);
            }
        });

        appTourTextView.setOnClickListener(view -> {
            if (Commons.isEcoShiftEnable()) {
                Intent intent = new Intent(getActivity(), VideoScreen.class);
                intent.putExtra("isFromOnBoarding", true);
                intent.putExtra("isFromMore", true);
                intent.putExtra("url", demoVideoUrlForEcoShift);
                startActivity(intent);
            } else {
                Intent intent = new Intent(getActivity(), IntroScreens.class);
                intent.putExtra("isFromMore", true);
                startActivity(intent);
            }

        });

        if (Commons.isTreeCanadaEnable()) {
            redeemHistoryTextView.setVisibility(View.GONE);
            lineccccc.setVisibility(View.GONE);
            redeemHistoryIv.setVisibility(View.GONE);
        }

        redeemHistoryTextView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), RedeemHistoryScreen.class);
            startActivity(intent);
        });

        userImageView.setOnClickListener(view -> {
            /*Intent intent = new Intent(getActivity(), ProfileImageScreen.class);
            intent.putExtra("userModel", userModel);
            getActivity().startActivityForResult(intent, 125);*/

            //displayImage(getActivity(), userImageView);
            if (userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(getActivity(), OtherUserProfileScreen.class);
                intent.putExtra("userId", userModel.id);
                requireActivity().startActivityForResult(intent, 125);
            }
        });

        editTextView.setOnClickListener(view -> {
            if (userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(getActivity(), OtherUserProfileScreen.class);
                intent.putExtra("userId", userModel.id);
                requireActivity().startActivityForResult(intent, 125);
            }
        });

        userNameTextView.setOnClickListener(view -> {
            if (userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(getActivity(), OtherUserProfileScreen.class);
                intent.putExtra("userId", userModel.id);
                requireActivity().startActivityForResult(intent, 125);
            }
        });
        if (!Commons.isEcoShiftEnable()) {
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
        }


        referFriendTextView.setOnClickListener(view -> {
            if (getActivity() != null && !getActivity().isDestroyed()) {
                ((BaseActivity) getActivity()).referAFriend();
            }
        });

        loginSignUpView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WelcomeScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            getActivity().finish();
        });

        updateProfileText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), UpdateProfile.class);
            if (userModel != null) {
                intent.putExtra("userModel", userModel);
            }
            startActivity(intent);
        });

        addCarText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AddCar.class);

            if (userModel != null) {
                if (userModel.carModel != null) {
                    intent.putExtra("updateCar", true);
                    intent.putExtra("carModel", userModel.carModel);
                }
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

        changePasswordTextView.setOnClickListener(view -> {
            showChangePassword();
        });

        contactUsText.setOnClickListener(view -> {
            String[] address = {"help@lutaapp.com"};
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:")); // only email apps should handle this
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, Commons.isRogersEnable() ? getString(R.string.str_from_tree_canada_carbon_tracker_user_rogers) : getString(R.string.str_from_tree_canada_carbon_tracker_user));
            emailIntent.putExtra(Intent.EXTRA_EMAIL, address);
            emailIntent.putExtra(Intent.EXTRA_TEXT, "");
            try {
                startActivity(Intent.createChooser(emailIntent, "Send mail"));
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(getActivity(), getString(R.string.no_email_text), Toast.LENGTH_SHORT).show();
            }
        });

        logoutText.setOnClickListener(view -> {
            showAlert();
        });
    }

    private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.logout))
                .setCancelable(false)
                .setPositiveButton(getString(R.string.yes), (dialog, id) -> {
                    dialog.dismiss();

                    try {
                        FirebaseMessaging.getInstance().deleteToken();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    LutaPreferences.getInstance().getEditor().clear().apply();

                    LutaPreferences.getInstance().getEditor().putBoolean(Commons.isIntroScreenSeen, true).apply();

                    Intent intent = new Intent(getActivity(), WelcomeScreen.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    getActivity().finish();
                })
                .setNegativeButton(getString(R.string.no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void showDeleteAccount() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.deleteaccount))
                .setCancelable(false)
                .setPositiveButton(getString(R.string.yes), (dialog, id) -> {
                    dialog.dismiss();
                    ((BaseActivity) getActivity()).deleteUser(getActivity(), "deleteAccount");
                })
                .setNegativeButton(getString(R.string.no), (dialog, id) -> dialog.dismiss());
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
            if (Commons.isEcoShiftEnable()) {
                String email = LutaPreferences.getInstance().getPref().getString(Commons.email, "");
                if (userEmailTextView != null) {
                    userEmailTextView.setText(email);
                }
            }

            String proficPic = LutaPreferences.getInstance().getPref().getString(Commons.profilepic, "");
            if (!getActivity().isDestroyed()) {
                Glide.with(this).load(proficPic).placeholder(R.drawable.default_user).into(userImageView);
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
        String proficPic = LutaPreferences.getInstance().getPref().getString(Commons.profilepic, "");
        if (getActivity() != null && !getActivity().isDestroyed() && userImageView != null) {
            Glide.with(this).load(proficPic).placeholder(R.drawable.default_user).into(userImageView);
        }
    }

    public void setView(UserModel userModel) {
        if (userModel != null) {
            this.userModel = userModel;

            if (userModel.carModel != null) {
                addCarText.setText(getString(R.string.update_my_car_text));
            }
        }
    }

    private void showChangePassword() {
        final Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_change_password);

        TextView cancelTextView = dialog.findViewById(R.id.cancelTextView);
        TextView changeTextView = dialog.findViewById(R.id.changeTextView);
        EditText currentPasswordEditText = dialog.findViewById(R.id.currentPasswordEditText);
        EditText newPasswordEditText = dialog.findViewById(R.id.newPasswordEditText);
        EditText confirmNewPasswordEditText = dialog.findViewById(R.id.confirmNewPasswordEditText);

        cancelTextView.setOnClickListener(view -> {
            dialog.dismiss();
        });

        changeTextView.setOnClickListener(view -> {

            String current = currentPasswordEditText.getText().toString().trim();
            String newPass = newPasswordEditText.getText().toString().trim();
            String newConfirm = confirmNewPasswordEditText.getText().toString().trim();

            if (current.equalsIgnoreCase("")) {
                Toast.makeText(getActivity(), getString(R.string.current_pw_text), Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPass.equalsIgnoreCase("")) {
                Toast.makeText(getActivity(), getString(R.string.enter_pw_text), Toast.LENGTH_SHORT).show();
                return;
            }

            if (newConfirm.equalsIgnoreCase("")) {
                Toast.makeText(getActivity(), getString(R.string.conf_textyy), Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPass.equalsIgnoreCase(newConfirm)) {
                Toast.makeText(getActivity(), getString(R.string.new_pw_text), Toast.LENGTH_SHORT).show();
                return;
            }

            dialog.dismiss();

            if (getActivity() != null && !getActivity().isDestroyed() && getActivity() instanceof RBCHomeScreen) {
                ((RBCHomeScreen) getActivity()).changePassword(current, newConfirm);
            }
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }
}