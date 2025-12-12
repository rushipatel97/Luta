package com.luta.trees.utils;

import static androidx.core.content.ContextCompat.checkSelfPermission;
import static com.luta.trees.application.LutaApplication.getAppContext;

import android.Manifest;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.Html;
import android.text.util.Linkify;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.androidadvance.topsnackbar.TSnackbar;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.activities.HomeScreen;
import com.luta.trees.activities.ImageScreen;
import com.luta.trees.activities.PdfViewScreen;
import com.luta.trees.api.ApiClient;
import com.luta.trees.database.AppDatabase;
import com.luta.trees.entities.DetectTrip;
import com.luta.trees.entities.Trip;
import com.luta.trees.interfaces.ApiInterface;
import com.luta.trees.models.DailyEngagementModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Commons {

    // 0=>1-5 years old, 1=>6-10, 2=>11-15, 3=>15+
    // 0=>low, 1=>medium, 2=>high
    // 0=>non, 1=>submitted, 2=>approved,3=>declined
    // 0=>electric, 1=>hybrid, 2=>gasoline
    //0=>My Car,1=>Public Transportation,2=>Car pool,3=>Motorbike,4=>Bike,5=>Walking

    public static int tripId = 0;
    public static final int MY_PERMISSIONS_REQUEST_GALLERY = 333;
    public static final String UserAgent = "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/47.0.2526.106 Safari/537.36";
    public static final String NoInternetConnection = "No Internet Connection";
    public static final String SettingsApi = "settingsApi";
    public static final String authToken = "authToken";
    public static final String userId = "userId";
    public static final String air_mile_collector_number = "air_mile_collector_number";
    public static final String province = "province";
    public static final String profilepic = "profilepic";
    public static final String coins = "coins";
    public static final String userName = "userName";
    public static final String fullName = "fullName";
    public static final String email = "email";
    public static final String postalCode = "postalCode";
    public static final String airConditionId = "airConditionId";
    public static final String furanceId = "furanceId";
    public static final String deepLink = "deepLinkReferFriend";
    public static final String isIntroScreenSeen = "isIntroScreenSeen";
    public static final String isFirstTimeOpenApp = "isFirstTimeOpenApp";


    /*Api Calls*/
    public static final String loginApi = "loginApiCall";
    public static final String signupApi = "signupApi";
    public static final String forgetApi = "forgetApi";
    public static final String getAllActivityApi = "getAllActivityApi";
    public static final String newsLetterApi = "newsLetterApi";
    public static final String listAlerts = "listAlerts";
    public static final String redeemApi = "redeemApi";
    public static final String redeemEcoChampApi = "redeemEcoChampApi";
    public static final String redeemPosApi = "redeemPosApi";
    public static final String redeemEcoChampPosApi = "redeemEcoChampPosApi";
    public static final String redeemHistory = "redeemHistory";
    public static final String stateApi = "stateApi";
    public static final String cityApi = "cityApi";
    public static final String furancePostApi = "furancePostApi";
    public static final String airPostApi = "airPostApi";
    public static final String furanceGetApi = "furanceGetApi";
    public static final String furanceGetApiUpdate = "furanceGetApiUpdate";
    public static final String furanceGetRewardsApi = "furanceGetRewardsApi";
    public static final String airGetRewardsApi = "airGetRewardsApi";
    public static final String airGetApi = "airGetApi";
    public static final String airGetApiUpdate = "airGetApiUpdate";
    public static final String automobileGetApi = "automobileGetApi";
    public static final String UsergetApi = "UsergetApi";
    public static final String UserPutApi = "UserPutApi";
    public static final String furancePutApi = "furancePutApi";
    public static final String airconditionPutApi = "airconditionPutApi";
    public static final String automobilePutApi = "automobilePutApi";
    public static final String carYear = "carYear";
    public static final String carMake = "carMake";
    public static final String carModel = "carModel";
    public static final String updateCar = "updateCar";
    public static final String updateUser = "updateUser";
    public static final String addCar = "addCar";
    public static final String gasolineGetYearApi = "gasolineGetYearApi";
    public static final String gasolineGetMakeApi = "gasolineGetMakeApi";
    public static final String gasolineGetModelApi = "gasolineGetModelApi";
    public static final String pGetYearApi = "pGetYearApi";
    public static final String pGetMakeApi = "pGetMakeApi";
    public static final String pGetModelApi = "pGetModelApi";
    public static final String eGetYearApi = "eGetYearApi";
    public static final String eGetMakeApi = "eGetMakeApi";
    public static final String eGetModelApi = "eGetModelApi";
    public static final String isFromCanada = "isFromCanada";
    public static final String GetDailyChallenge = "GetDailyChallenge";
    public static final String GetDailyChallengeTab = "GetDailyChallengeTab";
    public static final String Get7DaysChallenge = "Get7DaysChallenge";
    public static final String Get7DaysChallengeTab = "Get7DaysChallengeTab";
    public static final String postDailyChallenge = "postDailyChallenge";
    public static final String updateDailyChallenge = "updateDailyChallenge";
    public static final String deleteDailyChallenge = "deleteDailyChallenge";
    public static final String getCaraSuggestion = "getCaraSuggestion";
    public static final String getGasCosting = "getGasCosting";
    public static final String postAutomobileAPi = "postAutomobileAPi";
    public static final String updateAutomobileAPi = "updateAutomobileAPi";
    public static final String getNrCanAutomobileAPi = "getNrCanAutomobileAPi";
    public static final String getQuestionsApi = "getQuestionsApi";
    public static final String getQuestionsRefreshApi = "getQuestionsRefreshApi";
    public static final String getQuestionsLoadApi = "getQuestionsLoadApi";
    public static final String getCSRLoadApi = "getCSRLoadApi";
    public static final String getQuestionsBYidApi = "getQuestionsBYidApi";
    public static final String bookTestDrive = "bookTestDrive";
    public static final String inhomeConsultation = "inhomeConsultation";
    public static final String nrcanPostApi = "nrcanPostApi";
    public static final String changePassword = "changePassword";
    public static final String addQuestions = "addQuestions";
    public static final String updateQuestions = "updateQuestions";
    public static final String getAnswers = "getAnswers";
    public static final String getListComments = "getListComments";
    public static final String getAnswersChild = "getAnswersChildgetAnswersChild";
    public static final String getAnswersReply = "getAnswersReply";
    public static final String postAnswers = "postAnswers";
    public static final String likeQuestionAnswers = "likeQuestionAnswers";
    public static final String deleteQuestions = "deleteQuestions";
    public static final String deleteAnswers = "deleteAnswers";
    public static final String getQuestionsByUser = "getQuestionsByUser";
    public static final String getOtherUser = "getOtherUser";
    public static final String addFood = "addFood";
    public static final String addFlight = "addFlight";
    public static final String getFlight = "getFlight";
    public static final String getCarbonFootPrint = "getCarbonFootPrint";
    public static final String getCarbonFootPrintNoProgress = "getCarbonFootPrintNoProgress";
    public static final String getFlightRefresh = "getFlightRefresh";
    public static final String getFood = "getFood";
    public static final String getFoodRefresh = "getFoodRefresh";
    public static final String getCustomers = "getCustomers";
    public static final String loginOTP = "loginOTP";
    public static final String loginOTPVerify = "loginOTPVerify";
    public static final String getCustomerbyprefix = "customerbyprefix";

    /*Preferences*/
    public static final String userInfoAdded = "userInfoAdded";
    public static final String isOnBoardingQuestionComplete = "isOnBoardingQuestionComplete";
    public static final String isOnBoardingVideoComplete = "isOnBoardingVideoComplete";
    public static final String isEnergyTabOpen = "isEnergyTabOpen";
    public static final String furnaceAdded = "furnaceAdded";
    public static final String furnaceBuilding = "furnaceBuilding";
    public static final String furnaceBuildingIndex = "furnaceBuildingIndex";
    public static final String acAdded = "acAdded";
    public static final String dailyGhgAdded = "dailyGhgAdded";
    public static final String flightAdded = "flightAdded";
    public static final String foodAdded = "foodAdded";
    public static final String flighDate = "flighDate";
    public static final String foodDate = "foodDate";

    public static boolean isLikeUpdated = false;
    public static boolean isCommentUpdated = false;
    public static int isLiked = 0;
    public static int postId = 0;
    public static int likeCount = 0;
    public static int commentCount = 0;
    public static int NOTIFICATION_PERMISSION_REQUEST_CODE = 105;

    public static final int pageRecordSize = 10;
    public static final double treesValue = 180;

    public static final String demoVideoUrl = "https://videos.pexels.com/video-files/3959544/3959544-hd_1080_2048_25fps.mp4";
    public static final String dynamicLinkCustomScheme = "https://www.rogers.com/app";
    public static final Linkify.TransformFilter filter = (match, url) -> match.group();

    public static String getJsonString(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return "";
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsString();
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static double getJsonDouble(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return 0.00;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsDouble();
            }
            return 0.00;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.00;
        }
    }

    public static int getJsonInt(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return 0;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsInt();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static long getJsonLong(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return 0;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsLong();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static boolean getJsonBoolean(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return false;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsBoolean();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean getJsonBooleanInt(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return false;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsInt() == 1;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static JsonArray getJsonArray(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return null;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsJsonArray();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JsonObject getJsonObject(JsonObject jsonObject, String key) {
        try {
            if (jsonObject == null || !jsonObject.has(key)) {
                return null;
            }
            if (jsonObject.get(key) != null && !jsonObject.get(key).isJsonNull()) {
                return jsonObject.get(key).getAsJsonObject();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void setString(String key, String value) {
        LutaPreferences.getInstance().getEditor().putString(key, value).apply();
    }

    public static void setInt(String key, int value) {
        LutaPreferences.getInstance().getEditor().putInt(key, value).apply();
    }

    public static void setLong(String key, long value) {
        LutaPreferences.getInstance().getEditor().putLong(key, value).apply();
    }

    public static void setBoolean(String key, boolean value) {
        LutaPreferences.getInstance().getEditor().putBoolean(key, value).apply();
    }

    public static String getString(String key) {
        return LutaPreferences.getInstance().getPref().getString(key, "");
    }

    public static int getInt(String key) {
        return LutaPreferences.getInstance().getPref().getInt(key, 0);
    }

    public static long getLong(String key) {
        return LutaPreferences.getInstance().getPref().getLong(key, 0);
    }

    public static boolean getBoolean(String key) {
        return LutaPreferences.getInstance().getPref().getBoolean(key, true);
    }

    public static void hideKeyboard(Activity activity) {
        if (activity != null && !activity.isDestroyed()) {
            InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
            View view = activity.getCurrentFocus();
            if (view == null) {
                view = new View(activity);
            }
            if (imm != null) {
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    public static void showSnackbar(Context context, String message, boolean isSuccess) {
        if (context != null && !((Activity) context).isDestroyed()) {
            TSnackbar snackbar = TSnackbar.make(((Activity) context).findViewById(android.R.id.content), message, TSnackbar.LENGTH_SHORT);
            View snackbarView = snackbar.getView();
            int topPadding = 50; // in pixels, adjust as needed
            snackbarView.setPadding(
                    snackbarView.getPaddingLeft(),
                    topPadding,
                    snackbarView.getPaddingRight(),
                    snackbarView.getPaddingBottom()
            );
            //snackbarView.setPadding(0, 0, 0, 0);
            if (isSuccess) {
                snackbarView.setBackgroundColor(context.getResources().getColor(R.color.rightKnowledgeTestAnswerColor));
            } else {
                snackbarView.setBackgroundColor(context.getResources().getColor(R.color.errorToastColorRed));
            }
            TextView textView = snackbarView.findViewById(com.androidadvance.topsnackbar.R.id.snackbar_text);
            textView.setWidth(RelativeLayout.LayoutParams.WRAP_CONTENT);
            textView.setGravity(Gravity.CENTER);
            textView.setTextColor(Color.WHITE);
            textView.setTextSize(13f);
            textView.setMaxLines(3);

            snackbar.show();
        }
    }

    public static boolean readWritePremissionCheck(Context context) {
        return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED;
    }

    public static void callReadWritePermission(Context context) {
        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
    }

    public static String getDateString(long timeStamp) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd MMM HH:mm");
        return formatter.format(new Date((timeStamp * 1000)));
    }

    public static void dimBehind(PopupWindow popupWindow) {
        View container;
        if (popupWindow.getBackground() == null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                container = (View) popupWindow.getContentView().getParent();
            } else {
                container = popupWindow.getContentView();
            }
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                container = (View) popupWindow.getContentView().getParent().getParent();
            } else {
                container = (View) popupWindow.getContentView().getParent();
            }
        }
        Context context = popupWindow.getContentView().getContext();
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        WindowManager.LayoutParams p = (WindowManager.LayoutParams) container.getLayoutParams();
        p.flags = WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        p.dimAmount = 0.3f;
        wm.updateViewLayout(container, p);
    }

    public static int categoryIndex(int i) {
        if (i == 0) {
            return 0;
        }/* else if (i == 1) {
            return 1;
        } */ else if (i == 1) {
            return 2;
        } else if (i == 2) {
            return 3;
        } else if (i == 3) {
            return 4;
        } else if (i == 4) {
            return 8;
        }/* else if (i == 5) {
            return 9;
        }*/ else if (i == 5) {
            return 5;
        } else if (i == 6) {
            return 6;
        } else if (i == 7) {
            return 7;
        } else if (i == 8) {
            return 7;
        } else if (i == 13) {
            return 13;
        } else if (i == 14) {
            return 14;
        } else if (i == 15) {
            return 15;
        }
        return 0;
    }

    public static int categoryIndexRevert(int i) {
        if (i == 0) {
            return 0;
        }/* else if (i == 1) {
            return 1;
        }*/ else if (i == 2) {
            return 1;
        } else if (i == 3) {
            return 2;
        } else if (i == 4) {
            return 3;
        } else if (i == 5) {
            return 5;
        } else if (i == 6) {
            return 6;
        } else if (i == 7) {
            return 8;
        } else if (i == 8) {
            return 4;
        }/* else if (i == 9) {
            return 6;
        }*/ else if (i == 10) {
            return 7;
        }
        return 0;
    }

    public static String getStateString(String state) {

        if (state.equalsIgnoreCase("Alberta")) {
            return "Alberta";
        } else if (state.equalsIgnoreCase("British Columbia")) {
            return "Colombie britannique";
        } else if (state.equalsIgnoreCase("Manitoba")) {
            return "Manitoba";
        } else if (state.equalsIgnoreCase("New Brunswick")) {
            return "Nouveau-Brunswick";
        } else if (state.equalsIgnoreCase("Newfoundland and Labrador")) {
            return "Terre-Neuve-et-Labrador";
        } else if (state.equalsIgnoreCase("Northwest Territories")) {
            return "Territoires du nord-ouest";
        } else if (state.equalsIgnoreCase("Nova Scotia")) {
            return "Nouvelle-Écosse";
        } else if (state.equalsIgnoreCase("Nunavut")) {
            return "Nunavut";
        } else if (state.equalsIgnoreCase("Prince Edward Island")) {
            return "Île-du-Prince-Édouard";
        } else if (state.equalsIgnoreCase("Quebec")) {
            return "Québec";
        } else if (state.equalsIgnoreCase("Saskatchewan")) {
            return "Saskatchewan";
        } else if (state.equalsIgnoreCase("Yukon")) {
            return "Yukon";
        } else if (state.equalsIgnoreCase("Labrador")) {
            return "Labrador";
        }

        return state;
    }

    public static String getStateEnglishString(String state) {

        if (state.equalsIgnoreCase("Alberta")) {
            return "Alberta";
        } else if (state.equalsIgnoreCase("Colombie britannique")) {
            return "British Columbia";
        } else if (state.equalsIgnoreCase("Manitoba")) {
            return "Manitoba";
        } else if (state.equalsIgnoreCase("Nouveau-Brunswick")) {
            return "New Brunswick";
        } else if (state.equalsIgnoreCase("Terre-Neuve-et-Labrador")) {
            return "Newfoundland and Labrador";
        } else if (state.equalsIgnoreCase("Territoires du nord-ouest")) {
            return "Northwest Territories";
        } else if (state.equalsIgnoreCase("Nouvelle-Écosse")) {
            return "Nova Scotia";
        } else if (state.equalsIgnoreCase("Nunavut")) {
            return "Nunavut";
        } else if (state.equalsIgnoreCase("Île-du-Prince-Édouard")) {
            return "Prince Edward Island";
        } else if (state.equalsIgnoreCase("Québec")) {
            return "Quebec";
        } else if (state.equalsIgnoreCase("Saskatchewan")) {
            return "Saskatchewan";
        } else if (state.equalsIgnoreCase("Yukon")) {
            return "Yukon";
        } else if (state.equalsIgnoreCase("Labrador")) {
            return "Labrador";
        }

        return state;
    }

    public static String getLevel(int score, Context context) {
        if (score < 100) {
            return context.getResources().getString(R.string.str_engager2);
        } else if (score < 250) {
            return context.getResources().getString(R.string.str_influencer2);
        } else {
            return context.getResources().getString(R.string.str_super_influencer2);
        }
    }

    public static int dpToPixels(int dp, Context context) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) (dp * density + 0.5f);
    }

    public static List<String> getMultipleUsername(String text) {

        List<String> strings = new ArrayList<>();
        String findStr = "<u username=";
        int lastIndex = 0;

        while (lastIndex != -1) {

            lastIndex = text.indexOf(findStr, lastIndex);

            if (lastIndex != -1) {
                String formatText = text.substring(lastIndex);
                formatText = formatText.replace("<u username=\"", "");
                String[] arr = formatText.split("\">", 2);
                formatText = arr[0];
                strings.add(formatText);
                lastIndex += findStr.length();
            }
        }

        return strings;
    }

    public static List<String> getMultipleUserID(String text) {

        List<String> strings = new ArrayList<>();
        String findStr = "<u userId=";
        int lastIndex = 0;

        while (lastIndex != -1) {

            lastIndex = text.indexOf(findStr, lastIndex);

            if (lastIndex != -1) {
                String formatText = text.substring(lastIndex);
                formatText = formatText.replace("<u userId=\"", "");
                String[] arr = formatText.split("\">", 2);
                formatText = arr[0];
                strings.add(formatText);
                lastIndex += findStr.length();
            }
        }

        return strings;
    }

    public static String getMultipleTags(String text, String mainText) {
        try {
            String findStr = "<u userId=\"" + text + "\">";
            String[] first = mainText.split(findStr, 2);
            String[] arr = first[1].split("</u>", 2);

            return arr[0];
        } catch (Exception exception) {
            return Html.fromHtml(mainText).toString();
        }


    }

    public static String getMultipleTagsName(String text, String mainText) {
        try {
            String findStr = "<u username=\"" + text + "\">";
            String[] first = mainText.split(findStr, 2);
            String[] arr = first[1].split("</u>", 2);

            return arr[0];
        } catch (Exception exception) {
            return Html.fromHtml(mainText).toString();
        }


    }

    public static String getUsername(String text) {

        if (text.contains("<u username=")) {
            String formatText = text;
            formatText = formatText.replace("<u username=", "");
            String[] arr = formatText.split(">", 2);
            formatText = arr[0];
            return formatText;
        } else {
            return "";
        }
    }

    public static List<Integer> filter(String category, List<String> tags) {
        ArrayList<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < tags.size(); i++) {
            //Log.v("filter", filterTerm);
            if (tags.get(i).equalsIgnoreCase(category)) {
                indexes.add(i);
            }// end of if
        }// end of for

        return indexes;
    }

    public static void showKeyboard(Activity activity) {
        View view = activity.getCurrentFocus();
        InputMethodManager methodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        assert methodManager != null && view != null;
        methodManager.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
    }

    public static void displayImage(Context context, String url) {
        if (url == null || url.equalsIgnoreCase("") || !url.startsWith("http")) {
            return;
        }
        Intent intent = new Intent(context, ImageScreen.class);
        intent.putExtra("url", url);
        context.startActivity(intent);
        
        /*ImagePopup imagePopup = new ImagePopup(context);
        imagePopup.setBackgroundColor(Color.BLACK);  // Optional
        imagePopup.setFullScreen(true); // Optional
        imagePopup.setHideCloseIcon(true);  // Optional
        imagePopup.setImageOnClickClose(true);  // Optional

        imagePopup.initiatePopup(imageView.getDrawable()); // Load Image from Drawable
        imagePopup.viewPopup();*/
    }

    public static File createImageFile(Context context) {
        File dir;
        String dirPath;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            dirPath = context.getExternalFilesDir(null).getAbsolutePath();
            dir = new File(dirPath);
        } else {
            dirPath = Environment.getExternalStorageDirectory().getAbsolutePath();
            dir = new File(dirPath);
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dirPath);
        return file;
    }

    public static boolean galleryPermissionCheck(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED;
        } else {
            return checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                    || checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                    || checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED;
        }
    }

    public static void callGalleryPermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.CAMERA}, MY_PERMISSIONS_REQUEST_GALLERY);
        } else {
            ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA}, MY_PERMISSIONS_REQUEST_GALLERY);
        }
    }

    public static String store(Bitmap bm, String fileName) {
        fileName = "." + fileName;
        File dir;
        String dirPath;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            dirPath = getAppContext().getExternalFilesDir(null).getAbsolutePath() + "/Screenshots";
            dir = new File(dirPath);
        } else {
            dirPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Screenshots";
            dir = new File(dirPath);
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dirPath, fileName);
        try {
            FileOutputStream fOut = new FileOutputStream(file);
            bm.compress(Bitmap.CompressFormat.PNG, 85, fOut);
            fOut.flush();
            fOut.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file.getAbsolutePath();
    }

    public static final int tripCount = 15;
    private static long lastMillis = 0;

    /*public static void isTripOver(TripDetails tripDetail) {
        AsyncTask.execute(() -> {
            int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
            List<TripDetails> tripDetails = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAll(tripId);

            if (tripDetails.size() < tripCount) {
                return;
            }

            if (tripDetail.speed > 0.6 && tripDetail.speed < 5) {

            } else {
                lastMillis = Calendar.getInstance().getTimeInMillis();
            }

            long time1 = 5000;
            long time2 = 4000;
            if (time1 - time2 > 150000) {
                double speed = 0;
                for (int i = 0; i < tripDetails.size(); i++) {
                    speed = speed + tripDetails.get(i).speed;
                }

                speed = speed / tripDetails.size();

                String modeOfTransportation = "5";
                if (speed >= 0.6 && speed <= 5) {
                    modeOfTransportation = "5";
                } else if (speed > 5 && speed <= 10) {
                    modeOfTransportation = "4";
                } else if (speed > 10) {
                    modeOfTransportation = "0";
                }

                // Let' say, speed = 12km/h
                // time is 600 seconds
                // so distance will be ((time / 60) * speed);
                insertApiCall(modeOfTransportation, speed, time1 - time2);
            }
        });
    }*/

    public static void insertApiCall(String modeOfTransportation, double distance, DetectTrip detectTrip) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        createNewTrip("");

        String carType = "0";
        DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0, userId, getCurrentDateApi(), String.valueOf(distance), modeOfTransportation, "", carType, 1, System.currentTimeMillis() / 1000);

        Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_WEEK);

        dailyEngagementModel.is_travelling_sunday = day == 1 ? "1" : "0";
        dailyEngagementModel.is_travelling_monday = day == 2 ? "1" : "0";
        dailyEngagementModel.is_travelling_tuesday = day == 3 ? "1" : "0";
        dailyEngagementModel.is_travelling_wednesday = day == 4 ? "1" : "0";
        dailyEngagementModel.is_travelling_thursday = day == 5 ? "1" : "0";
        dailyEngagementModel.is_travelling_friday = day == 6 ? "1" : "0";
        dailyEngagementModel.is_travelling_saturday = day == 7 ? "1" : "0";

        dailyEngagementModel.travel_type = "1";

        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        String language = Commons.getSystemLanguage();
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        retrofit2.Call<JsonElement> call = apiService.postDailyEngagement("userdailyengagementautomated", dailyEngagementModel, authToken, language);
        try {
            call.execute();

            AsyncTask.execute(() -> {
                appendLog("Trip Got Updated");
                detectTrip.uploaded = 1;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);
            });
        } catch (IOException e) {
            e.printStackTrace();

            AsyncTask.execute(() -> {
                appendLog("Trip Update Failed");
                detectTrip.uploaded = 0;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);
            });
        }
    }

    public static double distance(double lat1, double lon1, double lat2, double lon2) {
        Location locationA = new Location("Point A");
        locationA.setLatitude(lat1);
        locationA.setLongitude(lon1);

        Location locationB = new Location("Point B");
        locationB.setLatitude(lat2);
        locationB.setLongitude(lon2);

        double distance = locationA.distanceTo(locationB);   // in meters
        return locationA.distanceTo(locationB) / 1000;
    }

    public static String getCurrentDateApi() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return df.format(c);
    }

    public static String getSelectedDays(DailyEngagementModel dailyEngagementModel, Context context) {

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getResources().getString(R.string.str_days) + " ");

        if (dailyEngagementModel.is_travelling_monday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_monday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_tuesday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_tuesday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_wednesday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_wednesday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_thursday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_thursday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_friday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_friday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_saturday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_saturday)).append(", ");
        }

        if (dailyEngagementModel.is_travelling_sunday.equalsIgnoreCase("1")) {
            stringBuilder.append(context.getResources().getString(R.string.str_sunday)).append(", ");
        }

        String s = stringBuilder.toString().trim();

        if (s.endsWith(",")) {
            s = s.substring(0, s.length() - 1);
        }
        return s;
    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }

    public static boolean checkTime() {
        try {
            if (Calendar.getInstance().get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY) {
                return false;
            }

            Calendar fromTime = Calendar.getInstance();
            fromTime.set(Calendar.HOUR_OF_DAY, 12);
            fromTime.set(Calendar.MINUTE, 0);
            fromTime.set(Calendar.SECOND, 0);

            Calendar toTime = Calendar.getInstance();
            toTime.set(Calendar.HOUR_OF_DAY, 23);
            toTime.set(Calendar.MINUTE, 59);
            toTime.set(Calendar.SECOND, 59);

            Calendar currentTime = Calendar.getInstance();

            if (currentTime.after(fromTime) && currentTime.before(toTime)) {
                return true;
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public static boolean checkTime(long timeStamp) {
        try {
            long to = timeStamp + (2 * 60 * 60);
            long from = Calendar.getInstance().getTimeInMillis() / 1000;

            return from > to;
        } catch (Exception e) {
            return false;
        }
    }

    public static int dpToPx(int dp, Context context) {
        //   return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }

    public static boolean checkLocationPermission(Context context) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            return ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_BACKGROUND_LOCATION) == PackageManager.PERMISSION_GRANTED;
        } else {
            return checkPermission(context);
        }
    }

    public static boolean checkActivityPermission(Context context) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
                Intent startIntent = new Intent(context, PermissionRationalActivity.class);
                ((HomeScreen) context).startActivityForResult(startIntent, 113);
                return false;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    public static boolean checkPermission(Context context) {
        int result = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION);
        int result1 = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION);
        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
    }

    public static boolean isMyServiceRunning(Class<?> serviceClass, Context context) {
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public static void createNewTrip(String info) {
        AsyncTask.execute(() -> {
            Trip trip = new Trip();
            trip.created = Calendar.getInstance().getTimeInMillis();
            trip.trip_mode = info;
            AppDatabase.getInstance(getAppContext()).tripDao().insert(trip);

            Commons.tripId = AppDatabase.getInstance(getAppContext()).tripDao().getLastId();
            LutaPreferences.getInstance().getEditor().putInt("tripId", Commons.tripId).apply();

            appendLog("New Trip Created");
        });
    }

    public static boolean isToday(String date) {
        try {
            Date initDate = new SimpleDateFormat("dd-MM-yyyy").parse(date);
            if (initDate != null) {
                long difference = initDate.getTime() - (initDate.getTime() - (15 * 24 * 60 * 60 * 1000));
                int days = (int) (difference / (1000 * 60 * 60 * 24));
                return days <= 28;
                //return DateUtils.isToday(initDate.getTime()) || (initDate.getTime() == yesterday().getTime());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return false;
    }

    private static Date yesterday() {
        final Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, -1);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public static void appendLog(String text) {
        /*File logFiles = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "Rogers");
        if (!logFiles.exists()) {
            logFiles.mkdirs();
        }

        File logFile = new File(logFiles.getAbsolutePath() + "/locationLogs16.txt");
        if (!logFile.exists()) {
            try {
                logFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentDateandTime = sdf.format(new Date());

        try {
            BufferedWriter buf = new BufferedWriter(new FileWriter(logFile, true));
            buf.append(currentDateandTime);
            buf.newLine();
            buf.append(text);
            buf.append("\n");
            buf.append("\n");
            buf.newLine();
            buf.close();
        } catch (IOException e) {
            e.printStackTrace();
        }*/
    }

    public static String extractLinks(String text) {
        List<String> links = new ArrayList<>();
        Matcher m = Patterns.WEB_URL.matcher(text);
        while (m.find()) {
            String url = m.group();
            links.add(url);
        }

        if (links.size() > 0) {
            return links.get(links.size() - 1);
        } else {
            return "";
        }
    }

    public static ArrayList<String> getStringArrayList(String eat_meat, Context context) {
        ArrayList<String> strings = new ArrayList<>();
        if (eat_meat.equalsIgnoreCase("0")) {
            strings.add(context.getResources().getString(R.string.str_my_beef_consumption_this_week));
            strings.add(context.getResources().getString(R.string.str_my_lamb_consumption_this_week));
            strings.add(context.getResources().getString(R.string.str_i_only_ate_white_meat_this_week));
            strings.add(context.getResources().getString(R.string.str_i_was_a_vegetarian_this_week));
            strings.add(context.getResources().getString(R.string.str_i_was_vegan_this_week));
        } else if (eat_meat.equalsIgnoreCase("1")) {
            strings.add(context.getResources().getString(R.string.str_my_beef_consumption_this_week));
            strings.add(context.getResources().getString(R.string.str_my_lamb_goat_consumption_this_week));
            strings.add(context.getResources().getString(R.string.str_i_only_ate_white_meat_this_week));
            strings.add(context.getResources().getString(R.string.str_i_was_a_vegetarian_this_week));
            strings.add(context.getResources().getString(R.string.str_i_was_vegan_this_week));
        } else if (eat_meat.equalsIgnoreCase("2") || eat_meat.equalsIgnoreCase("3")) {
            strings.add(context.getResources().getString(R.string.str_i_was_a_vegetarian_this_week));
            strings.add(context.getResources().getString(R.string.str_i_was_vegan_this_week));
        }
        return strings;
    }

    public static String getStringSelectedAns(String eat_meat, String whichIndex) {
        if (eat_meat.equalsIgnoreCase("0")) {
            if (whichIndex.equalsIgnoreCase("0")) {
                return "My beef consumption this week";
            } else if (whichIndex.equalsIgnoreCase("1")) {
                return "My Lamb consumption this week";
            } else if (whichIndex.equalsIgnoreCase("2")) {
                return "I only ate white meat this week";
            } else if (whichIndex.equalsIgnoreCase("3")) {
                return "I was a vegetarian this week";
            } else if (whichIndex.equalsIgnoreCase("4")) {
                return "I was Vegan this week";
            }
        } else if (eat_meat.equalsIgnoreCase("1")) {
            if (whichIndex.equalsIgnoreCase("0")) {
                return "My beef consumption this week";
            } else if (whichIndex.equalsIgnoreCase("1")) {
                return "My lamb/goat consumption this week";
            } else if (whichIndex.equalsIgnoreCase("2")) {
                return "I only ate white meat this week";
            } else if (whichIndex.equalsIgnoreCase("3")) {
                return "I was a vegetarian this week";
            } else if (whichIndex.equalsIgnoreCase("4")) {
                return "I was Vegan this week";
            }
        } else if (eat_meat.equalsIgnoreCase("2") || eat_meat.equalsIgnoreCase("3")) {
            if (whichIndex.equalsIgnoreCase("0")) {
                return "I was a vegetarian this week";
            } else if (whichIndex.equalsIgnoreCase("1")) {
                return "I was Vegan this week";
            }
        }

        return "";
    }

    public static String getBadgeDescription(int bagde, Context context) {
        if (bagde == 0) {
            return context.getResources().getString(R.string.str_earn_this_badge_by_finishing_your_initial_interview);
        } else if (bagde == 1) {
            return context.getResources().getString(R.string.str_earn_one_badge_for_the_first_tree_planted_a_second_badge_for_planting_five_trees_and_a_third_for_planting_ten_or_more_trees);
        } else if (bagde == 2) {
            return context.getResources().getString(R.string.str_earn_this_badge_when_you_post_for_the_first_time_in_the_community_hub);
        } else if (bagde == 3) {
            return context.getResources().getString(R.string.str_earn_this_badge_every_time_you_share_a_post_from_the_community_hub_on_your_social_media_or_successfully_refer_a_friend_to_the_app);
        } else if (bagde == 4) {
            return context.getResources().getString(R.string.str_earn_this_badge_every_time_your_offset_a_flight_trip_please_do_fill_out_the_flight_information_on_the_app_to_calculate_the_air_travel_impact_and_earn_badges);
        } else if (bagde == 5) {
            return context.getResources().getString(R.string.str_earn_this_badge_when_you_achieve_the_super_influencer_status_in_the_community_hub);
        } else if (bagde == 6) {
            return context.getResources().getString(R.string.str_earn_this_badge_every_time_you_reduce_your_monthly_footprint_by_10_from_your_baseline_set_up_by_your_initial_interview);
        } else if (bagde == 7) {
            return context.getResources().getString(R.string.str_earn_this_badge_each_time_you_leave_a_like_or_comment_on_5_posts_in_the_community_hub);
        } else if (bagde == 8) {
            return context.getResources().getString(R.string.str_earn_this_badge_every_time_you_are_an_active_user_for_a_month);
        } else if (bagde == 9) {
            return context.getResources().getString(R.string.str_earn_this_badge_by_compensating_for_your_estimated_annual_footprint_by_planting_trees_on_the_app);
        }
        return "";
    }

    public static String getSystemLanguage() {
        String language = "";
        if (Locale.getDefault().getDisplayLanguage().equalsIgnoreCase("français")) {
            language = "fr";
        }
        return language;
    }

    public static Boolean isRogersEnable() {
        return BuildConfig.FLAVOR.contains("Rogers");
        // return true;
    }
    public static Boolean isLutaDemoEnable() {
        return BuildConfig.FLAVOR.contains("LutaDemo");
        // return true;
    }

    public static String getRealPathFromUri(Context context, Uri uri) {
        String filePath = null;

        // Check if the URI is a DocumentProvider URI (e.g., via Storage Access Framework)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT && DocumentsContract.isDocumentUri(context, uri)) {
            // Handle for Document URIs
            String docId = DocumentsContract.getDocumentId(uri);
            if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                String[] split = docId.split(":");
                String type = split[0];
                String path = split[1];

                String selection = MediaStore.Images.Media._ID + " = ?";
                String[] selectionArgs = new String[]{path};

                Cursor cursor = context.getContentResolver().query(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        new String[]{MediaStore.Images.Media.DATA},
                        selection,
                        selectionArgs,
                        null
                );

                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            filePath = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA));
                        }
                    } finally {
                        cursor.close();
                    }
                }
            }
        } else if (ContentResolver.SCHEME_FILE.equals(uri.getScheme())) {
            // If URI is a file scheme (direct file path)
            filePath = uri.getPath();
        } else if (ContentResolver.SCHEME_CONTENT.equals(uri.getScheme())) {
            // Handle content URIs
            Cursor cursor = context.getContentResolver().query(uri, null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        int columnIndex = cursor.getColumnIndex("_data");
                        if (columnIndex != -1) {
                            filePath = cursor.getString(columnIndex);
                        }
                    }
                } finally {
                    cursor.close();
                }
            }
        }

        return filePath;
    }

    public static void showDialogWithTitle(String title, String module, Context context){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(module)
        .setMessage(title)
                .setCancelable(false)
                .setPositiveButton("Ok", (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public static String formatMentions2(String commentStr, Map<String, String> mentionToEmailIDMap) {
        // Sort keys descending by length to avoid partial matching issues
        List<String> sortedKeys = new ArrayList<>(mentionToEmailIDMap.keySet());
        sortedKeys.sort((a, b) -> b.length() - a.length());

        // Escape all mention texts for regex
        for (String mentionText : sortedKeys) {
            String userId = mentionToEmailIDMap.get(mentionText);

            // Escape special regex characters in mentionText
            String escapedMention = Pattern.quote(mentionText);
            String plainName = mentionText.startsWith("@") ? mentionText.substring(1) : mentionText;

            // Regex pattern to match exact mention
            Pattern pattern = Pattern.compile(escapedMention);
            Matcher matcher = pattern.matcher(commentStr);

            StringBuffer sb = new StringBuffer();

            while (matcher.find()) {
                String replacement = "<u userId=\"" + userId + "\">@" + plainName + "</u>";
                matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
            }
            matcher.appendTail(sb);

            commentStr = sb.toString(); // Update for next mention
        }

        return commentStr;
    }
    public static String formatMentions(String commentStr, Map<String, String> mentionToEmailIDMap) {
        // Sort keys descending by length to avoid partial matching issues
        List<String> sortedKeys = new ArrayList<>(mentionToEmailIDMap.keySet());
        sortedKeys.sort((a, b) -> b.length() - a.length());

        // Track replaced regions to avoid overlapping replacements
        List<int[]> replacedRanges = new ArrayList<>();

        for (String mentionText : sortedKeys) {
            String userId = mentionToEmailIDMap.get(mentionText);
            String escapedMention = Pattern.quote(mentionText);
            String plainName = mentionText.startsWith("@") ? mentionText.substring(1) : mentionText;

            Pattern pattern = Pattern.compile(escapedMention);
            Matcher matcher = pattern.matcher(commentStr);

            StringBuffer sb = new StringBuffer();
            int lastIndex = 0;

            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();

                // Skip if this region overlaps with an already replaced one
                boolean overlaps = false;
                for (int[] range : replacedRanges) {
                    if (start < range[1] && end > range[0]) {
                        overlaps = true;
                        break;
                    }
                }

                if (overlaps) {
                    matcher.appendReplacement(sb, Matcher.quoteReplacement(commentStr.substring(start, end)));
                    continue;
                }

                String replacement = "<u userId=\"" + userId + "\">@" + plainName + "</u>";
                matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
                replacedRanges.add(new int[]{sb.length() - replacement.length(), sb.length()});
            }

            matcher.appendTail(sb);
            commentStr = sb.toString();
        }

        return commentStr;
    }

    public static String formatMentions1(String commentStr, Map<String, String> mentionToEmailIDMap) {

        // Sort mention keys by length (descending) to prevent partial replacement conflicts
        List<String> sortedKeys = new ArrayList<>(mentionToEmailIDMap.keySet());
        sortedKeys.sort((a, b) -> b.length() - a.length());

        for (String mentionText : sortedKeys) {
            String userId = mentionToEmailIDMap.get(mentionText);
            String plainName = mentionText.startsWith("@") ? mentionText.substring(1) : mentionText;

            // Replace only full @Mention with formatted HTML
            commentStr = commentStr.replace(mentionText, "<u userId=\"" + userId + "\">@" + plainName + "</u>");
        }

        return commentStr;
    }

    public static String cleanUserTag(String commentText) {
        String cleanedComment = commentText;

        if (commentText.contains("<u username=") && commentText.contains("</u>")) {
            // Remove <u ...> and </u> tags
            cleanedComment = commentText.replaceAll("<u[^>]*>", "").replaceAll("</u>", "");

            // Ensure the result starts with '@'
            cleanedComment = cleanedComment.trim();
            if (!cleanedComment.startsWith("@")) {
                int atIndex = cleanedComment.indexOf("@");
                if (atIndex != -1) {
                    cleanedComment = cleanedComment.substring(atIndex);
                }
            }
        }

        return cleanedComment;
    }

    public static String removeAtBeforeUTag(String commentText) {
        if (commentText.startsWith("@")) {
            return commentText.substring(1);
        }
        return commentText;

    }
    public static String extractMentionedUserIds(String commentStr, Map<String, String> mentionToEmailIDMap) {
        List<String> sortedKeys = new ArrayList<>(mentionToEmailIDMap.keySet());
        sortedKeys.sort((a, b) -> b.length() - a.length());

        Set<String> usedUserIds = new LinkedHashSet<>();

        for (String mentionText : sortedKeys) {
            String userId = mentionToEmailIDMap.get(mentionText);
            String escapedMention = Pattern.quote(mentionText);

            Pattern pattern = Pattern.compile(escapedMention);
            Matcher matcher = pattern.matcher(commentStr);

            if (matcher.find()) {
                usedUserIds.add(userId);
            }
        }

        return String.join(",", usedUserIds);
    }

    public static void viewPdf(String finalPath, Context context) {
        if (!finalPath.contains("http")) {
            if (finalPath.contains("/root_path")) {
                finalPath = finalPath.replace("/root_path", "");
            }
        }
        Intent intent1 = new Intent(context, PdfViewScreen.class);
        intent1.putExtra("uri", finalPath);
        intent1.putExtra("report", "");
        ((Activity) context).startActivityForResult(intent1, 108);
    }

}