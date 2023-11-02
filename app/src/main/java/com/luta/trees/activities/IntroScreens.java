package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.fragments.IntroSlidesFragment;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

public class IntroScreens extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.intro_screens);

        ViewPager viewPager = findViewById(R.id.viewPager);
        DotsIndicator wormDotsIndicator = findViewById(R.id.worm_dots_indicator);
        TextView textView = findViewById(R.id.textView);
        TextView skipTextView = findViewById(R.id.skipTextView);
        ImageView introNext = findViewById(R.id.introNext);
        ImageView introPrevious = findViewById(R.id.introPrevious);

        FragmentPagerAdapter adapterViewPager = new MyPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(adapterViewPager);
        wormDotsIndicator.setViewPager(viewPager);

        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                if (position == 0) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.GONE);
                    textView.setText("Conveniently track the environmental impact of your daily activities such as food, daily commute, air travel and home heating/cooling.");
                } else if (position == 1) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    textView.setText("Get easy tips to reduce your impact.");
                } else if (position == 2) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    textView.setText("Compete with others and check your progress on the Leaderboard.");
                } else if (position == 3) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    textView.setText("Plant trees to compensate for your impact with a click of a button.");
                } else if (position == 4) {
                    introPrevious.setVisibility(View.VISIBLE);
                    skipTextView.setText(getString(R.string.skip));
                    textView.setText("Share your ideas, pictures or videos and participate in discussions about sustainability in the Community Hub.");
                } else if (position == 5) {
                    introPrevious.setVisibility(View.VISIBLE);
                    skipTextView.setText("Done");
                    textView.setText("Participate in quizzes to earn rewards, grow your knowledge and compete with your colleagues/friends.");
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        skipTextView.setOnClickListener(view -> {
            navigateLogic();
        });

        introPrevious.setOnClickListener(view -> {
            if (viewPager.getCurrentItem() != 0) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
            }
        });

        introNext.setOnClickListener(view -> {
            if (viewPager.getCurrentItem() == 5) {
                navigateLogic();
            } else {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            }
        });
    }

    public static class MyPagerAdapter extends FragmentPagerAdapter {
        public MyPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override
        public int getCount() {
            return 6;
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            switch (position) {
                case 1:
                    return new IntroSlidesFragment(R.drawable.intro2_front, R.drawable.intro2_back);
                case 2:
                    return new IntroSlidesFragment(R.drawable.intro3, 0);
                case 3:
                    return new IntroSlidesFragment(R.drawable.intro4_front, R.drawable.intro4_back);
                case 4:
                    return new IntroSlidesFragment(R.drawable.intro5_front, R.drawable.intro5_back);
                case 5:
                    return new IntroSlidesFragment(R.drawable.tournew, R.drawable.tournew);
                default:
                    return new IntroSlidesFragment(R.drawable.intro1_front, R.drawable.intro1_back);
            }
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return "Page " + position;
        }
    }

    private void navigateLogic() {

        LutaPreferences.getInstance().getEditor().putBoolean(Commons.isIntroScreenSeen, true).apply();

        if (getIntent().getBooleanExtra("isFromMore", false)) {
            finish();
            return;
        }

        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");

        if (authToken != null && !authToken.equalsIgnoreCase("")) {
            boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
            if (!userInfoAdded) {
                Intent intent = new Intent(this, UserInformationScreen.class);
                startActivity(intent);
                finish();
                return;
            }
           /* boolean furnaceAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.furnaceAdded, false);
            boolean acAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.acAdded, false);
            boolean dailyGhgAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.dailyGhgAdded, false);
            boolean flightAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.flightAdded, false);
            boolean foodAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.foodAdded, false);

            if (!furnaceAdded) {
                Intent intent = new Intent(this, FurnaceControlV1.class);
                startActivity(intent);
                finish();
                return;
            }
            if (!acAdded) {
                Intent intent = new Intent(this, ACControlV1.class);
                startActivity(intent);
                finish();
                return;
            }
            if (!dailyGhgAdded) {
                Intent intent = new Intent(this, DailyGHGV1.class);
                startActivity(intent);
                finish();
                return;
            }

            if (!foodAdded) {
                Intent intent = new Intent(this, FoodControlV1.class);
                startActivity(intent);
                finish();
                return;
            }*/
            /*if (!flightAdded) {
                Intent intent = new Intent(this, FlightControlV1.class);
                startActivity(intent);
                finish();
                return;
            }*/
            Intent intent = new Intent(this, RBCHomeScreen.class);
            startActivity(intent);
            finish();
            return;
        }
        Intent intent = new Intent(this, WelcomeScreen.class);
        startActivity(intent);
        finish();
    }
}