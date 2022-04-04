/*
package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.Get7DaysChallenge;
import static com.luta.carbon.calculator.utils.Commons.Get7DaysChallengeTab;
import static com.luta.carbon.calculator.utils.Commons.GetDailyChallenge;
import static com.luta.carbon.calculator.utils.Commons.GetDailyChallengeTab;
import static com.luta.carbon.calculator.utils.Commons.UsergetApi;
import static com.luta.carbon.calculator.utils.Commons.changePassword;
import static com.luta.carbon.calculator.utils.Commons.getFlight;
import static com.luta.carbon.calculator.utils.Commons.getFood;
import static com.luta.carbon.calculator.utils.Commons.getNrCanAutomobileAPi;
import static com.luta.carbon.calculator.utils.Commons.getQuestionsApi;
import static com.luta.carbon.calculator.utils.Commons.getQuestionsRefreshApi;
import static com.luta.carbon.calculator.utils.Commons.postDailyChallenge;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterConnections;
import com.luta.carbon.calculator.adapters.AdapterDailyGHGChallenge;
import com.luta.carbon.calculator.adapters.AdapterFeedQAndA;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.fragments.AskV1;
import com.luta.carbon.calculator.fragments.Challenge;
import com.luta.carbon.calculator.fragments.Home;
import com.luta.carbon.calculator.fragments.More;
import com.luta.carbon.calculator.fragments.Resources;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.DailyEngagementModel;
import com.luta.carbon.calculator.models.FlightModel;
import com.luta.carbon.calculator.models.FoodModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.models.LikeModel;
import com.luta.carbon.calculator.models.NotificationsModel;
import com.luta.carbon.calculator.models.NrCanAutoMobileAuditModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.models.TrendingHashTagModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.luta.carbon.calculator.utils.NonSwipeableViewPager;
import com.luta.carbon.calculator.utils.ProgressDialog;

import java.lang.reflect.Array;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BottomNavigation extends BaseActivity implements ResponseInterface, AdapterDailyGHGChallenge.DeleteDailyEntry,
        AdapterConnections.FollowUser, AdapterFeedQAndA.LikeApi {

    private ProgressDialog progressDialog;
    private NonSwipeableViewPager viewPager;
    private int position = 0;
    private int prevPosition = 0;
    private ImageView lastItem;
    private ImageView homeTab, challengeTab, rewardsTab, resourceTab, moreTab;
    private ImageView editCarIcon, addDataIcon, graphIcon, notificationImageView, searchIcon;
    private TextView homeText, challengeText, rewardsText, resourceText, moreText;
    private TextView titleText;
    private TextView notificationTextView;
    private Resources resourcesFrag;
    private Home home;
    private More more;
    private AskV1 ask;
    private Challenge challenge;
    private int apiCounter;
    private int unread = 0;
    private int totalApiCount = 12;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public UserModel userModel;
    public ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
    public ArrayList<DailyEngagementModel> last7EngagementModels = new ArrayList<>();
    private ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private String carType = "";
    private String modeOfTransportation = "";
    public String entryDate = "";
    public NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    private RelativeLayout myCarView, publicTransportView, carPoolView, motorBikeView, bikeView, walkView;
    private TextView myCarText, publicTransportText, carPoolText, motorBikeText, bikeText, walkText;
    public boolean isResourcesTab = false;
    public boolean isEditInterests = false;
    public boolean isInterestUpdated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_navigation);
        setIds();
    }

    private void setIds() {
        RelativeLayout homeView = findViewById(R.id.homeView);
        RelativeLayout challengeView = findViewById(R.id.challengeView);
        RelativeLayout rewardsView = findViewById(R.id.rewardsView);
        RelativeLayout resourcesView = findViewById(R.id.resourcesView);
        RelativeLayout moreView = findViewById(R.id.moreView);
        homeTab = findViewById(R.id.homeTab);
        challengeTab = findViewById(R.id.challengeTab);
        rewardsTab = findViewById(R.id.rewardsTab);
        resourceTab = findViewById(R.id.resourcesTab);
        moreTab = findViewById(R.id.moreTab);
        homeText = findViewById(R.id.homeText);
        challengeText = findViewById(R.id.challengeText);
        rewardsText = findViewById(R.id.rewardsText);
        resourceText = findViewById(R.id.resourceText);
        moreText = findViewById(R.id.moreText);
        editCarIcon = findViewById(R.id.editCarIcon);
        addDataIcon = findViewById(R.id.addDataIcon);
        notificationImageView = findViewById(R.id.notificationImageView);
        searchIcon = findViewById(R.id.searchIcon);
        graphIcon = findViewById(R.id.graphIcon);
        titleText = findViewById(R.id.titleText);
        notificationTextView = findViewById(R.id.notificationTextView);

        addDataIcon.setOnClickListener(view -> showDialog(this));

        notificationImageView.setOnClickListener(view -> {
            unread = 0;
            notificationTextView.setVisibility(View.GONE);
            Intent intent = new Intent(this, NotificationScreen.class);
            startActivity(intent);
        });

        searchIcon.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchQuestionScreenV1.class);
            startActivity(intent);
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
        setViewPager(viewPager);
        resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
        setTab(1);
        setTitleTextAndIcons(1);

        homeView.setOnClickListener(view -> {
            setTab(1);
            setTitleTextAndIcons(1);
        });

        challengeView.setOnClickListener(view -> {
            setTab(2);
            setTitleTextAndIcons(2);
        });

        rewardsView.setOnClickListener(view -> {
            setTab(3);
            setTitleTextAndIcons(3);
        });

        resourcesView.setOnClickListener(view -> {
            setTab(4);
            setTitleTextAndIcons(4);
        });

        moreView.setOnClickListener(view -> {
            setTab(5);
            setTitleTextAndIcons(5);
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

        if (pageNum == 1) {
            titleText.setText(getString(R.string.home_t));
            if (notificationImageView.getVisibility() != View.VISIBLE) {
                notificationImageView.setVisibility(View.VISIBLE);
            }

            if (unread > 0) {
                notificationTextView.setText(String.valueOf(unread));
                notificationTextView.setVisibility(View.VISIBLE);
            } else {
                notificationTextView.setVisibility(View.GONE);
            }
        } else if (pageNum == 2) {
            titleText.setText(getString(R.string.daily_ghg_t));
            */
/*if (graphIcon.getVisibility() != View.VISIBLE) {
                graphIcon.setVisibility(View.VISIBLE);
            }*//*

            if (addDataIcon.getVisibility() != View.VISIBLE) {
                addDataIcon.setVisibility(View.VISIBLE);
            }
            isEditInterests = false;
            if (editCarIcon.getVisibility() != View.VISIBLE) {
                editCarIcon.setVisibility(View.VISIBLE);
            }
        } else if (pageNum == 3) {
            titleText.setText("RBC Community Hub");
            isEditInterests = true;
            if (editCarIcon.getVisibility() != View.VISIBLE) {
                editCarIcon.setVisibility(View.VISIBLE);
            }
            if (searchIcon.getVisibility() != View.VISIBLE) {
                searchIcon.setVisibility(View.VISIBLE);
            }
        } else if (pageNum == 4) {
            titleText.setText(R.string.shop_green_text);
        } else if (pageNum == 5) {
            titleText.setText(R.string.more_t);
        }
    }

    private void setBottomView(int position, ImageView item) {
        if (item != null) {
            if (position == 0) {
                homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                homeText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 1) {
                challengeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                challengeText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 2) {
                rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                rewardsText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 3) {
                resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.iconInactiveColor)));
                resourceText.setTextColor(getResources().getColor(R.color.iconInactiveColor));
            } else if (position == 4) {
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
            homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            homeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 2) {
            setBottomView(position, lastItem);
            position = 1;
            lastItem = challengeTab;
            viewPager.setCurrentItem(1, false);
            challengeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            challengeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 3) {
            if (userModel != null && (userModel.userCategoryInfo == null || userModel.userCategoryInfo.size() == 0)) {
                prevPosition = position;
                Intent intent = new Intent(this, ChooseYourInterest.class);
                intent.putExtra("userModel", userModel);
                intent.putExtra("isSignup", true);
                startActivityForResult(intent, 125);
            }
            setBottomView(position, lastItem);
            position = 2;
            lastItem = rewardsTab;
            viewPager.setCurrentItem(2, false);
            rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            rewardsText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 4) {
            setBottomView(position, lastItem);
            position = 3;
            lastItem = resourceTab;
            viewPager.setCurrentItem(3, false);
            resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            resourceText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 5) {
            setBottomView(position, lastItem);
            position = 4;
            lastItem = moreTab;
            viewPager.setCurrentItem(4, false);
            moreTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            moreText.setTextColor(getResources().getColor(R.color.appGreen));
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("hashTagsList")) {
            ArrayList<TrendingHashTagModel> trendingHashTagModels = TrendingHashTagModel.getTrendingHashTags(jsonElement);
            if (ask != null) {
                ask.setTrending(trendingHashTagModels);
            }
        } else if (apiTag.equalsIgnoreCase(Commons.newsLetterApi)) {
            //ArrayList<NewsLetterModel> newsLetterModels = NewsLetterModel.getNewsLetterModels(jsonElement);
            //ArrayList<DealsModel> newsLetterModels = DealsModel.getDealsModel(jsonElement);
            //resourcesFrag.setAdapter(newsLetterModels);
            counter();
        } else if (apiTag.equalsIgnoreCase(Commons.furanceGetApi)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }
            counter();
        } */
/*else if (apiTag.equalsIgnoreCase(Commons.furanceGetRewardsApi)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }
            if (rewards != null) {
                rewards.setFurance(furnaceAuditModel);
            }
        }*//*
 else if (apiTag.equalsIgnoreCase(Commons.airGetApi)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }
            counter();
        }*/
/* else if (apiTag.equalsIgnoreCase(Commons.airGetRewardsApi)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }

            if (rewards != null) {
                rewards.setAcAudit(airConditionAuditModel);
            }
        }*//*
 else if (apiTag.equalsIgnoreCase(Commons.automobileGetApi)) {
            ArrayList<AutoMobileAuditModel> automobileAudits = AutoMobileAuditModel.autoMobileAuditModels(jsonElement);
            if (automobileAudits.size() > 0) {
                autoMobileAuditModel = automobileAudits.get(automobileAudits.size() - 1);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(UsergetApi)) {
            userModel = UserModel.getUserModel(jsonElement);

            if (userModel != null) {
                LutaPreferences.getInstance().getEditor().putInt(Commons.coins, userModel.rewards_points).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, userModel.air_mile_collector_number).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.username).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.email, userModel.email_address).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();
            }

            if (isInterestUpdated) {
                isInterestUpdated = false;
                getQuestionV1(this, 1, getQuestionsRefreshApi);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(GetDailyChallenge)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            counter();
        } else if (apiTag.equalsIgnoreCase(Get7DaysChallenge)) {
            last7EngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            counter();
        } else if (apiTag.equalsIgnoreCase(Get7DaysChallengeTab)) {
            last7EngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            getUserDailyEngagement(this, entryDate, GetDailyChallengeTab);
        } else if (apiTag.equalsIgnoreCase(GetDailyChallengeTab)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            challenge.setView(dailyEngagementModels, last7EngagementModels);
        } else if (apiTag.equalsIgnoreCase(postDailyChallenge)) {
            getUserEngagementOfLastSevenDays(this, Get7DaysChallengeTab);
        } else if (apiTag.equalsIgnoreCase(getNrCanAutomobileAPi)) {
            ArrayList<NrCanAutoMobileAuditModel> nrCanAutoMobileAuditModels = NrCanAutoMobileAuditModel.nrCanAutoMobileAuditModels(jsonElement);
            if (nrCanAutoMobileAuditModels.size() > 0) {
                nrCanAutoMobileAuditModel = nrCanAutoMobileAuditModels.get(nrCanAutoMobileAuditModels.size() - 1);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(getFood)) {
            ArrayList<FoodModel> foodModels = FoodModel.getFood(jsonElement);
            if (foodModels.size() > 0) {
                home.setVisibilityForFoodFLight(true, foodModels.get(0).creationTimestamp);
            }else{
                home.setVisibilityForFoodFLight(true, 0);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(getFlight)) {
            ArrayList<FlightModel> flightModels = FlightModel.getFlight(jsonElement);
            if (flightModels.size() > 0) {
                home.setVisibilityForFoodFLight(false, flightModels.get(0).creationTimestamp);
            }else{
                home.setVisibilityForFoodFLight(false, 0);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(getQuestionsApi)) {
            questionModels = QuestionModel.getQuestionModels(jsonElement);

            counter();
        } else if (apiTag.equalsIgnoreCase(getQuestionsRefreshApi)) {
            questionModels = QuestionModel.getQuestionModels(jsonElement);
            if (ask != null) {
                ask.setAdapter(questionModels, userModel);
            }
        }  else if (apiTag.equalsIgnoreCase("usersuggestion")) {
            ArrayList<UserModel> usersList = UserModel.getUserModelList(jsonElement);
            if (ask != null) {
                ask.setConnections(usersList);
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
            } else {
                unread = 0;
            }
        }
    }

    @Override
    public void delete(DailyEngagementModel dailyEngagementModel) {
        deleteDailyEngagement(this, dailyEngagementModel.id, Commons.deleteDailyChallenge);

        for (int i = 0; i < dailyEngagementModels.size(); i++) {
            if (dailyEngagementModel.id == dailyEngagementModels.get(i).id) {
                dailyEngagementModels.remove(i);
                break;
            }
        }

        challenge.setView(dailyEngagementModels, last7EngagementModels);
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
        resourcesFrag = new Resources();
        home = new Home();
        ask = new AskV1();
        more = new More();
        challenge = new Challenge();

        ViewPagerAdapter fragmentAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        fragmentAdapter.addFragment(home);
        fragmentAdapter.addFragment(challenge);
        fragmentAdapter.addFragment(ask);
        fragmentAdapter.addFragment(resourcesFrag);
        fragmentAdapter.addFragment(more);
        viewPager.setAdapter(fragmentAdapter);
        viewPager.setOffscreenPageLimit(5);
    }

    public void showDialog(Context context) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, "Please login first", false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        myCarView = dialog.findViewById(R.id.myCarView);
        publicTransportView = dialog.findViewById(R.id.publicTransportView);
        carPoolView = dialog.findViewById(R.id.carPoolView);
        motorBikeView = dialog.findViewById(R.id.motorBikeView);
        bikeView = dialog.findViewById(R.id.bikeView);
        walkView = dialog.findViewById(R.id.walkView);

        myCarText = dialog.findViewById(R.id.myCarText);
        publicTransportText = dialog.findViewById(R.id.publicTransportText);
        carPoolText = dialog.findViewById(R.id.carPoolText);
        motorBikeText = dialog.findViewById(R.id.motorBikeText);
        bikeText = dialog.findViewById(R.id.bikeText);
        walkText = dialog.findViewById(R.id.walkText);

        RelativeLayout carPoolExtraLayout = dialog.findViewById(R.id.carPoolExtraLayout);
        SegmentedButtonGroup tabsView1 = dialog.findViewById(R.id.tabsView1);
        SegmentedButtonGroup tabsView = dialog.findViewById(R.id.tabsView);

        cancelIcon.setOnClickListener(view -> dialog.cancel());

        myCarView.setOnClickListener(view -> {
            setPopupBoxBackground(1);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            if (userModel == null || userModel.carModel == null) {
                Intent intent = new Intent(BottomNavigation.this, AddCar.class);
                startActivityForResult(intent, 111);
                return;
            }

            carType = userModel.carModel.car_type;
            modeOfTransportation = "0";
        });

        publicTransportView.setOnClickListener(view -> {
            setPopupBoxBackground(2);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "1";
            carType = "";
        });

        motorBikeView.setOnClickListener(view -> {
            setPopupBoxBackground(4);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }

            modeOfTransportation = "3";
            carType = "";
        });

        bikeView.setOnClickListener(view -> {
            setPopupBoxBackground(5);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "4";
            carType = "";
        });

        walkView.setOnClickListener(view -> {
            setPopupBoxBackground(6);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "5";
            carType = "";
        });

        carPoolView.setOnClickListener(view -> {
            setPopupBoxBackground(3);
            if (carPoolExtraLayout.getVisibility() != View.VISIBLE) {
                carPoolExtraLayout.setVisibility(View.VISIBLE);
            }
            modeOfTransportation = "2";
        });

        addButton.setOnClickListener(view -> {
            String kms = kmsEditText.getText().toString().trim();
            if (kms.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_how_km), false);
                return;
            }

            int number = 0;
            if (modeOfTransportation.equalsIgnoreCase("2")) {
                if (tabsView.getPosition() == 2) {
                    carType = "0";
                } else if (tabsView.getPosition() == 1) {
                    carType = "1";
                } else {
                    carType = "2";
                }
                number = tabsView1.getPosition() + 2;
            }

            DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0,
                    userId, entryDate, kms, modeOfTransportation, "",
                    carType, number, System.currentTimeMillis());
            addUserDailyEngagement(this, dailyEngagementModel, postDailyChallenge);

            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void setPopupBoxBackground(int i) {
        myCarView.setBackgroundResource(R.drawable.grey_box);
        publicTransportView.setBackgroundResource(R.drawable.grey_box);
        carPoolView.setBackgroundResource(R.drawable.grey_box);
        motorBikeView.setBackgroundResource(R.drawable.grey_box);
        bikeView.setBackgroundResource(R.drawable.grey_box);
        walkView.setBackgroundResource(R.drawable.grey_box);

        myCarText.setTextColor(getResources().getColor(R.color.black));
        publicTransportText.setTextColor(getResources().getColor(R.color.black));
        carPoolText.setTextColor(getResources().getColor(R.color.black));
        motorBikeText.setTextColor(getResources().getColor(R.color.black));
        bikeText.setTextColor(getResources().getColor(R.color.black));
        walkText.setTextColor(getResources().getColor(R.color.black));

        if (i == 1) {
            myCarView.setBackgroundResource(R.drawable.unselected_button);
            myCarText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 2) {
            publicTransportView.setBackgroundResource(R.drawable.unselected_button);
            publicTransportText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 3) {
            carPoolView.setBackgroundResource(R.drawable.unselected_button);
            carPoolText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 4) {
            motorBikeView.setBackgroundResource(R.drawable.unselected_button);
            motorBikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 5) {
            bikeView.setBackgroundResource(R.drawable.unselected_button);
            bikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 6) {
            walkView.setBackgroundResource(R.drawable.unselected_button);
            walkText.setTextColor(getResources().getColor(R.color.appGreen));
        }
    }

    public void counter() {
        apiCounter = apiCounter + 1;
        if (apiCounter == totalApiCount) {

            if (!isDestroyed() && progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                if (ask != null) {
                    ask.setAdapter(questionModels, userModel);
                }
                return;
            }
            LutaPreferences.getInstance().getEditor().putInt(Commons.deepLink, 0).apply();

            if (home != null) {
                home.setView(furnaceAuditModel, airConditionAuditModel, autoMobileAuditModel, nrCanAutoMobileAuditModel);
            }
            */
/*if (rewards != null) {
                rewards.setView(furnaceAuditModel, airConditionAuditModel, nrCanAutoMobileAuditModel, autoMobileAuditModel);
            }*//*

            if (more != null) {
                more.setView(userModel);
            }
            if (ask != null) {
                ask.setAdapter(questionModels, userModel);
            }
            if (challenge != null) {
                challenge.setView(dailyEngagementModels, last7EngagementModels);
            }

            if (getIntent().getBooleanExtra("fromNotification", false) &&
                    getIntent().getBooleanExtra("notifyType", false)) {
                String notification_id = getIntent().getStringExtra("notification_id");

                String alert_id = getIntent().getStringExtra("alert_id");
                if (alert_id != null) {
                    readOneMessage(this, alert_id, "accesstoken");
                }

                Intent intent = new Intent(BottomNavigation.this, QAndAListing.class);
                intent.putExtra("isDynamicLink", true);
                intent.putExtra("questionId", Integer.parseInt(notification_id));
                startActivityForResult(intent, 333);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 333) {
            listAlert(this, Commons.listAlerts);
        } else if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    this.userModel.carModel = data.getParcelableExtra("carInfo");
                    more.setView(userModel);
                }
            }
        } else if (requestCode == 112 && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("isImage", false)) {
                setTab(5);
                setTitleTextAndIcons(5);
            } else {
                if (data != null && data.getBooleanExtra("updateProfile", false)) {
                    isInterestUpdated = true;
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    getUserDetailsById(this, userId, UsergetApi);
                    return;
                }
                getQuestionV1(this, 1, getQuestionsRefreshApi);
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
        }
    }

    public void setDateForChallege(TextView textView, boolean isAdd) {
        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        DateFormat dateFormatApi = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date date = dateFormat.parse(textView.getText().toString());
            if (isAdd) {
                date = incrementDateByOne(date);
                if (date == null) {
                    showSnackbar(this, "You can not see the future date", false);
                    return;
                }
            } else {
                date = decrementDateByOne(date);
            }

            String dateString = dateFormat.format(date);
            String dateStringApi = dateFormatApi.format(date);

            textView.setText(dateString);
            entryDate = dateStringApi;
            getUserDailyEngagement(this, dateStringApi, GetDailyChallengeTab);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Date incrementDateByOne(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        if (c.getTimeInMillis() > (System.currentTimeMillis() - 24 * 60 * 60 * 1000)) {
            return null;
        }
        c.add(Calendar.DAY_OF_YEAR, 1);
        return c.getTime();
    }

    public Date decrementDateByOne(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DAY_OF_YEAR, -1);
        return c.getTime();
    }

    public static String getCurrentDate() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        return df.format(c);
    }

    public String getCurrentDateApi() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        entryDate = df.format(c);
        return df.format(c);
    }

    private void callApis() {
        totalApiCount = 10;
        apiCounter = 0;

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            //totalApiCount = 1;
            //progressDialog = ProgressDialog.show(this);
            //getdeals(this, Commons.newsLetterApi);
            totalApiCount = 1;
            progressDialog = ProgressDialog.show(this);
            getQuestionV1(this, 1, getQuestionsApi);
            return;
        }
        progressDialog = ProgressDialog.show(this);
        getQuestionV1(this, 1, getQuestionsApi);
        listAlert(this, Commons.listAlerts);
        getdeals(this, Commons.newsLetterApi);
        getAirConditionAudit(this, Commons.airGetApi);
        getFurnaceAudit(this, Commons.furanceGetApi);
        getAutomobileAudit(this, Commons.automobileGetApi);
        getUserDetailsById(this, userId, UsergetApi);
        getUserDailyEngagement(this, getCurrentDateApi(), GetDailyChallenge);
        getUserEngagementOfLastSevenDays(this, Get7DaysChallenge);
        getAllNrCanAutoMobileAudit(this, getNrCanAutomobileAPi);
        getFood(this, getFood);
        getFlightAudit(this, getFlight);

        FirebaseDynamicLinks.getInstance()
                .getDynamicLink(getIntent())
                .addOnSuccessListener(this, pendingDynamicLinkData -> {
                    // Get deep link from result (may be null if no link is found)
                    if (pendingDynamicLinkData != null) {
                        String deepLinkStr = pendingDynamicLinkData.getLink().toString();

                        if (deepLinkStr.contains("certificate_url=")) {
                            String questionId = deepLinkStr.split("certificate_url=", 2)[1];

                            Intent intent = new Intent(BottomNavigation.this, WebViewActivity.class);
                            intent.putExtra("webview", 22);
                            intent.putExtra("url", questionId);
                            intent.putExtra("isDynamicLink", true);
                            startActivity(intent);
                        } else if (deepLinkStr.contains("uid=")) {
                            String questionId = deepLinkStr.split("questionId=", 2)[1].split("&answerId=", 2)[0];

                            Intent intent = new Intent(BottomNavigation.this, QAndAListing.class);
                            intent.putExtra("isDynamicLink", true);
                            intent.putExtra("questionId", Integer.parseInt(questionId));
                            startActivity(intent);
                        }
                    }
                })
                .addOnFailureListener(this, e -> {

                });
    }

    public void getFuranceAudit() {
        getFurnaceAudit(this, Commons.furanceGetRewardsApi);
    }

    public void getAcAudit() {
        getAirConditionAudit(this, Commons.airGetRewardsApi);
    }

    public void changePassword(String current, String newConfirm) {
        changePassword(this, current, newConfirm, changePassword);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (isResourcesTab) {
            if (event.getAction() == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    if (resourcesFrag != null && resourcesFrag.myWebView.canGoBack()) {
                        resourcesFrag.myWebView.goBack();
                    } else {
                        finish();
                    }
                    return true;
                }
            }
        }
        return super.onKeyDown(keyCode, event);
    }
}*/
