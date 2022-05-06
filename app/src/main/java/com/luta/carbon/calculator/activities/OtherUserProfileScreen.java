package com.luta.carbon.calculator.activities;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.carbon.calculator.utils.Commons.dpToPx;
import static com.luta.carbon.calculator.utils.Commons.getLevel;
import static com.luta.carbon.calculator.utils.Commons.getOtherUser;
import static com.luta.carbon.calculator.utils.Commons.getQuestionsByUser;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterFeedQAndA;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.LikeModel;
import com.luta.carbon.calculator.models.MuteNotificationModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class OtherUserProfileScreen extends BaseActivity implements ResponseInterface, AdapterFeedQAndA.LikeApi {

    private TextView userNameTextView;
    private TextView designationTextView;
    private TextView count;
    private TextView count1;
    private TextView count2;
    private TextView count3;
    private CircleImageView profileImageView;
    private TextView followTextView;
    private RelativeLayout followingRelativeLayout;
    private ImageView blockUserImageView;
    private int whichSelected = 0;
    private int userId = 0;
    private TextView sortedTextView;
    private NestedScrollView scrollView;

    public int pageNumber = 1;
    private AdapterFeedQAndA adapterAskLutaCommunity;
    public ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private boolean isLoading = true;
    private boolean isLastPage = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_new);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);
        TextView scoreTextView = findViewById(R.id.scoreTextView);
        profileImageView = findViewById(R.id.profileImageView);
        userNameTextView = findViewById(R.id.userNameTextView);
        designationTextView = findViewById(R.id.designationTextView);
        sortedTextView = findViewById(R.id.sortedTextView);
        count = findViewById(R.id.count);
        count1 = findViewById(R.id.count1);
        count2 = findViewById(R.id.count2);
        count3 = findViewById(R.id.count3);
        followTextView = findViewById(R.id.followTextView);
        followingRelativeLayout = findViewById(R.id.followingRelativeLayout);
        blockUserImageView = findViewById(R.id.blockUserImageView);
        scrollView = findViewById(R.id.scrollView);

        userId = getIntent().getIntExtra("userId", 0);

        backIcon.setOnClickListener(view -> finish());

        followTextView.setOnClickListener(view -> {
            setFollowView(1);
            followUser(this, userId, "followUser");
        });

        followingRelativeLayout.setOnClickListener(view -> {
            setFollowView(0);
            deleteFollowing(this, userId, "followUser");
        });

        count2.setOnClickListener(view -> showEngagerDialog());
        scoreTextView.setOnClickListener(view -> showEngagerDialog());

        designationTextView.setOnClickListener(view -> showEngagerDialog2());

        sortedTextView.setOnClickListener(view -> shopPopup(this, sortedTextView));

        getOtherUser(this, userId, getOtherUser);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            scrollView.setOnScrollChangeListener((View.OnScrollChangeListener) (view, scrollX, scrollY, oldScrollX, oldScrollY) -> {


                View lastChild = scrollView.getChildAt(scrollView.getChildCount() - 1);
                if (lastChild != null) {

                    if ((scrollY >= (lastChild.getMeasuredHeight() - scrollView.getMeasuredHeight())) && scrollY > oldScrollY && !isLoading && !isLastPage) {
                        isLastPage = true;
                        isLoading = true;
                        pageNumber = pageNumber + 1;
                        getQuestionByUser(OtherUserProfileScreen.this, userId, whichSelected, pageNumber, getQuestionsByUser);
                    }
                }
            });
        }

        adapterAskLutaCommunity = new AdapterFeedQAndA(this, questionModels);
        LinearLayoutManager mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setAdapter(adapterAskLutaCommunity);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(getQuestionsByUser)) {
            ArrayList<QuestionModel> questionModelsArr = QuestionModel.getQuestionModels(jsonElement);

            this.questionModels.addAll(questionModelsArr);
            if (adapterAskLutaCommunity != null) {
                adapterAskLutaCommunity.notifyDataSetChanged();
            }

            if (questionModelsArr.size() == Commons.pageRecordSize) {
                isLastPage = false;
                isLoading = false;
            }

            if (scrollView.getVisibility() == View.GONE) {
                scrollView.setVisibility(View.VISIBLE);
            }
        } else if (apiTag.equalsIgnoreCase(getOtherUser)) {
            UserModel userModel = UserModel.getUserModel(jsonElement);

            count.setText(String.valueOf(userModel.UserFollowersInfo));
            count1.setText(String.valueOf(userModel.UserFollowingsInfo));
            count2.setText(String.valueOf(userModel.emulative_score));
            count3.setText(String.valueOf(userModel.TreePlantedInfo));

            designationTextView.setText(getLevel(userModel.emulative_score));
            userNameTextView.setText(userModel.full_name);
            Glide.with(this).load(userModel.profile_image).placeholder(R.drawable.default_user).into(profileImageView);

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            if (userId == userModel.id) {
                blockUserImageView.setVisibility(View.GONE);
            } else {
                blockUserImageView.setVisibility(View.VISIBLE);
            }

            blockUserImageView.setOnClickListener(view -> showAlert(userModel.id, userModel.full_name));

            profileImageView.setOnClickListener(view -> {
                if (userId == userModel.id) {
                    Intent intent = new Intent(this, ProfileImageScreen.class);
                    intent.putExtra("userModel", userModel);
                    startActivityForResult(intent, 125);
                } else {
                    Commons.displayImage(this, userModel.profile_image);
                }
            });

            if (userId == userModel.id) {
                followTextView.setVisibility(View.GONE);
                followingRelativeLayout.setVisibility(View.GONE);
            } else {
                setFollowView(userModel.isFollowingByYou);
            }


            getQuestionByUser(this, userModel.id, whichSelected, pageNumber, getQuestionsByUser);
        }
    }

    private void setFollowView(int isFollowingByYou) {
        if (isFollowingByYou == 1) {
            followTextView.setVisibility(View.GONE);
            followingRelativeLayout.setVisibility(View.VISIBLE);
        } else {
            followTextView.setVisibility(View.VISIBLE);
            followingRelativeLayout.setVisibility(View.GONE);
        }
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }

    private void shopPopup(final Activity context, TextView sortedTextView) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options_answers_v1, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);
                TextView option3 = layout.findViewById(R.id.option3);
                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);
                ImageView option3ImageView = layout.findViewById(R.id.option3ImageView);

                option1ImageView.setVisibility(View.INVISIBLE);
                option2ImageView.setVisibility(View.INVISIBLE);
                option3ImageView.setVisibility(View.INVISIBLE);
                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));
                option3.setTextColor(getResources().getColor(R.color.black));

                if (whichSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(getResources().getColor(R.color.appGreen));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appGreen));
                } else if (whichSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(getResources().getColor(R.color.appGreen));
                }

                option1.setOnClickListener(view -> {
                    whichSelected = 0;
                    sortedTextView.setText(option1.getText().toString().trim());
                    getQuestionByUser(this, userId, whichSelected, 1, getQuestionsByUser);
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    whichSelected = 1;
                    sortedTextView.setText(option2.getText().toString().trim());
                    getQuestionByUser(this, userId, whichSelected, 1, getQuestionsByUser);
                    popup.dismiss();
                });

                option3.setOnClickListener(view -> {
                    whichSelected = 2;
                    sortedTextView.setText(option3.getText().toString().trim());
                    getQuestionByUser(this, userId, whichSelected, 1, getQuestionsByUser);
                    popup.dismiss();
                });

                popup.setWidth(dpToPx(180, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);

                if (!popup.isShowing()) {
                    popup.showAsDropDown(sortedTextView);
                }

                View container = popup.getContentView().getRootView();
                if (container != null) {
                    WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
                    WindowManager.LayoutParams p = (WindowManager.LayoutParams) container.getLayoutParams();
                    p.flags = WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                    p.dimAmount = 0.3f;
                    if (wm != null) {
                        wm.updateViewLayout(container, p);
                    }
                }
            }
        }
    }

    private void showEngagerDialog2() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_engager_2);

        TextView okText = dialog.findViewById(R.id.okText);

        okText.setOnClickListener(view -> dialog.dismiss());

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }

    public void showEngagerDialog() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.popup_engager, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private void showAlert(int otherUserId, String name) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Are you sure you want to block " + name + "?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();

                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(otherUserId), "0", "1");
                    postUserMuteNotification(this, muteNotificationModel, "muteUser");
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}