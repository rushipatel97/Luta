package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class WebViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        ImageView cancelImageView = findViewById(R.id.cancelIcon);
        WebView myWebView = findViewById(R.id.webView);
        TextView titleText = findViewById(R.id.titleText);

        cancelImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        Intent intent = getIntent();

        int titleTextValue = intent.getIntExtra("webview", 0);

        if (titleTextValue == 1) {
            titleText.setText(R.string.privacy_policy_title);
            myWebView.loadUrl("http://dev.weisetechdev.com/luta/public/privacy_policy_luta.pdf");
        } else if (titleTextValue == 2) {
            titleText.setText(R.string.terms_conditions_title);
            myWebView.loadUrl("http://dev.weisetechdev.com/luta/public/Terms_and_conditions.pdf");
        } else if (titleTextValue == 3) {
            titleText.setText(R.string.faqs_title);
            myWebView.loadUrl("http://dev.weisetechdev.com/luta/public/faq");
        } else if (titleTextValue == 4) {
            titleText.setText(R.string.termsAndCondiTitle);
            myWebView.loadUrl("http://dev.weisetechdev.com/luta/public/rewards_terms_and_conditions.pdf");
        }

    }
}