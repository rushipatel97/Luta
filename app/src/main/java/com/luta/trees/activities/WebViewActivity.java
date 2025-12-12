package com.luta.trees.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.bumptech.glide.Glide;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.gson.JsonElement;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;

import java.util.HashMap;

public class WebViewActivity extends BaseActivity implements ResponseInterface {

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

        boolean isSSOLogin = getIntent().getBooleanExtra("isSSOLogin", false);
        //  showLoginDialog();

        if (isSSOLogin) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            // Clear cache
            myWebView.clearCache(true);

            // Clear cookies
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeAllCookies(null);
            cookieManager.flush();

            // Clear WebView data (like local storage, database)
            myWebView.clearHistory();
            myWebView.clearFormData();
            WebStorage.getInstance().deleteAllData();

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

                    if (url.contains(BuildConfig.BASE_URL_WEBVIEW + "sso/ssoredirect.php")) {

                        String cookies = CookieManager.getInstance().getCookie(url);
                        HashMap<String, String> keyValuePairs = new HashMap<>();

                        String[] pairs = cookies.split("; ");
                        for (String pair : pairs) {
                            String[] keyValue = pair.split("=", 2);
                            if (keyValue.length == 2) {
                                keyValuePairs.put(keyValue[0], keyValue[1]);
                            }
                        }

                        String accessTokenStr = "";
                        String emailAddress = "";
                        String displayname = "";
                        String departmentStr = "";
                        String officeLocationStr = "";

                        if (keyValuePairs.containsKey("uidno")) {
                            accessTokenStr = keyValuePairs.get("uidno");
                        }

                        if (keyValuePairs.containsKey("umail")) {
                            emailAddress = keyValuePairs.get("umail");
                            if (emailAddress != null) {
                                emailAddress = emailAddress.contains("%40") ? emailAddress.replaceAll("%40", "@") : emailAddress;
                            }
                        }

                        if (keyValuePairs.containsKey("name")) {
                            displayname = keyValuePairs.get("name");
                            if (displayname != null) {
                                displayname = displayname.contains("%20") ? displayname.replaceAll("%20", " ") : displayname;
                                displayname = displayname.contains("%40") ? displayname.replaceAll("%40", "@") : displayname;
                            }
                        }

                        if (keyValuePairs.containsKey("depart")) {
                            departmentStr = keyValuePairs.get("depart");
                            if (departmentStr != null) {
                                departmentStr = departmentStr.contains("%20") ? departmentStr.replaceAll("%20", " ") : departmentStr;
                            }
                        }

                        if (keyValuePairs.containsKey("loc")) {
                            officeLocationStr = keyValuePairs.get("loc");
                            if (officeLocationStr != null) {
                                officeLocationStr = officeLocationStr.contains("%20") ? officeLocationStr.replaceAll("%20", " ") : officeLocationStr;
                            }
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
            myWebView.loadUrl(BuildConfig.BASE_URL_WEBVIEW + "sso/login.php");
        } else if (titleTextValue == 3 || titleTextValue == 8 || titleTextValue == 5 || titleTextValue == 6 || titleTextValue == 7 || titleTextValue == 21) {
            pdfView.setVisibility(View.GONE);
            myWebView.setVisibility(View.VISIBLE);

            myWebView.setWebViewClient(new WebViewClient() {
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    return false; // then it is not handled by default action
                }
            });
        } else {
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

            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);

            if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
                pdfView.setVisibility(View.GONE);
                myWebView.setVisibility(View.VISIBLE);

                String language = Commons.getSystemLanguage();
                String url = BuildConfig.BASE_URL_WEBVIEW + "privacypolicy";
                if (language.equalsIgnoreCase("fr")) {
                    url = BuildConfig.BASE_URL_WEBVIEW + "privacypolicy";
                }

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
            }
        } else if (titleTextValue == 2) {
            titleText.setText(getString(R.string.terms_conditions_title));

            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);

            if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
                pdfView.setVisibility(View.GONE);
                myWebView.setVisibility(View.VISIBLE);

                String language = Commons.getSystemLanguage();
                String url = BuildConfig.BASE_URL_WEBVIEW + "termscondition";
                if (language.equalsIgnoreCase("fr")) {
                    url = BuildConfig.BASE_URL_WEBVIEW + "termscondition";
                }
                myWebView.getSettings().setJavaScriptEnabled(true);
                myWebView.setWebViewClient(new WebViewClient() {

                    @Override
                    public void onPageStarted(WebView view, String url, Bitmap favicon) {
                        super.onPageStarted(view, url, favicon);
                    }

                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);

                    }
                });

                myWebView.loadUrl(url);
            }
        } else if (titleTextValue == 3) {
            titleText.setText(getString(R.string.faqs_title));
            myWebView.getSettings().setJavaScriptEnabled(true);
            String language = Commons.getSystemLanguage();
            if (language.equalsIgnoreCase("fr")) {
                myWebView.loadUrl(BuildConfig.BASE_URL_WEBVIEW + "faq_french");
            } else {
                myWebView.loadUrl(BuildConfig.BASE_URL_WEBVIEW + "faq");
            }
        } else if (titleTextValue == 5) {
            titleText.setText(getString(R.string.str_deals_promotions));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 8) {
            titleText.setText(getString(R.string.str_find_your_ev_match));
            myWebView.getSettings().setJavaScriptEnabled(true);
            myWebView.loadUrl("https://ev.plugndrive.ca/");
        } else if (titleTextValue == 4) {
            titleText.setText(getString(R.string.termsAndCondiTitle));
            myWebView.loadUrl(getResources().getString(R.string.rewardspdf));
        } else if (titleTextValue == 24) {
            titleText.setText(getString(R.string.contest));
            pdfView.setVisibility(View.VISIBLE);
            myWebView.setVisibility(View.GONE);
            pdfView.fromAsset("how_to_play.pdf").load();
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
            myWebView.loadUrl(getIntent().getStringExtra("url"));
        } else if (titleTextValue == 21) {
            titleText.setText(getString(R.string.plant_trees));
            myWebView.getSettings().setJavaScriptEnabled(true);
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

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("SignupApiCall")) {
            parseLoginSignup(this, jsonElement, true);
        }
    }

    private void showLoginDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_login_rogers_demo, null);

        EditText editTextEmail = dialogView.findViewById(R.id.editTextEmail);
        Button buttonSignIn = dialogView.findViewById(R.id.buttonSignIn);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(true)
                .create();

        buttonSignIn.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            String accessTokenStr = "";
            UserModel userModel = new UserModel();
            userModel.username = email;
            userModel.full_name = email;
            userModel.profile_image = "";
            userModel.email_address = email;
            userModel.rbc_email_address = email;
            userModel.branch_code = email;
            userModel.password = String.valueOf(Math.random());
            userModel.city = "-";
            userModel.province = "-";
            userModel.province_territory_livein = "-";
            userModel.refer_user_id = 0;
            userModel.is_verified = "1";

            // signUpNewApiCall(WebViewActivity.this, userModel, "SignupApiCall");
            signInNewApiCallRogers(WebViewActivity.this, userModel, accessTokenStr, "SignupApiCall");
            dialog.dismiss();
        });

        dialog.show();
    }
}