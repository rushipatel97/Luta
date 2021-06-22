package com.luta.fragments;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.luta.R;
import com.luta.activities.AskQuestionScreen;
import com.luta.activities.BottomNavigation;
import com.luta.adapters.AdapterAskLutaCommunity;
import com.luta.models.QuestionModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.utils.Commons.getQuestionsRefreshApi;
import static com.luta.utils.Commons.showSnackbar;

public class Ask extends Fragment {

    private View view;
    private RecyclerView queRecyclerView;
    private UserModel userModel;
    private TextView askButton;
    private boolean isFirst = true;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_ask, container, false);

        setids();
        return view;
    }

    private void setids() {
        queRecyclerView = view.findViewById(R.id.queRecyclerView);
        askButton = view.findViewById(R.id.askButton);
        ImageView notificationImageView = view.findViewById(R.id.notificationImageView);
        SwipeRefreshLayout swipeRefreshLayout = view.findViewById(R.id.swipeRefreshLayout);

        swipeRefreshLayout.setOnRefreshListener(() -> {
            if (swipeRefreshLayout.isRefreshing()) {
                swipeRefreshLayout.setRefreshing(false);
            }
            ((BottomNavigation) getActivity()).getQuestion(getActivity(), getQuestionsRefreshApi);
        });

        notificationImageView.setOnClickListener(view -> {
            shopPopup(getActivity());
//            showDialog();
        });

        askButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(getActivity(), getString(R.string.login_first_t), false);
                return;
            }

            Intent intent = new Intent(getActivity(), AskQuestionScreen.class);
            intent.putExtra("userModel", userModel);
            getActivity().startActivityForResult(intent, 112);
        });
    }

    public void setAdapter(ArrayList<QuestionModel> questionModels, UserModel userModel) {
        this.userModel = userModel;
        /*if (userModel == null) {
            askButton.setVisibility(View.GONE);
        }*/

        AdapterAskLutaCommunity adapterAskLutaCommunity = new AdapterAskLutaCommunity(getActivity(), questionModels);
        queRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        queRecyclerView.setAdapter(adapterAskLutaCommunity);
    }

    private void shopPopup(final Activity context) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);
                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);

                if (isFirst) {
                    option1.setTextColor(getActivity().getResources().getColor(R.color.appGreen));
                    option2.setTextColor(getActivity().getResources().getColor(R.color.black));

                    option1ImageView.setVisibility(View.VISIBLE);
                    option2ImageView.setVisibility(View.GONE);
                } else {
                    option1.setTextColor(getActivity().getResources().getColor(R.color.black));
                    option2.setTextColor(getActivity().getResources().getColor(R.color.appGreen));

                    option2ImageView.setVisibility(View.VISIBLE);
                    option1ImageView.setVisibility(View.GONE);
                }

                option1.setOnClickListener(view -> {
                    option1.setTextColor(getActivity().getResources().getColor(R.color.appGreen));
                    option2.setTextColor(getActivity().getResources().getColor(R.color.black));

                    option1ImageView.setVisibility(View.VISIBLE);
                    option2ImageView.setVisibility(View.GONE);

                    isFirst = true;
                    ((BottomNavigation) getActivity()).filter = 1;
                    ((BottomNavigation) getActivity()).getQuestion(getActivity(), getQuestionsRefreshApi);
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    option1.setTextColor(getActivity().getResources().getColor(R.color.black));
                    option2.setTextColor(getActivity().getResources().getColor(R.color.appGreen));

                    option2ImageView.setVisibility(View.VISIBLE);
                    option1ImageView.setVisibility(View.GONE);

                    isFirst = false;
                    ((BottomNavigation) getActivity()).filter = 2;
                    ((BottomNavigation) getActivity()).getQuestion(getActivity(), getQuestionsRefreshApi);
                    popup.dismiss();
                });

                popup.setWidth(dpToPx(160, getActivity()));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);
                //popup.setBackgroundDrawable(null);

                if (popup != null && !popup.isShowing()) {
                    popup.showAtLocation(layout, Gravity.END, 35, getHeight());
                }
            }
        }
    }

    public static int dpToPx(int dp, Context context) {
        //   return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }

    public int getHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int height = displayMetrics.heightPixels;
        return -(height / 2) + 100;
    }

    public void showDialog() {
        final Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_options);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView option1ImageView = dialog.findViewById(R.id.option1ImageView);
        ImageView option2ImageView = dialog.findViewById(R.id.option2ImageView);

        if (isFirst) {
            option1.setTextColor(getActivity().getResources().getColor(R.color.appGreen));
            option2.setTextColor(getActivity().getResources().getColor(R.color.black));

            option1ImageView.setVisibility(View.VISIBLE);
            option2ImageView.setVisibility(View.GONE);
        } else {
            option1.setTextColor(getActivity().getResources().getColor(R.color.black));
            option2.setTextColor(getActivity().getResources().getColor(R.color.appGreen));

            option2ImageView.setVisibility(View.VISIBLE);
            option1ImageView.setVisibility(View.GONE);
        }

        option1.setOnClickListener(view -> {
            option1.setTextColor(getActivity().getResources().getColor(R.color.appGreen));
            option2.setTextColor(getActivity().getResources().getColor(R.color.black));

            option1ImageView.setVisibility(View.VISIBLE);
            option2ImageView.setVisibility(View.GONE);

            isFirst = true;
            ((BottomNavigation) getActivity()).filter = 1;
            ((BottomNavigation) getActivity()).getQuestion(getActivity(), getQuestionsRefreshApi);
            dialog.dismiss();
        });

        option2.setOnClickListener(view -> {
            option1.setTextColor(getActivity().getResources().getColor(R.color.black));
            option2.setTextColor(getActivity().getResources().getColor(R.color.appGreen));

            option2ImageView.setVisibility(View.VISIBLE);
            option1ImageView.setVisibility(View.GONE);

            isFirst = false;
            ((BottomNavigation) getActivity()).filter = 2;
            ((BottomNavigation) getActivity()).getQuestion(getActivity(), getQuestionsRefreshApi);
            dialog.dismiss();
        });

        dialog.getWindow().setLayout(WRAP_CONTENT, WRAP_CONTENT);
        dialog.show();
    }
}
