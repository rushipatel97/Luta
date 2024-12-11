package com.luta.trees.activities;

import static com.luta.trees.activities.AskQuestionScreenV2.REQUEST_VIDEO_TRIMMER;
import static com.luta.trees.utils.Commons.callGalleryPermission;
import static com.luta.trees.utils.Commons.callOnlyGalleryPermission;
import static com.luta.trees.utils.Commons.galleryPermissionCheck;
import static com.luta.trees.utils.Commons.onlyGalleryPermissionCheck;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ConnectWithHydroModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.PDFDownloader;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class WebViewActivity extends BaseActivity implements ResponseInterface {

    private WebView myWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        ImageView cancelImageView = findViewById(R.id.cancelIcon);
        ImageView downloadIcon = findViewById(R.id.downloadIcon);
        myWebView = findViewById(R.id.webView);
        TextView titleText = findViewById(R.id.titleText);
        PDFView pdfView = findViewById(R.id.pdfView);
        TextView shareTextView = findViewById(R.id.shareTextView);
        ImageView imageView = findViewById(R.id.imageView);
        ProgressBar webLoadingProgress = findViewById(R.id.webLoadingProgress);


        cancelImageView.setOnClickListener(view -> finish());

        shareTextView.setOnClickListener(view -> {
            createDynamicLinkCertificates(getIntent().getStringExtra("url"));
        });

        downloadIcon.setOnClickListener(view -> {
            if (onlyGalleryPermissionCheck(this)) {
                callOnlyGalleryPermission(this);
            } else {
                new PDFDownloader().downloadPdf(this);
            }
        });

        Intent intent = getIntent();
        int titleTextValue = intent.getIntExtra("webview", 0);

        boolean isSSOLogin = getIntent().getBooleanExtra("isSSOLogin", false);
        boolean isSignupForEcoShift = getIntent().getBooleanExtra("isSignupForEcoShift", false);
        boolean isForgotPassword = getIntent().getBooleanExtra("isForgotPassword", false);

        if (isSSOLogin) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            titleText.setText(getString(R.string.loginwithRogers));

            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);

                    if (url.contains("https://rogersapp.lutaapp.com/sso/ssoredirect.php?accessToken=")) {

                        String[] department = url.split("department=");

                        String[] split = url.split("emailaddress=");
                        String emailAddress = split[1].split("&displayname=", 2)[0];
                        String displayname = url.split("&displayname=")[1].split("&department=")[0];
                        String[] departmentArr = department[1].split("&officelocation=");
                        String[] officeLocation = url.split("officelocation=");

                        String departmentStr = "";
                        if (departmentArr.length != 0) {
                            departmentStr = departmentArr[0];
                        }
                        String accessTokenStr = "";

                        String officeLocationStr = "";
                        if (officeLocation.length > 1) {
                            officeLocationStr = officeLocation[1];
                        }
                        accessTokenStr = getAccessTokenFromUrl(url);
                       /* try {
                            URI uri = new URI(url);
                            String query = uri.getQuery();
                            Map<String, String> queryPairs = new HashMap<>();
                            String[] pairs = query.split("&");
                            for (String pair : pairs) {
                                int idx = pair.indexOf("=");
                                queryPairs.put(pair.substring(0, idx), pair.substring(idx + 1));
                            }
                            accessTokenStr = queryPairs.get("accessToken");
                        } catch (URISyntaxException e) {
                            e.printStackTrace();
                        }*/
                        if (displayname.contains("%20")) {
                            displayname.replace("%20", " ");
                        }
                        UserModel userModel = new UserModel();
                        userModel.username = displayname;
                        userModel.full_name = displayname;
                        userModel.profile_image = "";
                        userModel.email_address = emailAddress;
                        userModel.rbc_email_address = emailAddress;
                        userModel.branch_code = departmentStr;
                        userModel.password = String.valueOf(Math.random());
                        userModel.city = officeLocationStr;
                        userModel.province = officeLocationStr;
                        userModel.province_territory_livein = officeLocationStr;
                        userModel.refer_user_id = 0;
                        userModel.is_verified = "1";

                        // signUpNewApiCall(WebViewActivity.this, userModel, "SignupApiCall");
                        signInNewApiCallRogers(WebViewActivity.this, userModel, accessTokenStr, "SignupApiCall");
                    }
                }
            });
            myWebView.loadUrl("https://rogersapp.lutaapp.com/sso/login.php");
        } else if (isSignupForEcoShift) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            titleText.setText(getString(R.string.signupwithoakville));
            webLoadingProgress.setVisibility(View.VISIBLE);


            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    webLoadingProgress.setVisibility(View.GONE);
                }
            });
            myWebView.loadUrl("https://myaccount.oakvillehydro.com/page/registration-form");
        } else if (isForgotPassword) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            titleText.setText(getString(R.string.forgot_password));

            myWebView.getSettings().setJavaScriptEnabled(true);
            webLoadingProgress.setVisibility(View.VISIBLE);

            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    webLoadingProgress.setVisibility(View.GONE);
                }
            });
            myWebView.loadUrl("https://myaccount.oakvillehydro.com/page/login");
        } else if (titleTextValue == 3 || titleTextValue == 8 || titleTextValue == 5 || titleTextValue == 6 || titleTextValue == 7 || titleTextValue == 21) {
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
                if (Commons.isRogersEnable()) {
                    pdfView.setVisibility(View.GONE);
                    myWebView.setVisibility(View.VISIBLE);

                    String language = Commons.getSystemLanguage();
                    String url = "https://rogersapp.lutaapp.com/privacypolicy";
                    if (language.equalsIgnoreCase("fr")) {
                        //url = "https://dev.weisetechdev.com/lutatreecanada/public/privacy_policy_TC_app_(14-July-23)_FR.pdf";
                        url = "https://rogersapp.lutaapp.com/privacypolicy";
                    }
                   /* InputStream input = new URL(url).openStream();
                    pdfView.fromStream(input).load();*/
                    myWebView.getSettings().setJavaScriptEnabled(true);
                    myWebView.setWebViewClient(new WebViewClient() {

                        @Override
                        public void onPageStarted(WebView view, String url, Bitmap favicon) {
                            super.onPageStarted(view, url, favicon);
                        }

                        //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                        @Override
                        public void onPageFinished(WebView view, String url) {
                            super.onPageFinished(view, url);

                        }
                    });

                    myWebView.loadUrl(url);
                } else if (Commons.isEcoShiftEnable()) {
                    pdfView.setVisibility(View.GONE);
                    myWebView.setVisibility(View.VISIBLE);

                    String language = Commons.getSystemLanguage();
                    String url = "https://ecoshift.lutaapp.com/ecoshift_privacypolicy_5_dec_24.html";
                    if (language.equalsIgnoreCase("fr")) {
                        url = "https://ecoshift.lutaapp.com/ecoshift_privacypolicy_5_dec_24.html";
                    }
                    webLoadingProgress.setVisibility(View.VISIBLE);

                    titleText.setText(getString(R.string.privacy_policy));

                    myWebView.getSettings().setJavaScriptEnabled(true);
                    myWebView.setWebViewClient(new WebViewClient() {

                        @Override
                        public void onPageStarted(WebView view, String url, Bitmap favicon) {
                            super.onPageStarted(view, url, favicon);
                        }

                        //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                        @Override
                        public void onPageFinished(WebView view, String url) {
                            super.onPageFinished(view, url);
                            webLoadingProgress.setVisibility(View.GONE);
                        }
                    });

                    myWebView.loadUrl(url);
                } else {
                    String language = Commons.getSystemLanguage();
                    String url = "https://treecanada.lutaapp.com/Privacy_Policy_TC_app_(14_July_23).pdf";
                    if (language.equalsIgnoreCase("fr")) {
                        //url = "https://dev.weisetechdev.com/lutatreecanada/public/privacy_policy_TC_app_(14-July-23)_FR.pdf";
                        url = "https://treecanada.lutaapp.com/privacy_policy_TC_app_(14-July-23)_FR.pdf";
                    }
                    InputStream input = new URL(url).openStream();
                    pdfView.fromStream(input).load();
                }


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
                if (Commons.isRogersEnable()) {
                    pdfView.setVisibility(View.GONE);
                    myWebView.setVisibility(View.VISIBLE);

                    String language = Commons.getSystemLanguage();
                    String url = "https://rogersapp.lutaapp.com/termscondition";
                    if (language.equalsIgnoreCase("fr")) {
                        url = "https://rogersapp.lutaapp.com/termscondition";
                    }
                   /* InputStream input = new URL(url).openStream();
                    pdfView.fromStream(input).load();*/
                    myWebView.getSettings().setJavaScriptEnabled(true);
                    webLoadingProgress.setVisibility(View.VISIBLE);
                    myWebView.setWebViewClient(new WebViewClient() {

                        @Override
                        public void onPageStarted(WebView view, String url, Bitmap favicon) {
                            super.onPageStarted(view, url, favicon);
                        }

                        //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                        @Override
                        public void onPageFinished(WebView view, String url) {
                            super.onPageFinished(view, url);
                            webLoadingProgress.setVisibility(View.GONE);

                        }
                    });

                    myWebView.loadUrl(url);
                } else {
                    String language = Commons.getSystemLanguage();
                    String url = "https://treecanada.lutaapp.com/Terms_of_Use_TC_app_(14_July_23).pdf";
                    if (language.equalsIgnoreCase("fr")) {
                        url = "https://treecanada.lutaapp.com/terms_of_use_TC_app_(14-July-23)_FR.pdf";
                    }
                    InputStream input = new URL(url).openStream();
                    pdfView.fromStream(input).load();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (titleTextValue == 3) {
            titleText.setText(getString(R.string.faqs_title));
            myWebView.getSettings().setJavaScriptEnabled(true);
            if (Commons.isEcoShiftEnable()) {
                webLoadingProgress.setVisibility(View.VISIBLE);
                myWebView.setWebViewClient(new WebViewClient() {

                    @Override
                    public void onPageStarted(WebView view, String url, Bitmap favicon) {
                        super.onPageStarted(view, url, favicon);
                    }

                    //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        webLoadingProgress.setVisibility(View.GONE);

                    }
                });
                myWebView.loadUrl("https://ecoshift.lutaapp.com/faq");
            } else {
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
            }


        } else if (titleTextValue == 5) {
            titleText.setText(getString(R.string.str_deals_promotions));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 8) {
            titleText.setText(getString(R.string.str_find_your_ev_match));
            myWebView.getSettings().setJavaScriptEnabled(true);
            webLoadingProgress.setVisibility(View.VISIBLE);
            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    webLoadingProgress.setVisibility(View.GONE);

                }
            });
            myWebView.loadUrl("https://ev.plugndrive.ca/");
        } else if (titleTextValue == 4) {
            titleText.setText(getString(R.string.termsAndCondiTitle));
            myWebView.loadUrl("http://drive.google.com/viewerng/viewer?embedded=true&url=https://treecanada.lutaapp.com/public/rewards_terms_and_conditions_V1.pdf");
        } else if (titleTextValue == 24) {
            titleText.setText(getString(R.string.contest));
            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);
            pdfView.fromAsset("how_to_play.pdf").load();
        } else if (titleTextValue == 10) {
            titleText.setText(getString(R.string.str_vacation_check_list));
            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);
            downloadIcon.setVisibility(View.VISIBLE);
            pdfView.fromAsset("vacation_check_list.pdf").load();
        } else if (titleTextValue == 6) {
            titleText.setText(getString(R.string.str_luta_store));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 7) {
            titleText.setText(getString(R.string.str_resources));
            boolean isFromResources = getIntent().getBooleanExtra("isFromResources", true);
            if (!isFromResources) {
                titleText.setText(getString(R.string.str_incentives));
            }
            myWebView.getSettings().setJavaScriptEnabled(true);
            webLoadingProgress.setVisibility(View.VISIBLE);
            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    webLoadingProgress.setVisibility(View.GONE);

                }
            });
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 21) {
            titleText.setText(getString(R.string.plant_trees));
            myWebView.getSettings().setJavaScriptEnabled(true);
            //myWebView.loadUrl("https://shop.lutaapp.com/products/one-tree-planted");
            myWebView.loadUrl("https://shop.lutaapp.com/products/tree-canada-national-greening-program");
        } else if (titleTextValue == 9) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            titleText.setText(getString(R.string.str_enbridge));
            String url = getIntent().getStringExtra("url");
            myWebView.getSettings().setJavaScriptEnabled(true);
            webLoadingProgress.setVisibility(View.VISIBLE);
            myWebView.setWebViewClient(new WebViewClient() {

                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                //add this line to Hide pop-out tool bar of pdfview in pagLoadFinish
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    webLoadingProgress.setVisibility(View.GONE);
                    //url="https://ecoshift.lutaapp.com/redirect?code=ieJ_KcYTybRYXOiIaMaW4t7mkklaFL2yuQ4mKVW5-AE&state=X";

                    if (url.contains("https://ecoshift.lutaapp.com/redirect?code=")) {
                        String code = getEnbridgeCodeUrl(url);
                        if (!code.isEmpty()) {
                            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                            String customerId = getIntent().getStringExtra("hydro_customer_id");
                            ConnectWithHydroModel connectWithHydroModel = new ConnectWithHydroModel();
                            connectWithHydroModel.enbridge_customer_code = code;
                            connectWithHydroModel.hydro_customer_id = customerId;
                            connectWithHydroModel.hasEnbridgePermission = "1";
                            connectWithHydroModel.fkUserId = userId;

                            postEnbridgeCode(WebViewActivity.this, connectWithHydroModel, "postEnbridgeCode");
                        }
                    }
                }
            });
            myWebView.loadUrl(url);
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

    private String getAccessTokenFromUrl(String url) {
        Uri uri = Uri.parse(url);
        return uri.getQueryParameter("accessToken");
    }

    private String getEnbridgeCodeUrl(String url) {
        Uri uri = Uri.parse(url);
        return uri.getQueryParameter("code");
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

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("SignupApiCall")) {

            parseLoginSignup(this, jsonElement, true);

          /*  Intent intent = new Intent(WebViewActivity.this, OnBoardingQuestionsScreen.class);
            intent.putExtra("isFromOnBoarding", true);
            startActivity(intent);
            finishAffinity();*/
        } else if (apiTag.equalsIgnoreCase("postEnbridgeCode")) {
            setResult(RESULT_OK);
            finish();
        }
    }
}