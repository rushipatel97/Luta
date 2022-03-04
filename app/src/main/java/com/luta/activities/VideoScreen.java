package com.luta.activities;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.VideoView;

import com.luta.R;
import com.luta.baseclass.BaseActivity;

public class VideoScreen extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_screen);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        VideoView videoView = findViewById(R.id.videoView);

        String url = getIntent().getStringExtra("url");
        videoView.setVideoURI(Uri.parse(url));
        new Handler().postDelayed(videoView::start, 200);
    }
}