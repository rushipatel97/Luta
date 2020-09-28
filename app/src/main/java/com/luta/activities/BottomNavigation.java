package com.luta.activities;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.luta.R;
import com.luta.fragments.Challenge;
import com.luta.fragments.Home;
import com.luta.fragments.More;
import com.luta.fragments.Resources;
import com.luta.fragments.Rewards;
import com.luta.utils.NonSwipeableViewPager;

import java.util.ArrayList;
import java.util.List;

public class BottomNavigation extends AppCompatActivity {
    private NonSwipeableViewPager viewPager;
    private int position = 0;
    private ImageView lastItem;
    private RelativeLayout homeView, challengeView, rewardsView, resourcesView, moreView;
    private ImageView homeTab, challengeTab, rewardsTab, resourceTab, moreTab;
    private TextView homeText, challengeText, rewardsText, resourceText, moreText;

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

        viewPager = findViewById(R.id.viewPager);
        setViewPager(viewPager);
        setTab(1);

        homeView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(1);
            }
        });

        challengeView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(2);
            }
        });

        rewardsView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(3);
            }
        });

        resourcesView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(4);
            }
        });

        moreView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(5);
            }
        });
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

    private void setTab(int whichTab) {
        if (whichTab == 1) {
            setBottomView(position, lastItem);
            viewPager.setCurrentItem(0);
            position = 0;
            lastItem= homeTab;
            homeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            homeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 2) {
            setBottomView(position, lastItem);
            position = 1;
            lastItem= challengeTab;
            viewPager.setCurrentItem(1);
            challengeTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            challengeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 3) {
            setBottomView(position, lastItem);
            position = 2;
            lastItem= rewardsTab;
            viewPager.setCurrentItem(2);
            rewardsTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            rewardsText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 4) {
            setBottomView(position, lastItem);
            position = 3;
            lastItem= resourceTab;
            viewPager.setCurrentItem(3);
            resourceTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            resourceText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (whichTab == 5) {
            setBottomView(position, lastItem);
            position = 4;
            lastItem= moreTab;
            viewPager.setCurrentItem(4);
            moreTab.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
            moreText.setTextColor(getResources().getColor(R.color.appGreen));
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
        ViewPagerAdapter fragmentAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        fragmentAdapter.addFragment(new Home());
        fragmentAdapter.addFragment(new Challenge());
        fragmentAdapter.addFragment(new Rewards());
        fragmentAdapter.addFragment(new Resources());
        fragmentAdapter.addFragment(new More());
        viewPager.setAdapter(fragmentAdapter);
        viewPager.setOffscreenPageLimit(5);
    }


}