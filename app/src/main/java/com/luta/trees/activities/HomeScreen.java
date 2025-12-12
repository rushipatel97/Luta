package com.luta.trees.activities;

import static com.luta.trees.application.LutaApplication.getAppContext;
import static com.luta.trees.services.LocationService.TAG;
import static com.luta.trees.utils.Commons.NOTIFICATION_PERMISSION_REQUEST_CODE;
import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.changePassword;
import static com.luta.trees.utils.Commons.checkActivityPermission;
import static com.luta.trees.utils.Commons.getCSRLoadApi;
import static com.luta.trees.utils.Commons.getCarbonFootPrint;
import static com.luta.trees.utils.Commons.getCarbonFootPrintNoProgress;
import static com.luta.trees.utils.Commons.getFlight;
import static com.luta.trees.utils.Commons.getFlightRefresh;
import static com.luta.trees.utils.Commons.getFood;
import static com.luta.trees.utils.Commons.getFoodRefresh;
import static com.luta.trees.utils.Commons.getQuestionsApi;
import static com.luta.trees.utils.Commons.getQuestionsLoadApi;
import static com.luta.trees.utils.Commons.getQuestionsRefreshApi;
import static com.luta.trees.utils.Commons.isLutaDemoEnable;
import static com.luta.trees.utils.Commons.isMyServiceRunning;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.Manifest;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.reflect.TypeToken;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterConnections;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.fragments.AskV1;
import com.luta.trees.fragments.CSRV1;
import com.luta.trees.fragments.HomeV1;
import com.luta.trees.fragments.Impact;
import com.luta.trees.fragments.More;
import com.luta.trees.interfaces.LikeApi;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.AverageEngagementModel;
import com.luta.trees.models.CSRModel;
import com.luta.trees.models.CarbonNeutralModel;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.MainFeedModel;
import com.luta.trees.models.NotificationsModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.TrendingHashTagModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.receivers.TransitionBroadCastReceiver;
import com.luta.trees.services.LocationService;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NonSwipeableViewPager;
import com.luta.trees.utils.ProgressDialog;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HomeScreen extends BaseActivity implements ResponseInterface, AdapterConnections.FollowUser,
        LikeApi {
    private ProgressDialog progressDialog;
    private NonSwipeableViewPager viewPager;
    private int position = 1;
    private int prevPosition = 1;
    private ImageView lastItem;
    private ImageView homeTab, rewardsTab, resourceTab, moreTab, csrTab;
    private ImageView editCarIcon, addDataIcon, graphIcon, notificationImageView, searchIcon, searchIcon2;
    private TextView homeText, rewardsText, resourceText, moreText,csrText;
    private ImageView helpIcon;
    private TextView titleText;
    private TextView notificationTextView;
    private Impact impactFrag;
    private CSRV1 csr;
    private HomeV1 home;
    private More more;
    private AskV1 ask;
    private int apiCounter;
    private boolean isCarbonNeutralComplete = false;
    private int unread = 0;
    private int totalApiCount = 12;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    private ArrayList<AverageEngagementModel> averageEngagementModels = new ArrayList<>();
    public FurnaceAuditModel furnaceAuditModel;
    public YeartodateModel yeartodateModel;
    public UserModel userModel;
    private ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private ArrayList<MainFeedModel> mainFeedModels = new ArrayList<>();
    private ArrayList<CSRModel> csrList = new ArrayList<>();
    public boolean isResourcesTab = false;
    public boolean isEditInterests = false;
    public boolean isInterestUpdated = false;

    private ArrayList<FoodModel> foodModels = new ArrayList<>();
    private CarbonNeutralModel carbonNeutralModel;
    private ArrayList<FlightModel> flightModels = new ArrayList<>();
    private ArrayList<YeartodateModel> yeartodateModels = new ArrayList<>();
    private ArrayList<UserModel> usersList = new ArrayList<>();
    private ArrayList<TrendingHashTagModel> trendingHashTagModels = new ArrayList<>();
    private boolean allLoaded;
    private boolean isReached;
    private boolean permissionNotGranted;
    private String shareText = "";
    private int count = 0;
    private boolean isRefreshTrees = false;

    private PendingIntent mPendingIntent;
    private Boolean isFromCanada = false;
    private int fkReferenceID = -1;
    int backgroundColor = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_navigation_v1);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                backgroundColor = LutaPreferences.getInstance().getAppColor(this);
            }
        }
        setIds();
        notificationPermission();
    }

    private void notificationPermission() {
        boolean isFirstTimeOpenApp = LutaPreferences.getInstance().getPref().getBoolean(Commons.isFirstTimeOpenApp, true);
        if (isFirstTimeOpenApp) {
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.isFirstTimeOpenApp, false).apply();
            requestNotificationPermission();
        }

    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_REQUEST_CODE
                );
            }
        }
    }


    private void setIds() {
        RelativeLayout homeView = findViewById(R.id.homeView);
        RelativeLayout rewardsView = findViewById(R.id.rewardsView);
        RelativeLayout resourcesView = findViewById(R.id.resourcesView);
        RelativeLayout moreView = findViewById(R.id.moreView);
        RelativeLayout csrView = findViewById(R.id.csrView);
        homeTab = findViewById(R.id.homeTab);
        rewardsTab = findViewById(R.id.rewardsTab);
        resourceTab = findViewById(R.id.resourcesTab);
        moreTab = findViewById(R.id.moreTab);
        csrTab = findViewById(R.id.csrTab);
        csrText = findViewById(R.id.csrText);
        homeText = findViewById(R.id.homeText);
        rewardsText = findViewById(R.id.rewardsText);
        resourceText = findViewById(R.id.resourceText);
        moreText = findViewById(R.id.moreText);
        editCarIcon = findViewById(R.id.editCarIcon);
        addDataIcon = findViewById(R.id.addDataIcon);
        notificationImageView = findViewById(R.id.notificationImageView);
        helpIcon = findViewById(R.id.helpIcon);
        searchIcon = findViewById(R.id.searchIcon);
        searchIcon2 = findViewById(R.id.searchIcon2);
        graphIcon = findViewById(R.id.graphIcon);
        titleText = findViewById(R.id.titleText);
        notificationTextView = findViewById(R.id.notificationTextView);
        isFromCanada = Commons.getBoolean(Commons.isFromCanada);
        homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
        homeText.setTextColor(getResources().getColor(R.color.iconInactiveColor));

        notificationImageView.setOnClickListener(view -> {
            unread = 0;
            notificationTextView.setVisibility(View.GONE);
            Intent intent = new Intent(this, NotificationScreen.class);
            intent.putExtra("yeartodateModel", yeartodateModel);
            intent.putExtra("furnaceAuditModel", furnaceAuditModel);
            intent.putExtra("airConditionAuditModel", airConditionAuditModel);
            intent.putExtra("userModel", userModel);
            if (impactFrag != null && impactFrag.isAdded()) {
                intent.putExtra("netImpact", impactFrag.netImpact);
            } else {
                intent.putExtra("netImpact", 0.0);
            }
            startActivityForResult(intent, 126);
        });

        searchIcon.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchQuestionScreenV1.class);
            startActivity(intent);
        });
        searchIcon2.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchQuestionScreenV1.class);
            startActivity(intent);
        });

        helpIcon.setOnClickListener(view -> {
            String[] address = {"help@lutaapp.com"};
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:")); // only email apps should handle this
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, Commons.isRogersEnable() ? getString(R.string.str_from_tree_canada_carbon_tracker_user_rogers) : getString(R.string.str_from_tree_canada_carbon_tracker_user));
            emailIntent.putExtra(Intent.EXTRA_EMAIL, address);
            emailIntent.putExtra(Intent.EXTRA_TEXT, "");
            try {
                startActivity(Intent.createChooser(emailIntent, getString(R.string.str_send_mail)));
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(this, getString(R.string.no_email_text), Toast.LENGTH_SHORT).show();
            }
        });

        editCarIcon.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_f_t), false);
                return;
            }
            if (isEditInterests) {
                Intent intent = new Intent(this, ChooseYourInterest.class);
                intent.putExtra("userModel", userModel);
                startActivityForResult(intent, 125);
            } else {
                Intent intent = new Intent(this, AddCar.class);
                if (userModel.carModel != null) {
                    intent.putExtra("updateCar", true);
                    intent.putExtra("carModel", userModel.carModel);
                }
                startActivityForResult(intent, 111);
            }
        });

        graphIcon.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_first_t), false);
                return;
            }
            Intent intent = new Intent(this, DailyEnagementGraph.class);
            startActivity(intent);
        });

        viewPager = findViewById(R.id.viewPager);

        homeView.setOnClickListener(view -> {
            setTab(1);
            setTitleTextAndIcons(1);
        });

        if (isFromCanada) {
            rewardsView.setVisibility(View.VISIBLE);
        } else {
            rewardsView.setVisibility(View.GONE);
        }
        if (isLutaDemoEnable()) {
            rewardsView.setVisibility(View.GONE);
            csrView.setVisibility(View.VISIBLE);
        }
        rewardsView.setOnClickListener(view -> {
            setTab(2);
            setTitleTextAndIcons(2);
        });
        csrView.setOnClickListener(view -> {
            setTab(2);
            setTitleTextAndIcons(2);
        });

        resourcesView.setOnClickListener(view -> {
            setTab(3);
            setTitleTextAndIcons(3);
        });

        moreView.setOnClickListener(view -> {
            setTab(4);
            setTitleTextAndIcons(4);
        });

        callApis();
    }

    public void setTitleTextAndIcons(int pageNum) {

        if (graphIcon.getVisibility() != View.GONE) {
            graphIcon.setVisibility(View.GONE);
        }
        if (addDataIcon.getVisibility() != View.GONE) {
            addDataIcon.setVisibility(View.GONE);
        }
        if (notificationImageView.getVisibility() != View.GONE) {
            notificationImageView.setVisibility(View.GONE);
        }
        if (notificationTextView.getVisibility() != View.GONE) {
            notificationTextView.setVisibility(View.GONE);
        }
        if (editCarIcon.getVisibility() != View.GONE) {
            editCarIcon.setVisibility(View.GONE);
        }
        if (searchIcon.getVisibility() != View.GONE) {
            searchIcon.setVisibility(View.GONE);
        }
        if (searchIcon2.getVisibility() != View.GONE) {
            searchIcon2.setVisibility(View.GONE);
        }
        if (helpIcon.getVisibility() != View.VISIBLE) {
            helpIcon.setVisibility(View.VISIBLE);
        }
        if (unread > 0) {
            notificationTextView.setText(String.valueOf(unread));
            notificationTextView.setVisibility(View.VISIBLE);
        } else {
            notificationTextView.setVisibility(View.GONE);
        }

        if (pageNum == 1) {
            titleText.setText(getString(R.string.daily));
            if (notificationImageView.getVisibility() != View.VISIBLE) {
                notificationImageView.setVisibility(View.VISIBLE);
            }
        } else if (pageNum == 2) {
            titleText.setText(getString(R.string.str_csr));
            isEditInterests = false;
            if (notificationImageView.getVisibility() != View.VISIBLE) {
                notificationImageView.setVisibility(View.VISIBLE);
            }
        } else if (pageNum == 3) {
            titleText.setText(getString(R.string.str_community_hub));
            isEditInterests = true;
            notificationTextView.setVisibility(View.GONE);
            notificationImageView.setVisibility(View.GONE);
            helpIcon.setVisibility(View.GONE);

            if (isLutaDemoEnable()) {
                if (editCarIcon.getVisibility() != View.GONE) {
                    editCarIcon.setVisibility(View.GONE);
                }
            } else {
                if (editCarIcon.getVisibility() != View.VISIBLE) {
                    editCarIcon.setVisibility(View.VISIBLE);
                }
            }

            if (searchIcon.getVisibility() != View.VISIBLE) {
                searchIcon.setVisibility(View.VISIBLE);
            }

        /*    if (userModel != null && (userModel.userCategoryInfo == null || userModel.userCategoryInfo.size() == 0)) {
                Intent intent = new Intent(this, ChooseYourInterest.class);
                intent.putExtra("userModel", userModel);
                intent.putExtra("isSignup", true);
                startActivityForResult(intent, 125);
            }*/
        } else if (pageNum == 4) {
            if (notificationImageView.getVisibility() != View.VISIBLE) {
                notificationImageView.setVisibility(View.VISIBLE);
            }

            titleText.setText(R.string.more_t);
        }
    }

    private void setBottomView(int position, ImageView item) {
        if (item != null) {
            if (position == 0) {
                homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                homeText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 1) {
                if (isLutaDemoEnable()){
                    csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                    csrText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
                }else {
                    rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                    rewardsText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
                }
            } else if (position == 2) {
                resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                resourceText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 3) {
                moreTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                moreText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            }
        }
    }

    public void setTab(int whichTab) {
        if (whichTab == 1) {
            setBottomView(position, lastItem);
            viewPager.setCurrentItem(0, false);
            position = 0;
            lastItem = homeTab;
            if (Commons.isLutaDemoEnable()) {
                homeTab.setImageTintList(ColorStateList.valueOf(backgroundColor));
                homeText.setTextColor(backgroundColor);
            } else {
                homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                homeText.setTextColor(getResources().getColor(R.color.appColor));
            }

        } else if (whichTab == 2) {
            if (isLutaDemoEnable()) {
                setBottomView(position, lastItem);
                position = 1;
                lastItem = csrTab;
                viewPager.setCurrentItem(1, false);
                if (Commons.isLutaDemoEnable()) {
                    csrTab.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    csrText.setTextColor(backgroundColor);
                } else {
                    csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                    csrText.setTextColor(getResources().getColor(R.color.appColor));
                }
            }else  {
                setBottomView(position, lastItem);
                position = 1;
                lastItem = rewardsTab;
                viewPager.setCurrentItem(1, false);
                if (Commons.isLutaDemoEnable()) {
                    rewardsTab.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    rewardsText.setTextColor(backgroundColor);
                } else {
                    rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                    rewardsText.setTextColor(getResources().getColor(R.color.appColor));
                }
            }


        } else if (whichTab == 3) {
            setBottomView(position, lastItem);
            position = 2;
            lastItem = resourceTab;
            viewPager.setCurrentItem(2, false);
            if (Commons.isLutaDemoEnable()) {
                resourceTab.setImageTintList(ColorStateList.valueOf(backgroundColor));
                resourceText.setTextColor(backgroundColor);
            } else {
                resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                resourceText.setTextColor(getResources().getColor(R.color.appColor));
            }

        } else if (whichTab == 4) {
            setBottomView(position, lastItem);
            position = 3;
            lastItem = moreTab;
            viewPager.setCurrentItem(3, false);
            if (Commons.isLutaDemoEnable()) {
                moreTab.setImageTintList(ColorStateList.valueOf(backgroundColor));
                moreText.setTextColor(backgroundColor);
            } else {
                moreTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                moreText.setTextColor(getResources().getColor(R.color.appColor));
            }
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("deleteAccount")) {
            try {
                FirebaseMessaging.getInstance().deleteToken();
            } catch (Exception e) {
                e.printStackTrace();
            }

            LutaPreferences.getInstance().getEditor().clear().apply();

            Intent intent = new Intent(this, WelcomeScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else if (apiTag.equalsIgnoreCase("hashTagsList")) {
            trendingHashTagModels = TrendingHashTagModel.getTrendingHashTags(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(Commons.furanceGetApi)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }

            counter();
        }  else if (apiTag.equalsIgnoreCase("furnaceAudit")) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }

            if (impactFrag != null && impactFrag.isAdded()) {
                impactFrag.setFurnace(furnaceAuditModel);
            }
        } else if (apiTag.equalsIgnoreCase(Commons.airGetApi)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }

            counter();
        } else if (apiTag.equalsIgnoreCase("acAuditUpdate")) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }
            if (impactFrag != null && impactFrag.isAdded()) {
                impactFrag.setAc(airConditionAuditModel);
            }
        } else if (apiTag.equalsIgnoreCase("getAveragedailytravel")) {
            averageEngagementModels = AverageEngagementModel.getAverageEngagements(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase("getContestCount")) {
            count = Commons.getJsonInt(jsonElement.getAsJsonObject(), "count");

            counter();
        } else if (apiTag.equalsIgnoreCase(UsergetApi)) {
            userModel = UserModel.getUserModel(jsonElement);

            if (userModel != null) {
                LutaPreferences.getInstance().getEditor().putInt(Commons.coins, userModel.rewards_points).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, userModel.air_mile_collector_number).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.username).apply();

                LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.province, userModel.province_territory_livein).apply();

                if (userModel.province_territory_livein.contains("live in Canada")) {
                    Commons.setBoolean(Commons.isFromCanada, false);
                } else {
                    Commons.setBoolean(Commons.isFromCanada, true);
                }
            }

            if (isInterestUpdated) {
                isInterestUpdated = false;
                if (ask != null) {
                    ask.pageNumber = 1;
                    ask.pastVisiblesItems = 0;
                    ask.visibleItemCount = 0;
                    ask.totalItemCount = 0;
                    ask.totalitems = 0;
                    ask.loading = true;
                    ask.questionModels.clear();
                    ask.mainFeedModels.clear();
                }
                if (Commons.isRogersEnable() ) {
                    getMainFeed(this, 1, getQuestionsRefreshApi);
                } else {
                    getQuestionV1(this, 1, getQuestionsRefreshApi);
                }

            } else {
                counter();
            }
        } else if (apiTag.equalsIgnoreCase(getFood)) {
            foodModels = FoodModel.getFood(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(getCarbonFootPrint) || apiTag.equalsIgnoreCase(getCarbonFootPrintNoProgress)) {
            carbonNeutralModel = CarbonNeutralModel.getCarbons(jsonElement);

            if (apiTag.equalsIgnoreCase(getCarbonFootPrintNoProgress)) {
                if (impactFrag != null && impactFrag.isAdded()) {
                    impactFrag.setCarbonNeutral(carbonNeutralModel);
                }
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(getFlight)) {
            flightModels = FlightModel.getFlight(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(getFoodRefresh)) {
            foodModels = FoodModel.getFood(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(getFlightRefresh)) {
            flightModels = FlightModel.getFlight(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(getQuestionsApi)) {
            if (Commons.isRogersEnable() ) {
                mainFeedModels = MainFeedModel.getMainFeed(jsonElement);
            } else {
                questionModels = QuestionModel.getQuestionModels(jsonElement);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(getQuestionsRefreshApi)) {
            if (Commons.isRogersEnable() ) {
                mainFeedModels = MainFeedModel.getMainFeed(jsonElement);
                if (ask != null) {
                    ask.mainFeedModels.clear();
                    ask.setMainFeedAdapter(mainFeedModels, userModel);
                }
            } else {
                questionModels = QuestionModel.getQuestionModels(jsonElement);
                if (ask != null) {
                    ask.questionModels.clear();
                    ask.setAdapter(questionModels, userModel);
                }
            }

        } else if (apiTag.equalsIgnoreCase(getQuestionsLoadApi)) {
            if (Commons.isRogersEnable() ) {
                mainFeedModels = MainFeedModel.getMainFeed(jsonElement);
                if (ask != null) {
                    ask.setMainFeedAdapterLoad(mainFeedModels, userModel);
                }
            } else {
                questionModels = QuestionModel.getQuestionModels(jsonElement);
                if (ask != null) {
                    ask.setAdapterLoad(questionModels, userModel);
                }
            }

        } else if (apiTag.equalsIgnoreCase("yearTodate")) {
            yeartodateModels = YeartodateModel.getYearToDateList(jsonElement);
            if (!yeartodateModels.isEmpty()) {
                yeartodateModel = yeartodateModels.get(0);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase("yearTodateRefresh")) {
            yeartodateModels = YeartodateModel.getYearToDateList(jsonElement);
            if (!yeartodateModels.isEmpty()) {
                yeartodateModel = yeartodateModels.get(0);
            }
            if (impactFrag != null && impactFrag.isAdded()) {
                impactFrag.setData(yeartodateModels);
            }

            if (home != null && home.isAdded()) {
                home.setData(yeartodateModels, userModel);
            }

            if (isRefreshTrees) {
                isRefreshTrees = false;
                if (impactFrag != null) {
                    impactFrag.refreshUser = true;
                    impactFrag.myactions.performClick();
                }
            }
        } else if (apiTag.equalsIgnoreCase("usersuggestion")) {
            usersList = UserModel.getUserModelList(jsonElement);

            if (ask != null) {
                ask.setConnections(usersList);
            }
        } else if (apiTag.equalsIgnoreCase("usersuggestionLoadMore")) {
            usersList = UserModel.getUserModelList(jsonElement);

            if (ask != null) {
                ask.setConnectionsLoad(usersList);
            }
        } else if (apiTag.equalsIgnoreCase(changePassword)) {

            String message = Commons.getJsonString(jsonElement.getAsJsonObject(), "msg");
            showSnackbar(this, message, true);
        } else if (apiTag.equalsIgnoreCase(Commons.listAlerts)) {
            ArrayList<NotificationsModel> notificationsModels = NotificationsModel.getNotifications(jsonElement);
            counter();
            if (notificationsModels.size() > 0) {
                unread = 0;

                for (int i = 0; i < notificationsModels.size(); i++) {
                    if (notificationsModels.get(i).message_status.equalsIgnoreCase("0")) {
                        unread = unread + 1;
                    }
                }

                if (unread > 0) {
                    notificationTextView.setText(String.valueOf(unread));
                    notificationTextView.setVisibility(View.VISIBLE);
                } else {
                    notificationTextView.setVisibility(View.GONE);
                }

                notificationTextView.setVisibility(View.GONE);
            } else {
                unread = 0;
            }
        }
        else if (apiTag.equalsIgnoreCase("getChallengeByCommentId")) {
                String jsonString = jsonElement.toString();
                ChallengesModel challenge = ChallengesModel.fromJsonString(jsonString);

                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(challenge);

                Log.d("challengesModelJson==>", challengesModelJson);
                Intent intent = new Intent(this, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("groupId", fkReferenceID);
                intent.putExtra("isFromChallengeFeed", true);
                startActivity(intent);
        }
        else if (apiTag.equalsIgnoreCase("getquestionsbyanswer")) {
            Gson gson = new Gson();
            String communityJson = gson.toJson(jsonElement);
            JsonObject root = jsonElement.getAsJsonObject();
            // Extract top-level fields
            int questionId = root.get("id").getAsInt();
            Intent intent = new Intent(this, AnswersScreen.class);
            intent.putExtra("questionId", questionId);
            intent.putExtra("fkReferenceID", fkReferenceID);
            startActivity(intent);
        } else if (apiTag.equalsIgnoreCase(getCSRLoadApi)) {
            Log.e("CSR_JSON_ELEMENT", "➡ " + jsonElement);
            try {
                if (csr == null) {
                    csr = new CSRV1();  // <-- your fragment/class
                }

                if (csr.csrModelList == null) {
                    csr.csrModelList = new ArrayList<>();
                }

                csr.csrModelList.clear();

                Type listType = new TypeToken<ArrayList<CSRModel>>() {
                }.getType();
                csrList = new Gson().fromJson(jsonElement, listType);

                if (csrList != null)
                    csr.csrModelList.addAll(csrList);
                csr.setCSRAdapter(csrList);

                Log.d("CSR_DATA", "List Size: " + csrList.size());

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void follow(int userid) {
        followUser(this, userid, "followUser");
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }

    private static class ViewPagerAdapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();

        private ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        void addFragment(Fragment fragment) {
            mFragmentList.add(fragment);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return null;
        }
    }

    private void setViewPager(ViewPager viewPager) {
        home = new HomeV1();
        if (isLutaDemoEnable()){
            csr = new CSRV1();
        }else {
            impactFrag = new Impact();
        }
        ask = new AskV1();
        more = new More();

        ViewPagerAdapter fragmentAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        fragmentAdapter.addFragment(home);
        if (isLutaDemoEnable()){fragmentAdapter.addFragment(csr);}
        else {fragmentAdapter.addFragment(impactFrag);}
        fragmentAdapter.addFragment(ask);
        fragmentAdapter.addFragment(more);
        viewPager.setAdapter(fragmentAdapter);
        viewPager.setOffscreenPageLimit(4);
    }

    public void counter() {
        apiCounter = apiCounter + 1;
        Log.e("checkCounter", "apiCounter: " + apiCounter + " totalApiCount " + totalApiCount);
        if (apiCounter == totalApiCount) {

            setViewPager(viewPager);

            if (getIntent().getBooleanExtra("isFromOnBoarding", false) && isFromCanada) {
                if (isLutaDemoEnable()) {
                    csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                    csrText.setTextColor(getResources().getColor(R.color.appColor));
                }else {
                    rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                    rewardsText.setTextColor(getResources().getColor(R.color.appColor));
                }
                setTab(2);
                setTitleTextAndIcons(2);

                showDialogForFirstTimeVisit();
            } else if (getIntent().getBooleanExtra("isFromSkipInterView", false) && isFromCanada) {
                if (isLutaDemoEnable()) {
                    csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                    csrText.setTextColor(getResources().getColor(R.color.appColor));
                }else {
                rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                rewardsText.setTextColor(getResources().getColor(R.color.appColor));
                }
                setTab(2);
                setTitleTextAndIcons(2);
            } else if (getIntent().getBooleanExtra("isFromCarbonNeutralPayment", false)) {
                if (isFromCanada) {
                    if (isLutaDemoEnable()) {
                        csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                        csrText.setTextColor(getResources().getColor(R.color.appColor));
                    }else {
                        rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                        rewardsText.setTextColor(getResources().getColor(R.color.appColor));
                    }
                    setTab(2);
                    setTitleTextAndIcons(2);
                } else {
                    if (isLutaDemoEnable()) {
                        lastItem = csrTab;
                    }else {
                        lastItem = rewardsTab;
                    }

                    setTab(3);
                    setTitleTextAndIcons(3);
                }

                isCarbonNeutralComplete = false;
                if (carbonNeutralModel != null && carbonNeutralModel.treetocarbonneutral <= 0) {
                    String number_of_trees = getIntent().getStringExtra("number_of_trees");
                    isCarbonNeutralComplete = true;
                    showCarbonNeutralCompleteDialog(number_of_trees);
                }
            } else {
                if (isLutaDemoEnable()) {
                    lastItem = csrTab;
                }else {
                    lastItem = rewardsTab;
                }
                    setTab(3);
                    setTitleTextAndIcons(3);
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                if (!isDestroyed() && progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                if (ask != null) {
                    if (Commons.isRogersEnable() ) {
                        ask.setMainFeedAdapter(mainFeedModels, userModel);
                    } else {
                        ask.setAdapter(questionModels, userModel);
                    }

                }
                return;
            }
            LutaPreferences.getInstance().getEditor().putInt(Commons.deepLink, 0).apply();

            new Handler(Looper.myLooper()).postDelayed(() -> {

                allLoaded = true;
                onResume();

                if (more != null) {
                    more.setView(userModel);
                }

                if (impactFrag != null && impactFrag.isAdded()) {
                    impactFrag.setAc(airConditionAuditModel);
                    impactFrag.setFurnace(furnaceAuditModel);
                    impactFrag.setData(yeartodateModels);
                    impactFrag.setUser(userModel);

                    impactFrag.setVisibilityForFoodFLight(foodModels, flightModels);
                    impactFrag.setCarbonNeutral(carbonNeutralModel);
                }

                if (home != null && home.isAdded()) {
                    home.setData(yeartodateModels, userModel);
                }

                if (ask != null && ask.isAdded()) {
                    ask.setTrending(trendingHashTagModels);
                    if (Commons.isRogersEnable() ) {
                        ask.setMainFeedAdapter(mainFeedModels, userModel);
                    } else {
                        ask.setAdapter(questionModels, userModel);
                    }
                    ask.setQuizContest(count);
                } else {
                    Intent intent = new Intent(this, HomeScreen.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();

                    return;
                }
                if (csr != null && csr.isAdded()) {
                    csr.setCSRAdapter(csrList);
                }
                if (!isDestroyed() && progressDialog != null && progressDialog.isShowing()) {
                    try {
                        progressDialog.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                if (getIntent().getBooleanExtra("fromNotification", false) &&
                        (getIntent().getBooleanExtra("notifyType", false) || getIntent().getBooleanExtra("isChallenge", false))) {
                        Log.d("checkCounter","isChallenge");

                    String notification_id = getIntent().getStringExtra("notification_id");

                    String type = getIntent().getStringExtra("type");

                    if (type != null && type.equalsIgnoreCase("26")) {
                        if (isFromCanada) {
                            if (isLutaDemoEnable()) {
                                csrTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                                csrText.setTextColor(getResources().getColor(R.color.appColor));
                            }else {
                                rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appColor)));
                                rewardsText.setTextColor(getResources().getColor(R.color.appColor));
                            }
                            setTab(2);
                            setTitleTextAndIcons(2);
                        } else {
                            if (isLutaDemoEnable()) {
                                lastItem = csrTab;
                            }else {
                                lastItem = rewardsTab;
                            }
                            setTab(3);
                            setTitleTextAndIcons(3);
                        }
                    }
                    else if (type != null && type.equalsIgnoreCase("17")) {
                        Intent intent = new Intent(this, DailyGHGAutomated.class);
                        intent.putExtra("pushNotification", true);
                        startActivity(intent);
                    }
                    else if (type != null && (type.equalsIgnoreCase("20") || type.equalsIgnoreCase("19"))) {
                        Intent intent = new Intent(this, FlightWeekV1.class);
                        startActivityForResult(intent, 122);
                    }
                    else if (type != null && (type.equalsIgnoreCase("21") || type.equalsIgnoreCase("18"))) {
                        Intent intent = new Intent(this, FoodEatV1.class);
                        startActivityForResult(intent, 121);
                    }
                    else if (type != null && (type.equalsIgnoreCase("27") || type.equalsIgnoreCase("28"))) {
                        Intent intent = new Intent(this, ContestsScreen.class);
                        startActivity(intent);
                    }
                    else if (getIntent().getBooleanExtra("followUser", false)) {
                        Intent intent = new Intent(HomeScreen.this, OtherUserProfileScreen.class);
                        intent.putExtra("isDynamicLink", true);
                        intent.putExtra("userId", Integer.parseInt(notification_id));
                        startActivity(intent);
                    }
                    else if (getIntent().getBooleanExtra("isChallenge", false)) {
                        getChallengebycommentId(this,notification_id, "getChallengeByCommentId");
                        fkReferenceID = Integer.parseInt(notification_id);

                    }  else if(type != null && type.equalsIgnoreCase("16")) {
                        fkReferenceID = Integer.parseInt(notification_id);
                        getCommunitycommentId(this,fkReferenceID, "getquestionsbyanswer");

                    }
                    else {
                        String alert_id = getIntent().getStringExtra("alert_id");
                        if (alert_id != null) {
                            readOneMessage(this, alert_id, "accesstoken");
                        }

                        Intent intent = new Intent(HomeScreen.this, AnswersScreen.class);
                        intent.putExtra("isDynamicLink", true);
                        intent.putExtra("questionId", Integer.parseInt(notification_id));
                        startActivityForResult(intent, 333);
                    }
                } else if (!isCarbonNeutralComplete && unread > 0) {
                    unread = 0;
                    notificationTextView.setVisibility(View.GONE);
                    Intent intent = new Intent(this, NotificationScreen.class);
                    intent.putExtra("yeartodateModel", yeartodateModel);
                    intent.putExtra("furnaceAuditModel", furnaceAuditModel);
                    intent.putExtra("airConditionAuditModel", airConditionAuditModel);
                    intent.putExtra("userModel", userModel);
                    if (impactFrag != null && impactFrag.isAdded()) {
                        intent.putExtra("netImpact", impactFrag.netImpact);
                    } else {
                        intent.putExtra("netImpact", 0.0);
                    }
                    startActivityForResult(intent, 126);
                } else if (userModel != null && userModel.location_permission_give.equalsIgnoreCase("0") && Commons.checkLocationPermission(this)) {

                    if (userModel.carModel != null) {
                        userModel.location_permission_give = "1";
                        updateUser(this, userModel, "updateUser");
                    } else {
                        Intent intent = new Intent(this, AddCar.class);
                        intent.putExtra("isOnBoarding", true);
                        intent.putExtra("isPermissionChange", true);
                        startActivityForResult(intent, 124);
                    }
                } else if (userModel != null && userModel.location_permission_give.equalsIgnoreCase("1") && !Commons.checkLocationPermission(this)) {
                    if (averageEngagementModels.size() > 0) {
                        userModel.location_permission_give = "0";
                        updateUser(this, userModel, "updateUser");
                    } else {
                        Intent intent = new Intent(this, DailyGHGV1.class);
                        intent.putExtra("homeScreen", true);
                        startActivityForResult(intent, 123);
                    }
                }

                isReached = true;
                if (getIntent().getAction() != null && getIntent().getAction().equalsIgnoreCase(Intent.ACTION_SEND)) {
                    shareText = getIntent().getStringExtra(Intent.EXTRA_TEXT);
                    Log.d("TAGGGGGGG", shareText);

                    Intent intent = new Intent(this, AskQuestionScreenV2.class);
                    intent.putExtra("userModel", userModel);
                    intent.putExtra("shareText", shareText);
                    intent.putExtra("isShare", true);
                    startActivityForResult(intent, 112);
                }
            }, 200);
        }
    }

    private void showCarbonNeutralCompleteDialog(String number_of_trees) {
        BottomSheetDialog carbonNeutralBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        carbonNeutralBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);
        View bottomSheetView = getLayoutInflater().inflate(R.layout.popup_carbon_neutral_complete, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView shareButton = bottomSheetView.findViewById(R.id.shareButton);
        TextView carbonNeutralInfoTextView1 = bottomSheetView.findViewById(R.id.carbonNeutralInfoTextView1);

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            carbonNeutralInfoTextView1.setText("Vous venez de planté " + number_of_trees + " arbres et avez gagné un badge neutre en carbone.");
        } else {
            carbonNeutralInfoTextView1.setText("You just planted " + number_of_trees + " tree(s) and earned a carbon neutral badge.");
        }
        closeImageView.setOnClickListener(view1 -> {
            carbonNeutralBottomSheet.dismiss();
        });
        shareButton.setOnClickListener(view1 -> {
            impactFrag.shareCarbonNeutral();
            carbonNeutralBottomSheet.dismiss();
        });

        carbonNeutralBottomSheet.setCancelable(true);
        carbonNeutralBottomSheet.setContentView(bottomSheetView);
        carbonNeutralBottomSheet.show();
        /*final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_carbon_neutral_complete);
        ImageView closeImageView = dialog.findViewById(R.id.closeImageView);
        TextView shareButton = dialog.findViewById(R.id.shareButton);
        closeImageView.setOnClickListener(view1 -> {
            dialog.dismiss();
        });
        shareButton.setOnClickListener(view1 -> {
            impactFrag.shareCarbonNeutral();
            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();*/
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 124 && resultCode == Activity.RESULT_OK) {
            userModel.location_permission_give = "1";
            updateUser(this, userModel, "updateUser");
        } else if (requestCode == 123 && resultCode == Activity.RESULT_OK) {
            userModel.location_permission_give = "0";
            updateUser(this, userModel, "updateUser");
        } else if (requestCode == 121 && resultCode == Activity.RESULT_OK) {
            getFood(this, Commons.getFoodRefresh);
            getyeartodateconsumption(this, "yearTodateRefresh");
        } else if (requestCode == 122 && resultCode == Activity.RESULT_OK) {
            getFlightAudit(this, Commons.getFlightRefresh);
            getyeartodateconsumption(this, "yearTodateRefresh");
        } else if (requestCode == 333) {
            listAlert(this, Commons.listAlerts);
        } else if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    this.userModel.carModel = data.getParcelableExtra("carInfo");
                    more.setView(userModel);
                }
            }
        } else if (requestCode == 113 && resultCode == RESULT_OK) {
            permissionNotGranted = true;
        } else if (requestCode == 112 && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("isImage", false)) {
                setTab(4);
                setTitleTextAndIcons(4);
            } else {
                if (data != null && data.getBooleanExtra("updateProfile", false)) {
                    isInterestUpdated = true;
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    getUserDetailsById(this, userId, UsergetApi);
                    return;
                }

                if (ask != null) {
                    ask.pageNumber = 1;
                    ask.pastVisiblesItems = 0;
                    ask.visibleItemCount = 0;
                    ask.totalItemCount = 0;
                    ask.totalitems = 0;
                    ask.loading = true;
                    ask.questionModels.clear();
                    ask.mainFeedModels.clear();
                }
                if (Commons.isRogersEnable() ) {
                    getMainFeed(this, 1, getQuestionsRefreshApi);
                } else {
                    getQuestionV1(this, 1, getQuestionsRefreshApi);
                }

            }
        } else if (requestCode == 125 && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("notSelected", false)) {
                setTab(prevPosition + 1);
                setTitleTextAndIcons(prevPosition + 1);
            } else {
                isInterestUpdated = true;
                int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                getUserDetailsById(this, userId, UsergetApi);
            }
        } else if (requestCode == 126 && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("checkImpact", false) && isFromCanada) {
                setTab(2);
                setTitleTextAndIcons(2);
            } else {
                setTab(3);
                setTitleTextAndIcons(3);
            }
        } else if (requestCode == 127 && resultCode == RESULT_OK) {
            if (isFromCanada) {
                setTab(2);
                setTitleTextAndIcons(2);
                isRefreshTrees = true;
                getyeartodateconsumption(this, "yearTodateRefresh");
            } else {
                setTab(3);
                setTitleTextAndIcons(3);
            }
        } else if (requestCode == 114 && resultCode == RESULT_OK) {
            if (impactFrag != null) {
                impactFrag.refreshUser = true;
                impactFrag.myactions.performClick();
            }
        }
    }

    private void callApis() {
        totalApiCount = 12;
        apiCounter = 0;

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            //totalApiCount = 1;
            //progressDialog = ProgressDialog.show(this);
            //getdeals(this, Commons.newsLetterApi);
            totalApiCount = 1;
            progressDialog = ProgressDialog.show(this);
            if (Commons.isRogersEnable() ) {
                getMainFeed(this, 1, getQuestionsApi);
            } else {
                getQuestionV1(this, 1, getQuestionsApi);
            }

            return;
        }
        progressDialog = ProgressDialog.show(this);

        getCarbonFootPrintAudit(this, getCarbonFootPrint);
        if (Commons.isRogersEnable() ) {
            getMainFeed(this, 1, getQuestionsApi);
        } else {
            getQuestionV1(this, 1, getQuestionsApi);
        }
        if (Commons.isLutaDemoEnable()) {
            getCsr(this, getCSRLoadApi);
        }
        listAlert(this, Commons.listAlerts);
        getAirConditionAudit(this, Commons.airGetApi);
        getFurnaceAudit(this, Commons.furanceGetApi);
        getUserDetailsById(this, userId, UsergetApi);
        getFood(this, getFood);
        getFlightAudit(this, getFlight);
        gettrendinghashtag(this, "hashTagsList");
        getyeartodateconsumption(this, "yearTodate");
        getAveragedailytravel(this, "getAveragedailytravel");
        getContestCount(this, "getContestCount");

        FirebaseDynamicLinks.getInstance()
                .getDynamicLink(getIntent())
                .addOnSuccessListener(this, pendingDynamicLinkData -> {
                    // Get deep link from result (may be null if no link is found)
                    if (pendingDynamicLinkData != null) {
                        String deepLinkStr = pendingDynamicLinkData.getLink().toString();

                        if (deepLinkStr.contains("certificate_url=")) {
                            String questionId = deepLinkStr.split("certificate_url=", 2)[1];

                            Intent intent = new Intent(HomeScreen.this, WebViewActivity.class);
                            intent.putExtra("webview", 22);
                            intent.putExtra("url", questionId);
                            intent.putExtra("isDynamicLink", true);
                            startActivity(intent);
                        } else if (deepLinkStr.contains("questionId=")) {
                            String questionId = deepLinkStr.split("questionId=", 2)[1].split("&answerId=", 2)[0];

                            Intent intent = new Intent(HomeScreen.this, AnswersScreen.class);
                            intent.putExtra("isDynamicLink", true);
                            intent.putExtra("questionId", Integer.parseInt(questionId));
                            startActivity(intent);
                        }
                    }
                })
                .addOnFailureListener(this, e -> {

                });
    }

    public void changePassword(String current, String newConfirm) {
        changePassword(this, current, newConfirm, changePassword);
    }

    public void showDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDialogForEstimatedPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_estimated, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showNetDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_new_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showReducedDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_impact_reduced, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showFoodDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_food_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showFlightDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_flight_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void updateHomeScreen(YeartodateModel yeartodateModel) {
        if (home != null && home.isAdded()) {
            home.setData(yeartodateModel, userModel);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (allLoaded && !permissionNotGranted) {
            if (Commons.checkLocationPermission(this)) {
                if (checkActivityPermission(this)) {
                    setTripId();
                }
            }
        }

        if (allLoaded && isReached) {
            if (getIntent().getAction() != null && getIntent().getAction().equalsIgnoreCase(Intent.ACTION_SEND)) {

                String shareText = getIntent().getStringExtra(Intent.EXTRA_TEXT);
                Log.d("TAGGGGGGG", shareText);

                if (shareText.equalsIgnoreCase(this.shareText)) {
                    return;
                }

                this.shareText = shareText;

                Intent intent = new Intent(this, AskQuestionScreenV2.class);
                intent.putExtra("userModel", userModel);
                intent.putExtra("shareText", shareText);
                intent.putExtra("isShare", true);
                startActivityForResult(intent, 112);
            }
        }
    }

    private void setTripId() {
        AsyncTask.execute(() -> {
            if (!isMyServiceRunning(LocationService.class, this)) {

                List<ActivityTransition> transitions = new ArrayList<>();

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.IN_VEHICLE)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.IN_VEHICLE)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.WALKING)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.WALKING)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.RUNNING)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.RUNNING)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.ON_BICYCLE)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.ON_BICYCLE)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.STILL)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                                .build());

                transitions.add(
                        new ActivityTransition.Builder()
                                .setActivityType(DetectedActivity.STILL)
                                .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                                .build());

                ActivityTransitionRequest request = new ActivityTransitionRequest(transitions);


                //Intent mIntentService = new Intent(getAppContext(), DetectedActivitiesIntentService.class);
                //mPendingIntent = PendingIntent.getService(getAppContext(), 1, mIntentService, PendingIntent.FLAG_UPDATE_CURRENT);
                final String TRANSITIONS_RECEIVER_ACTION = "com.luta.trees.TRANSITIONS_RECEIVER_ACTION";

                Intent mIntentService = new Intent(TRANSITIONS_RECEIVER_ACTION);
                if (Build.VERSION.SDK_INT >= 34) {
                    mPendingIntent = PendingIntent.getBroadcast(this, 2, mIntentService, PendingIntent.FLAG_IMMUTABLE);
                } else {
                    mPendingIntent = PendingIntent.getBroadcast(this, 2, mIntentService, PendingIntent.FLAG_MUTABLE);
                }

                requestActivityUpdatesButtonHandler(request, mPendingIntent);
                TransitionBroadCastReceiver mTransitionsReceiver = new TransitionBroadCastReceiver();
                registerReceiver(mTransitionsReceiver, new IntentFilter(TRANSITIONS_RECEIVER_ACTION), Context.RECEIVER_EXPORTED);


                Intent serviceIntent = new Intent(this, LocationService.class);
                startService(serviceIntent);
                //bindService(serviceIntent, this, Context.BIND_AUTO_CREATE);
            }
        });
    }

    private void showDialogForFirstTimeVisit() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.str_thank_you_for_taking_the_interview_if_needed_you_can_change_your_initial_responses_through_the_carbon_trackers))
                .setCancelable(false)
                .setPositiveButton(getString(R.string.str_okay), (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void requestActivityUpdatesButtonHandler(ActivityTransitionRequest request, PendingIntent myPendingIntent) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        Task<Void> task = ActivityRecognition.getClient(getAppContext()).requestActivityTransitionUpdates(request, myPendingIntent);
        Log.d(TAG, "ENTEREDENTEREDENTERED ");

        task.addOnSuccessListener(
                result -> {
                    Log.d(TAG, "ENTEREDENTEREDENTERED " + result);
                }
        );

        task.addOnFailureListener(
                e -> {
                    Log.d(TAG, e.getLocalizedMessage());
                    // Handle error
                }
        );

    }
}