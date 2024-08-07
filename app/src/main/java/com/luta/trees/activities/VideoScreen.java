package com.luta.trees.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.devbrackets.android.exomedia.core.video.scale.ScaleType;
import com.devbrackets.android.exomedia.listener.OnPreparedListener;
import com.devbrackets.android.exomedia.ui.widget.EMVideoView;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class VideoScreen extends BaseActivity implements OnPreparedListener {

    private EMVideoView videoView;
    private TextView skipTextView;
    private RelativeLayout videoInfoTextLayout;
    private RelativeLayout topLayout;
    Boolean isFromOnBoarding = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_screen);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        videoView = findViewById(R.id.videoView);
        skipTextView = findViewById(R.id.skipTextView);
        videoInfoTextLayout = findViewById(R.id.videoInfoTextLayout);
        topLayout = findViewById(R.id.topLayout);
        isFromOnBoarding = getIntent().getBooleanExtra("isFromOnBoarding", false);

        if (isFromOnBoarding) {
            setUpOnBoardingVideo();
        }

        setupVideoView();
    }

    private void setUpOnBoardingVideo() {
        videoView.setScaleType(ScaleType.FIT_CENTER);
        topLayout.setVisibility(View.GONE);
        skipTextView.setVisibility(View.VISIBLE);
        skipTextView.bringToFront();
        if (Commons.isEcoShiftEnable()) {
            videoInfoTextLayout.setVisibility(View.GONE);
        } else {
            videoInfoTextLayout.setVisibility(View.VISIBLE);
        }

        videoView.setOnCompletionListener(() -> {
            videoView.stopPlayback();
            if (Commons.isRogersEnable()) {
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingVideoComplete, true).apply();
                Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                startActivity(intent);
                finish();
            } else if (Commons.isEcoShiftEnable()) {
               /* boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {
                    Intent intent = new Intent(this, OnBoardingIntroActivity.class);
                    startActivity(intent);
                    finish();
                }*/
               // videoView.restart();
                skipTextView.performClick();
            }
        });
        skipTextView.setOnClickListener(v -> {
            videoView.stopPlayback();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingVideoComplete, true).apply();
            if (Commons.isRogersEnable()) {
                Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                startActivity(intent);
                finish();
            } else if (Commons.isEcoShiftEnable()) {
                /**/
                boolean isFromMore = getIntent().getBooleanExtra("isFromMore", false);
                if (isFromMore) {
                    finish();
                    return;
                }
                boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {
                    Intent intent = new Intent(this, OnBoardingIntroActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
                    if (authToken != null && !authToken.equalsIgnoreCase("")) {
                        Intent intent = new Intent(this, RBCHomeScreen.class);
                        if (getIntent().getExtras() != null && getIntent().getExtras().containsKey("notification_id")) {
                            intent = getHomeIntent(intent);
                        } else if (getIntent().getExtras() != null && getIntent().getStringExtra("notification_id") != null) {
                            intent = getHomeIntent(intent);
                        }
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(this, WelcomeScreen.class);
                        startActivity(intent);
                        finish();
                    }
                }

            }
        });
    }

    private void setupVideoView() {
        videoView.setOnPreparedListener(this);
        String url = getIntent().getStringExtra("url");
        videoView.setVideoURI(Uri.parse(url));
    }

    @Override
    public void onPrepared() {
        videoView.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (videoView != null && videoView.isPlaying()) {
            videoView.stopPlayback();
        }

    }
}