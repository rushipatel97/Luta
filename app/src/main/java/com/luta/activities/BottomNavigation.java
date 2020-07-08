package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;


import com.luta.R;
import com.luta.fragments.Earn;
import com.luta.fragments.News;
import com.luta.fragments.Report;
import com.luta.fragments.Rewards;
import com.luta.utils.NonSwipeableViewPager;

import java.util.ArrayList;
import java.util.List;

public class BottomNavigation extends AppCompatActivity {
    private NonSwipeableViewPager viewPager;
    private int position = 0;
    private ImageView lastItem;
    private ImageView homeTab, workTab, settingsTab, reportTab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_navigation);
        setIds();
    }

    private void setIds() {
        homeTab = findViewById(R.id.homeTab);
        reportTab = findViewById(R.id.reportTab);
        workTab = findViewById(R.id.workTab);
        settingsTab = findViewById(R.id.settingsTab);

        viewPager = findViewById(R.id.viewPager);
        setViewPager(viewPager);

        homeTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(1);
            }
        });

        reportTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(2);
            }
        });

        workTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(3);
            }
        });

        settingsTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTab(4);
            }
        });
    }

    private void setTab(int whichTab) {
        if (whichTab == 1) {
            viewPager.setCurrentItem(0);
            position = 0;
            lastItem = homeTab;
        } else if (whichTab == 2) {
            position = 1;
            lastItem = reportTab;
            viewPager.setCurrentItem(1);
        } else if (whichTab == 3) {
            position = 2;
            lastItem = workTab;
            viewPager.setCurrentItem(2);
        } else if (whichTab == 4) {
            position = 3;
            lastItem = settingsTab;
            viewPager.setCurrentItem(3);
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
        fragmentAdapter.addFragment(new Report());
        fragmentAdapter.addFragment(new Earn());
        fragmentAdapter.addFragment(new Rewards());
        fragmentAdapter.addFragment(new News());
        viewPager.setAdapter(fragmentAdapter);
        viewPager.setOffscreenPageLimit(4);
    }
}