package com.luta.trees.activities;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.trees.utils.Commons.androidPackage;
import static com.luta.trees.utils.Commons.androidPlayStoreLink;
import static com.luta.trees.utils.Commons.dpToPx;
import static com.luta.trees.utils.Commons.dynamicLinkCustomScheme;
import static com.luta.trees.utils.Commons.getBadgeDescription;
import static com.luta.trees.utils.Commons.getLevel;
import static com.luta.trees.utils.Commons.getOtherUser;
import static com.luta.trees.utils.Commons.getQuestionsByUser;
import static com.luta.trees.utils.Commons.iOSBundleId;
import static com.luta.trees.utils.Commons.iOSFallBackUrl;
import static com.luta.trees.utils.Commons.iOSStoreId;
import static com.luta.trees.utils.Commons.isRogersEnable;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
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
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterBadges;
import com.luta.trees.adapters.AdapterFeedQAndA;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.LikeApi;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.BadgeModel;
import com.luta.trees.models.BlockUserModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class OtherUserProfileScreen extends BaseActivity implements ResponseInterface, /*AdapterFeedQAndA.*/LikeApi {

    private TextView userNameTextView;
    private TextView designationTextView;
    private TextView sortTextView;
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
    private TextView privateTextView;
    private ImageView tickImageView;
    private ImageView sortedImageView;
    private RelativeLayout privateRelativeLayout;
    private RecyclerView badgesRecyclerView;
    private TextView badgeCountTextView;
    private TextView commentsTextView;
    private TextView noCommentsTextView;
    private RelativeLayout carbonbadgeView;
    private ImageView badgeImageView;

    public int pageNumber = 1;
    private AdapterFeedQAndA adapterAskLutaCommunity;
    public ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private boolean isLoading = true;
    private boolean isLastPage = true;
    private UserModel userModel;
    int badgeCount = 0;
    int totalBadgeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_new);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);
        TextView scoreTextView = findViewById(R.id.scoreTextView);
        profileImageView = findViewById(R.id.profileImageView);
        userNameTextView = findViewById(R.id.userNameTextView);
        sortTextView = findViewById(R.id.sortTextView);
        designationTextView = findViewById(R.id.designationTextView);
        commentsTextView = findViewById(R.id.commentsTextView);
        sortedImageView = findViewById(R.id.sortedImageView);
        noCommentsTextView = findViewById(R.id.noCommentsTextView);
        ImageView dialog1 = findViewById(R.id.dialog1);
        ImageView dialog2 = findViewById(R.id.dialog2);
        sortedTextView = findViewById(R.id.sortedTextView);
        count = findViewById(R.id.count);
        count1 = findViewById(R.id.count1);
        count2 = findViewById(R.id.count2);
        count3 = findViewById(R.id.count3);
        followTextView = findViewById(R.id.followTextView);
        followingRelativeLayout = findViewById(R.id.followingRelativeLayout);
        blockUserImageView = findViewById(R.id.blockUserImageView);
        scrollView = findViewById(R.id.scrollView);
        privateTextView = findViewById(R.id.privateTextView);
        tickImageView = findViewById(R.id.tickImageView);
        RelativeLayout followRelativeLayout = findViewById(R.id.followRelativeLayout);
        RelativeLayout followerRelativeLayout = findViewById(R.id.followerRelativeLayout);
        privateRelativeLayout = findViewById(R.id.privateRelativeLayout);
        badgesRecyclerView = findViewById(R.id.badgesRecyclerView);
        badgeCountTextView = findViewById(R.id.badgeCountTextView);
        carbonbadgeView = findViewById(R.id.carbonbadgeView);
        badgeImageView = findViewById(R.id.badgeImageView);

        userId = getIntent().getIntExtra("userId", 0);

        backIcon.setOnClickListener(view -> finish());

        followRelativeLayout.setOnClickListener(view -> {
            Intent intent = new Intent(this, FollowingUnFollowingActivity.class);
            intent.putExtra("isFollow", true);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        followerRelativeLayout.setOnClickListener(view -> {
            Intent intent = new Intent(this, FollowingUnFollowingActivity.class);
            intent.putExtra("isFollow", false);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        followTextView.setOnClickListener(view -> {
            setFollowView(1);
            followUser(this, userId, "followUser");
        });

        followingRelativeLayout.setOnClickListener(view -> {
            setFollowView(0);
            deleteFollowing(this, userId, "followUser");
        });

        count2.setOnClickListener(view -> showEngagerDialog());

        if (Commons.isRogersEnable() || Commons.isEcoShiftEnable()) {
            scoreTextView.setText(getResources().getString(R.string.str_points_2));
        }

        scoreTextView.setOnClickListener(view -> showEngagerDialog());
        dialog2.setOnClickListener(view -> showEngagerDialog());

        designationTextView.setOnClickListener(view -> showEngagerDialog2());
        dialog1.setOnClickListener(view -> showEngagerDialog2());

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

            if (this.questionModels.isEmpty()) {
                sortedImageView.setVisibility(View.GONE);
                sortedTextView.setVisibility(View.GONE);
                sortTextView.setVisibility(View.GONE);
                commentsTextView.setVisibility(View.GONE);
                noCommentsTextView.setVisibility(View.VISIBLE);
            } else {
                sortedImageView.setVisibility(View.VISIBLE);
                sortedTextView.setVisibility(View.VISIBLE);
                sortTextView.setVisibility(View.VISIBLE);
                commentsTextView.setVisibility(View.VISIBLE);
                noCommentsTextView.setVisibility(View.GONE);
            }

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
        } else if (apiTag.equalsIgnoreCase("userBadges")) {
            ArrayList<BadgeModel> badgeModels = BadgeModel.getBadges(jsonElement);

            //int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            totalBadgeCount = badgeModels.size();
            BadgeModel badgeModel = new BadgeModel();
            int badgePos = 0;
            for (int i = 0; i < badgeModels.size(); i++) {
                if (badgeModels.get(i).count > 0) {
                    badgeCount = badgeCount + 1;
                }

                if ((badgeModels.get(i).badge_name.equalsIgnoreCase("Carbon Neutral") ||
                        badgeModels.get(i).badge_name.equalsIgnoreCase("Carboneutre")) && badgeModels.get(i).count > 0) {
                    if (/*userId == userModel.id &&*/ badgeModels.get(i).badge_name != null && !badgeModels.get(i).badge_name.equalsIgnoreCase("")) {
                        badgeModel = badgeModels.get(i);
                        badgePos = i;
                        badgeCount = badgeCount - 1;
                        totalBadgeCount = totalBadgeCount - 1;
                    }
                }
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (/*userId == userModel.id &&*/ badgeModel.badge_name != null && !badgeModel.badge_name.equalsIgnoreCase("")) {
                badgeModels.remove(badgePos);

                carbonbadgeView.setVisibility(View.VISIBLE);

                if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                    Glide.with(this).load(getResources().getDrawable(R.drawable.carbon_badge_french)).into(badgeImageView);
                } else {
                    Glide.with(this).load(badgeModel.badge_image).into(badgeImageView);
                }

                BadgeModel finalBadgeModel = badgeModel;
                carbonbadgeView.setOnClickListener(v -> showSingleBadgesDialog(finalBadgeModel, userId != userModel.id));
            }


            badgeCountTextView.setOnClickListener(v -> showBadgesDialog());

            List<String> allowedBadges = Arrays.asList(
                    "Thought Leader",
                    "Social Butterfly",
                    "Super Influencer",
                    "Amplifier",
                    "Active User"
            );

            badgeModels.removeIf(badge -> !allowedBadges.contains(badge.badge_name));

            badgeCountTextView.setText(badgeCount + getString(R.string.str_of) + badgeModels.size() + getString(R.string.str_badges_earned));

            AdapterBadges adapterBadges = new AdapterBadges(this, badgeModels);
            adapterBadges.otherUserId = this.userId;
            badgesRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            badgesRecyclerView.setAdapter(adapterBadges);

            getQuestionByUser(this, userModel.id, whichSelected, pageNumber, getQuestionsByUser);
        } else if (apiTag.equalsIgnoreCase("privateUser")) {
            getOtherUser(this, userId, getOtherUser);
        } else if (apiTag.equalsIgnoreCase(getOtherUser)) {
            userModel = UserModel.getUserModel(jsonElement);

           /* if (Commons.isEcoShiftEnable()) {
                userModel.full_name = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
            }*/

            count.setText(String.valueOf(userModel.UserFollowersInfo));
            count1.setText(String.valueOf(userModel.UserFollowingsInfo));
            if (Commons.isRogersEnable()) {
                count2.setText(String.valueOf(userModel.total_score));
            } else {
                count2.setText(String.valueOf(userModel.emulative_score));
            }

            count3.setText(String.valueOf(userModel.TreePlantedInfo));

            designationTextView.setText(getLevel(userModel.emulative_score, this));
            userNameTextView.setText(userModel.full_name);
            Glide.with(this).load(userModel.profile_image).placeholder(R.drawable.default_user).into(profileImageView);

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            if (userId == userModel.id) {
                blockUserImageView.setVisibility(View.GONE);
                privateTextView.setVisibility(View.VISIBLE);

                if (userModel.is_private.equalsIgnoreCase("1")) {
                    tickImageView.setVisibility(View.VISIBLE);
                    privateRelativeLayout.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                } else {
                    privateRelativeLayout.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.view1)));
                    tickImageView.setVisibility(View.GONE);
                }
            } else {
                blockUserImageView.setVisibility(View.VISIBLE);
                privateTextView.setVisibility(View.GONE);
                tickImageView.setVisibility(View.GONE);
                privateRelativeLayout.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.view1)));
            }

            privateTextView.setOnClickListener(v -> {
                if (userModel.is_private.equalsIgnoreCase("1")) {
                    privateUser(this, "0", "privateUser");
                } else {
                    showPrivateAlert();
                }
            });

            blockUserImageView.setOnClickListener(view -> showBlockAlert(userModel.id, userModel.full_name));

            profileImageView.setOnClickListener(view -> {
                if (userId == userModel.id) {
                    Intent intent = new Intent(this, ProfileImageScreen.class);
                    intent.putExtra("userModel", userModel);
                    startActivityForResult(intent, 125);
                } else {
                    if (!userModel.profile_image.equalsIgnoreCase("")) {
                        Commons.displayImage(this, userModel.profile_image);
                    }
                }
            });

            if (userId == userModel.id) {
                followTextView.setVisibility(View.GONE);
                followingRelativeLayout.setVisibility(View.GONE);
            } else {
                setFollowView(userModel.isFollowingByYou);
            }

            getUserBadges(this, this.userId, "userBadges");
        } else if (apiTag.equalsIgnoreCase("blockUser")) {
            showMessage("User Blocked");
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
                    option1.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(getResources().getColor(R.color.appColor));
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
        View bottomSheetView = null;
        if (Commons.isRogersEnable()) {
            bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_eco_champion, null);
            TextView quizzesInfoTv = bottomSheetView.findViewById(R.id.quizzesInfoTv);
            String quizText =
                    getString(R.string.str_nbsp_nbsp_nbsp_1_50_users_100_points_for_right_answer_and_25_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_51_100_users_95_points_for_the_right_answer_and_23_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_101_250_users_right_answer_90_points_for_right_answer_and_21_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_251_500_85_points_for_right_answer_and_19_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_501_and_above_users_80_points_for_right_answer_and_17_points_for_wrong_answer_br2);
            quizzesInfoTv.setText(Html.fromHtml(quizText));
        } else if (Commons.isEcoShiftEnable()) {
            bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_eco_champion, null);
            TextView quizzesInfoTv = bottomSheetView.findViewById(R.id.quizzesInfoTv);
            TextView challengesTextView = bottomSheetView.findViewById(R.id.challengesTextView);
            TextView challngesInfoTv = bottomSheetView.findViewById(R.id.challngesInfoTv);
            TextView titleTextView = bottomSheetView.findViewById(R.id.titleTextView);

            titleTextView.setText(getResources().getString(R.string.str_eco_point_popup_title_eco_shift));
            challengesTextView.setText(getResources().getString(R.string.str_survey));
            challngesInfoTv.setText(getResources().getString(R.string.str_survey_in_popup_text));

            String quizText =
                    getString(R.string.str_nbsp_nbsp_nbsp_1_50_users_100_points_for_right_answer_and_25_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_51_100_users_95_points_for_the_right_answer_and_23_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_101_250_users_right_answer_90_points_for_right_answer_and_21_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_251_500_85_points_for_right_answer_and_19_points_for_wrong_answer_br2) +
                            getString(R.string.str_nbsp_nbsp_nbsp_501_and_above_users_80_points_for_right_answer_and_17_points_for_wrong_answer_br2);
            quizzesInfoTv.setText(Html.fromHtml(quizText));
        } else {
            bottomSheetView = getLayoutInflater().inflate(R.layout.popup_engager, null);
        }

        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showBadgesDialog() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.popup_badges, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView descriptionTextView = bottomSheetView.findViewById(R.id.descriptionTextView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        descriptionTextView.setMovementMethod(new ScrollingMovementMethod());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    /*private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Are you sure you want to block " + name + "?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();

                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                   *//* MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(otherUserId), "0", "1");
                    postUserMuteNotification(this, muteNotificationModel, "muteUser");*//*

                    BlockUserModel blockUserModel = new BlockUserModel(0, otherUserId, userId, "1");
                    blockUser(this, blockUserModel, "blockUser");
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }*/

    private void showPrivateAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.str_if_you_make_your_profile_private_other_users_will_not_be_able_to_see_your_posts_follow_you_or_make_groups_with_you_are_you_sure_you_want_to_make_your_profile_private))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    privateUser(this, "1", "privateUser");
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void showBlockAlert(int otherUserId, String name) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.str_if_you_block_the_user_you_will_not_see_their_posts_follow_them_or_make_groups_with_them_do_you_want_to_block_the_user))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

                    BlockUserModel blockUserModel = new BlockUserModel(0, otherUserId, userId, "1");
                    blockUser(this, blockUserModel, "blockUser");
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void showSingleBadgesDialog(BadgeModel badgeModel, boolean hideShareButton) {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = ((Activity) this).getLayoutInflater().inflate(R.layout.popup_badges_detail, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView queTextView = bottomSheetView.findViewById(R.id.queTextView);
        AppCompatButton shareButton = bottomSheetView.findViewById(R.id.shareButton);
        TextView descriptionTextView = bottomSheetView.findViewById(R.id.descriptionTextView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        queTextView.setText(badgeModel.badge_name);

        descriptionTextView.setText(getBadgeDescription(Integer.parseInt(badgeModel.badge_type), this));

        if (badgeModel.count == 0 || hideShareButton) {
            shareButton.setVisibility(View.GONE);
        }
        shareButton.setOnClickListener(v -> shareBagde(badgeModel));

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private void shareBagde(BadgeModel badgeModel) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ProgressDialog progressDialog = ProgressDialog.show(this);
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://treecanada.ca/carbon-calculator/app/inviteUser?uid=" + userId))
                .setDomainUriPrefix(this.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setDescription(badgeModel.badge_name)
                                .setImageUrl(Uri.parse(badgeModel.badge_image))
                                .build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {
                        String message = getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges);
                        if (isRogersEnable()) {
                            message = getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges_rogers);
                        }
                        BadgeModel badgeModels = new BadgeModel(0, userId, getString(R.string.str_social_butterfly), "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/16818941624_en.png", "3");
                        postUserBadges(this, badgeModels, "badgeModel");

                        String shortLink = task.getResult().getShortLink().toString();

                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.str_i_earned_a) + badgeModel.badge_name + message + shortLink);
                        startActivity(Intent.createChooser(shareIntent, getString(R.string.invite)));
                    }
                });
    }
}