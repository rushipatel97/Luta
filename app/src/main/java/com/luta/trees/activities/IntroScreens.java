package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.demoVideoUrl;
import static com.luta.trees.utils.Commons.demoVideoUrlForEcoShift;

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

import com.luta.trees.BuildConfig;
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
                    textView.setText(getString(R.string.str_conveniently_track_the_environmental_impact_of_your_daily_activities_such_as_food_daily_commute_air_travel_and_home_heating_cooling));
                } else if (position == 1) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    textView.setText(getString(R.string.str_get_easy_tips_to_reduce_your_impact));
                } else if (position == 2) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    textView.setText(getString(R.string.str_compete_with_others_and_check_your_progress_on_the_leaderboard));
                } else if (position == 3) {
                    skipTextView.setText(getString(R.string.skip));
                    introPrevious.setVisibility(View.VISIBLE);
                    if (!Commons.isRogersEnable()) {
                        textView.setText(getString(R.string.str_plant_trees_to_compensate_for_your_impact_with_a_tap_of_a_button));
                    } else {
                        textView.setText(getString(R.string.str_share_your_ideas_pictures_or_videos_and_participate_in_discussions_about_sustainability_in_the_community_hub));
                    }

                } else if (position == 4) {
                    introPrevious.setVisibility(View.VISIBLE);
                    skipTextView.setText(getString(R.string.skip));
                    if (!Commons.isRogersEnable()) {
                        textView.setText(getString(R.string.str_share_your_ideas_pictures_or_videos_and_participate_in_discussions_about_sustainability_in_the_community_hub));
                    } else {
                        textView.setText(getString(R.string.str_participate_in_quizzes_to_earn_rewards_grow_your_knowledge_and_compete_with_your_colleagues_friends));
                    }

                } else if (!Commons.isRogersEnable() && position == 5) {
                    introPrevious.setVisibility(View.VISIBLE);
                    skipTextView.setText(getString(R.string.str_done));
                    textView.setText(getString(R.string.str_participate_in_quizzes_to_earn_rewards_grow_your_knowledge_and_compete_with_your_colleagues_friends));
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
            if (!Commons.isRogersEnable() && viewPager.getCurrentItem() == 5) {
                navigateLogic();
            } else if (Commons.isRogersEnable() && viewPager.getCurrentItem() == 4) {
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
            if (Commons.isRogersEnable()) {
                return 5;
            }
            return 6;
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            switch (position) {
                case 1:
                    if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                        return new IntroSlidesFragment(R.drawable.french_intro, R.drawable.intro2_back);
                    } else {
                        return new IntroSlidesFragment(R.drawable.intro_two, R.drawable.intro2_back);
                    }
                case 2:
                    return new IntroSlidesFragment(R.drawable.intro3, 0);
                case 3:
                    if (!Commons.isRogersEnable()) {
                        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                            return new IntroSlidesFragment(R.drawable.intro4_french, R.drawable.intro4_back);
                        } else {
                            return new IntroSlidesFragment(R.drawable.intro4_front, R.drawable.intro4_back);
                        }
                    } else {
                        return new IntroSlidesFragment(R.drawable.intro5_front, R.drawable.intro5_back);
                    }

                case 4:
                    if (!Commons.isRogersEnable()) {
                        return new IntroSlidesFragment(R.drawable.intro5_front, R.drawable.intro5_back);
                    } else {
                        return new IntroSlidesFragment(R.drawable.tournew, R.drawable.tournew);
                    }

                case 5:
                    if (!Commons.isRogersEnable()) {
                        return new IntroSlidesFragment(R.drawable.tournew, R.drawable.tournew);
                    } else {
                        return new IntroSlidesFragment(R.drawable.intro1_front, R.drawable.intro1_back);
                    }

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
            /*boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
            if (!userInfoAdded) {
                Intent intent = new Intent(this, UserInformationScreen.class);
                startActivity(intent);
                finish();
                return;
            }*/
            if (Commons.isRogersEnable()) {
                /*boolean isOnBoardingVideoComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingVideoComplete, false);
                if (!isOnBoardingVideoComplete) {
                    Intent intent = new Intent(this, VideoScreen.class);
                    intent.putExtra("url", demoVideoUrl);
                    intent.putExtra("isFromOnBoarding", true);
                    startActivity(intent);
                    finish();
                    return;
                }*/

                boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {

                    Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                    startActivity(intent);
                    finish();
                    return;
                }
            } else if (Commons.isEcoShiftEnable()) {
                boolean isOnBoardingVideoComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingVideoComplete, false);
                if (!isOnBoardingVideoComplete) {

                    Intent intent = new Intent(this, VideoScreen.class);
                    intent.putExtra("isFromOnBoarding", true);
                    intent.putExtra("url", demoVideoUrlForEcoShift);
                    startActivity(intent);
                    finish();
                    return;
                }

               /* boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {
                    Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                    startActivity(intent);
                    finish();
                    return;
                }*/
                Intent intent = new Intent(this, RBCHomeScreen.class);
                startActivity(intent);
                finish();
            }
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