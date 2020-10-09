package com.luta.activities;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.fragments.Challenge;
import com.luta.fragments.Home;
import com.luta.fragments.More;
import com.luta.fragments.Resources;
import com.luta.fragments.Rewards;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.DailyEngagementModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.NewsLetterModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.luta.utils.NonSwipeableViewPager;

import java.util.ArrayList;
import java.util.List;

import static com.luta.utils.Commons.Get7DaysChallenge;
import static com.luta.utils.Commons.GetDailyChallenge;
import static com.luta.utils.Commons.UsergetApi;

public class BottomNavigation extends BaseActivity implements ResponseInterface {

    private NonSwipeableViewPager viewPager;
    private int position = 0;
    private ImageView lastItem;
    private RelativeLayout homeView, challengeView, rewardsView, resourcesView, moreView;
    private ImageView homeTab, challengeTab, rewardsTab, resourceTab, moreTab;
    private ImageView editCarIcon, addDataIcon, graphIcon;
    private TextView homeText, challengeText, rewardsText, resourceText, moreText;
    private TextView titleText;
    private Resources resourcesFrag;
    private Home home;
    private Rewards rewards;
    private More more;
    private Challenge challenge;
    private int apiCounter;
    private int totalApiCount = 5;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public UserModel userModel;
    public ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
    public ArrayList<DailyEngagementModel> last7EngagementModels = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_navigation);
        setIds();
    }

    private void setIds() {
        homeView = findViewById(R.id.homeView);
        challengeView = findViewById(R.id.challengeView);
        rewardsView = findViewById(R.id.rewardsView);
        resourcesView = findViewById(R.id.resourcesView);
        moreView = findViewById(R.id.moreView);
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
        graphIcon = findViewById(R.id.graphIcon);
        titleText = findViewById(R.id.titleText);

        addDataIcon.setOnClickListener(view -> showDialog(BottomNavigation.this));

        editCarIcon.setOnClickListener(view -> {
            Intent intent = new Intent(BottomNavigation.this, AddCar.class);
            intent.putExtra("updateCar", true);
            startActivity(intent);
        });

        graphIcon.setOnClickListener(view -> {
            Intent intent = new Intent(BottomNavigation.this, DailyEnagementGraph.class);
            startActivity(intent);
        });

        viewPager = findViewById(R.id.viewPager);
        setViewPager(viewPager);
        setTab(1);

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


        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getNewsLetters(this, Commons.newsLetterApi);
        getAirConditionAudit(this, Commons.airGetApi);
        getFurnaceAudit(this, Commons.furanceGetApi);
        getAutomobileAudit(this, Commons.automobileGetApi);
        getUserDetailsById(this, userId, UsergetApi);
        getUserDailyEngagement(this, "2020-10-09", GetDailyChallenge);
        getUserEngagementOfLastSevenDays(this, Get7DaysChallenge);
    }

    public void setTitleTextAndIcons(int pageNum) {

        if (graphIcon.getVisibility() != View.GONE) {
            graphIcon.setVisibility(View.GONE);
        }
        if (addDataIcon.getVisibility() != View.GONE) {
            addDataIcon.setVisibility(View.GONE);
        }
        if (editCarIcon.getVisibility() != View.GONE) {
            editCarIcon.setVisibility(View.GONE);
        }

        if (pageNum == 1) {
            titleText.setText("Home");
        } else if (pageNum == 2) {
            titleText.setText("Daily GHG Challenge");
            if (graphIcon.getVisibility() != View.VISIBLE) {
                graphIcon.setVisibility(View.VISIBLE);
            }
            if (addDataIcon.getVisibility() != View.VISIBLE) {
                addDataIcon.setVisibility(View.VISIBLE);
            }
            if (editCarIcon.getVisibility() != View.VISIBLE) {
                editCarIcon.setVisibility(View.VISIBLE);
            }
        } else if (pageNum == 3) {
            titleText.setText("GHG Rewards Portal");
        } else if (pageNum == 4) {
            titleText.setText("Resources");
        } else if (pageNum == 5) {
            titleText.setText("More");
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
            viewPager.setCurrentItem(0);
            position = 0;
            lastItem = homeTab;
            homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            homeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 2) {
            setBottomView(position, lastItem);
            position = 1;
            lastItem = challengeTab;
            viewPager.setCurrentItem(1);
            challengeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            challengeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 3) {
            setBottomView(position, lastItem);
            position = 2;
            lastItem = rewardsTab;
            viewPager.setCurrentItem(2);
            rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            rewardsText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 4) {
            setBottomView(position, lastItem);
            position = 3;
            lastItem = resourceTab;
            viewPager.setCurrentItem(3);
            resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            resourceText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 5) {
            setBottomView(position, lastItem);
            position = 4;
            lastItem = moreTab;
            viewPager.setCurrentItem(4);
            moreTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            moreText.setTextColor(getResources().getColor(R.color.appGreen));
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.newsLetterApi)) {
            ArrayList<NewsLetterModel> newsLetterModels = NewsLetterModel.getNewsLetterModels(jsonElement);
            resourcesFrag.setAdapter(newsLetterModels);
            counter();
        } else if (apiTag.equalsIgnoreCase(Commons.furanceGetApi)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(Commons.airGetApi)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(Commons.automobileGetApi)) {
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
                LutaPreferences.getInstance().getEditor().putString(Commons.postalCode, userModel.postalcode).apply();
            }
            counter();
        } else if (apiTag.equalsIgnoreCase(GetDailyChallenge)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            counter();
        } else if (apiTag.equalsIgnoreCase(Get7DaysChallenge)) {
            last7EngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            counter();
        }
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
        rewards = new Rewards();
        more = new More();
        challenge = new Challenge();

        ViewPagerAdapter fragmentAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        fragmentAdapter.addFragment(home);
        fragmentAdapter.addFragment(challenge);
        fragmentAdapter.addFragment(rewards);
        fragmentAdapter.addFragment(resourcesFrag);
        fragmentAdapter.addFragment(more);
        viewPager.setAdapter(fragmentAdapter);
        viewPager.setOffscreenPageLimit(5);
    }

    public void showDialog(Context context) {
        final Dialog dialog = new Dialog(context);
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
        RelativeLayout carPoolExtraLayout = dialog.findViewById(R.id.carPoolExtraLayout);

        cancelIcon.setOnClickListener(view -> dialog.cancel());

        myCarView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.GONE){
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            Intent intent = new Intent(BottomNavigation.this, AddCar.class);
            startActivity(intent);
        });

        publicTransportView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.GONE){
                carPoolExtraLayout.setVisibility(View.GONE);
            }
        });

        motorBikeView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.GONE){
                carPoolExtraLayout.setVisibility(View.GONE);
            }
        });

        bikeView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.GONE){
                carPoolExtraLayout.setVisibility(View.GONE);
            }
        });

        walkView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.GONE){
                carPoolExtraLayout.setVisibility(View.GONE);
            }
        });

        carPoolView.setOnClickListener(view -> {
            if (carPoolExtraLayout.getVisibility() != View.VISIBLE){
                carPoolExtraLayout.setVisibility(View.VISIBLE);
            }

            Intent intent = new Intent(BottomNavigation.this, AddCar.class);
            startActivity(intent);
        });


        addButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0,
                    userId, "", "", "", "",
                    "0", 0, 0);
            addUserDailyEngagement(this, dailyEngagementModel, "");
        });

        dialog.show();
    }

    private void counter() {
        apiCounter = apiCounter + 1;
        if (apiCounter == totalApiCount) {
            home.setView(furnaceAuditModel, airConditionAuditModel, autoMobileAuditModel);
            rewards.setView(furnaceAuditModel, airConditionAuditModel, autoMobileAuditModel);
            more.setView(userModel);
            challenge.setView(dailyEngagementModels, last7EngagementModels);
        }
    }
}