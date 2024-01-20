package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.github.barteksc.pdfviewer.PDFView;
import com.luta.trees.R;
import com.luta.trees.api.ApiClient;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.utils.Commons;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Locale;

public class WebViewActivity extends BaseActivity {

    private WebView myWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        ImageView cancelImageView = findViewById(R.id.cancelIcon);
        myWebView = findViewById(R.id.webView);
        TextView titleText = findViewById(R.id.titleText);
        PDFView pdfView = findViewById(R.id.pdfView);
        TextView shareTextView = findViewById(R.id.shareTextView);
        ImageView imageView = findViewById(R.id.imageView);

        cancelImageView.setOnClickListener(view -> finish());

        shareTextView.setOnClickListener(view -> {
            createDynamicLinkCertificates(getIntent().getStringExtra("url"));
        });

        Intent intent = getIntent();
        int titleTextValue = intent.getIntExtra("webview", 0);

        if (titleTextValue == 3 || titleTextValue == 5 || titleTextValue == 6 || titleTextValue == 21) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            myWebView.setWebViewClient(new WebViewClient() {
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    return false; // then it is not handled by default action
                }
            });
        } else {
            /*myWebView.setVisibility(View.GONE);
            pdfView.setVisibility(View.VISIBLE);*/

            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.setWebViewClient(new WebViewClient() {
                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    myWebView.loadUrl("javascript:(function() {document.querySelector('[class=\"ndfHFb-c4YZDc-Wrql6b\"]').remove();})()");
                }
            });
        }

        if (titleTextValue == 1) {
            titleText.setText(getString(R.string.privacy_policy_title));
            /*myWebView.setInitialScale(1);
            myWebView.getSettings().setLoadWithOverviewMode(true);
            myWebView.getSettings().setUseWideViewPort(true);
            myWebView.getSettings().setJavaScriptEnabled(true);
            //myWebView.loadUrl("https://carboncalculator.lutaapp.com/public/privacypolicy");
            myWebView.loadUrl("https://treecanada.lutaapp.com/Privacy_Policy_TC_app_(14_July_23).pdf");*/

            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);

            try {
                String language = Commons.getSystemLanguage();
                String url = "https://treecanada.lutaapp.com/Privacy_Policy_TC_app_(14_July_23).pdf";
                if (language.equalsIgnoreCase("fr")) {
                    //url = "https://dev.weisetechdev.com/lutatreecanada/public/privacy_policy_TC_app_(14-July-23)_FR.pdf";
                    url = "https://treecanada.lutaapp.com/privacy_policy_TC_app_(14-July-23)_FR.pdf";
                }
                InputStream input = new URL(url).openStream();
                pdfView.fromStream(input).load();

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (titleTextValue == 2) {
            titleText.setText(getString(R.string.terms_conditions_title));
            /*myWebView.setInitialScale(1);
            myWebView.getSettings().setLoadWithOverviewMode(true);
            myWebView.getSettings().setUseWideViewPort(true);
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl("https://treecanada.lutaapp.com/Terms_of_Use_TC_app_(14_July_23).pdf");*/

            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);

            try {
                String language = Commons.getSystemLanguage();
                String url = "https://treecanada.lutaapp.com/Terms_of_Use_TC_app_(14_July_23).pdf";
                if (language.equalsIgnoreCase("fr")) {
                    url = "https://treecanada.lutaapp.com/terms_of_use_TC_app_(14-July-23)_FR.pdf";
                }
                InputStream input = new URL(url).openStream();
                pdfView.fromStream(input).load();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (titleTextValue == 3) {
            titleText.setText(getString(R.string.faqs_title));
            myWebView.getSettings().setJavaScriptEnabled(true);
            //myWebView.loadUrl("http://dev.weisetechdev.com/luta/public/faq");
            String language = Commons.getSystemLanguage();
            if (language.equalsIgnoreCase("fr")) {
                /*if (ApiClient.BASE_URL.contains("betatesting")) {
                    myWebView.loadUrl("https://dev.weisetechdev.com/betatesting/public/faq_french");
                } else if (ApiClient.BASE_URL.contains("lutatreecanada")) {
                    myWebView.loadUrl("https://dev.weisetechdev.com/lutatreecanada/public/faq_french");
                }*/
                myWebView.loadUrl("https://treecanada.lutaapp.com/faq_french");
            } else {
                myWebView.loadUrl("https://treecanada.lutaapp.com/faq");
            }

        } else if (titleTextValue == 5) {
            titleText.setText(getString(R.string.str_deals_promotions));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 4) {
            titleText.setText(getString(R.string.termsAndCondiTitle));
            myWebView.loadUrl("http://drive.google.com/viewerng/viewer?embedded=true&url=https://treecanada.lutaapp.com/public/rewards_terms_and_conditions_V1.pdf");
        } else if (titleTextValue == 24) {
            titleText.setText(getString(R.string.contest));
            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);
            pdfView.fromAsset("how_to_play.pdf").load();
        } else if (titleTextValue == 6) {
            titleText.setText(getString(R.string.str_luta_store));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 21) {
            titleText.setText(getString(R.string.plant_trees));
            myWebView.getSettings().setJavaScriptEnabled(true);
            //myWebView.loadUrl("https://shop.lutaapp.com/products/one-tree-planted");
            myWebView.loadUrl("https://shop.lutaapp.com/products/tree-canada-national-greening-program");
        } else if (titleTextValue == 22) {
            titleText.setText(getString(R.string.certificate));
            String url = getIntent().getStringExtra("url");
            myWebView.setVisibility(View.GONE);
            pdfView.setVisibility(View.GONE);
            imageView.setVisibility(View.VISIBLE);

            if (!getIntent().getBooleanExtra("isDynamicLink", false)) {
                shareTextView.setVisibility(View.VISIBLE);
            }

            Glide.with(this).load(url).into(imageView);

            /*new Handler(Looper.getMainLooper()).postDelayed((Runnable) () -> {
                try {
                    InputStream input = new URL(url).openStream();
                    pdfView.fromStream(input).load();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }, 100);*/
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                if (myWebView.canGoBack()) {
                    myWebView.goBack();
                } else {
                    finish();
                }
                return true;
            }
        }
        return super.onKeyDown(keyCode, event);
    }
}