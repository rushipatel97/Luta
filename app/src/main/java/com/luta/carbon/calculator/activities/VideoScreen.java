package com.luta.carbon.calculator.activities;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;

import com.devbrackets.android.exomedia.listener.OnPreparedListener;
import com.devbrackets.android.exomedia.ui.widget.EMVideoView;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;

public class VideoScreen extends BaseActivity implements OnPreparedListener {

    private EMVideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_screen);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        videoView = findViewById(R.id.videoView);

        setupVideoView();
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
}