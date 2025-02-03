package com.luta.trees.baseclass;

import static com.luta.trees.utils.Commons.Get7DaysChallenge;
import static com.luta.trees.utils.Commons.GetDailyChallenge;
import static com.luta.trees.utils.Commons.NoInternetConnection;
import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.airGetApi;
import static com.luta.trees.utils.Commons.automobileGetApi;
import static com.luta.trees.utils.Commons.demoVideoUrl;
import static com.luta.trees.utils.Commons.demoVideoUrlForEcoShift;
import static com.luta.trees.utils.Commons.dynamicLinkCustomScheme;
import static com.luta.trees.utils.Commons.furanceGetApi;
import static com.luta.trees.utils.Commons.getCarbonFootPrint;
import static com.luta.trees.utils.Commons.getCarbonFootPrintNoProgress;
import static com.luta.trees.utils.Commons.getFlight;
import static com.luta.trees.utils.Commons.getFood;
import static com.luta.trees.utils.Commons.getNrCanAutomobileAPi;
import static com.luta.trees.utils.Commons.getQuestionsApi;
import static com.luta.trees.utils.Commons.isFromCanada;
import static com.luta.trees.utils.Commons.isRogersEnable;
import static com.luta.trees.utils.Commons.listAlerts;
import static com.luta.trees.utils.Commons.loginApiCallForOakVilleHydro;
import static com.luta.trees.utils.Commons.newsLetterApi;
import static com.luta.trees.utils.Commons.showSnackbar;
import static com.luta.trees.utils.Commons.store;
import static com.luta.trees.utils.VideoCompressor.compressVideo;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.Html;
import android.util.Log;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.github.hiteshsondhi88.libffmpeg.FFmpeg;
import com.github.hiteshsondhi88.libffmpeg.LoadBinaryResponseHandler;
import com.github.hiteshsondhi88.libffmpeg.exceptions.FFmpegNotSupportedException;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.R;
import com.luta.trees.activities.AnswersScreen;
import com.luta.trees.activities.AskQuestionScreenV2;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.activities.LoginScreen;
import com.luta.trees.activities.ProfileImageScreen;
import com.luta.trees.activities.RBCHomeScreen;
import com.luta.trees.activities.VideoScreen;
import com.luta.trees.activities.WebViewActivity;
import com.luta.trees.api.ApiClient;
import com.luta.trees.interfaces.ApiInterface;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AddChallengesModel;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.AverageEngagementModel;
import com.luta.trees.models.BadgeModel;
import com.luta.trees.models.BlockUserModel;
import com.luta.trees.models.BuyNowModel;
import com.luta.trees.models.ConnectWithHydroModel;
import com.luta.trees.models.DailyEngagementModel;
import com.luta.trees.models.DeviceTokenModel;
import com.luta.trees.models.ElectrificationJourneyAnswerModel;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.InHomeConsultationModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.ListCommentModel;
import com.luta.trees.models.MuteNotificationModel;
import com.luta.trees.models.NrCanAutoMobileAuditModel;
import com.luta.trees.models.OnBoardingPostModel;
import com.luta.trees.models.PostModel;
import com.luta.trees.models.ProofPurchaseModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.RecommendationAnswerModel;
import com.luta.trees.models.RedemEcoChampRequestModel;
import com.luta.trees.models.RedemRequestModel;
import com.luta.trees.models.ReportUserModel;
import com.luta.trees.models.SurveyAnswerModel;
import com.luta.trees.models.TestDriveModel;
import com.luta.trees.models.UserCarModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.VincentricGasEvCostModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.MediaEntity;
import com.luta.trees.utils.MimeType;
import com.luta.trees.utils.ProgressDialog;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BaseActivity extends AppCompatActivity {

    private ProgressDialog progressDialog;
    public static final String MULTIPART_FORM_DATA = "multipart/form-data";
    public int filter = 1;
    //AirConditionAudit

    public void getAirConditionAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            String language = Commons.getSystemLanguage();
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("airconditionaudit", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addAirConditionAudit(Context context, AirConditionAuditModel addAirConditionAudit, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postAirConditionAudit("airconditionaudit", addAirConditionAudit, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAirConditionAuditById(Context context, int airConditionAuditId, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("airconditionaudit/" + airConditionAuditId, authToken, language);
        servicecall(context, call, tag);
    }

    public void updateAirConditionAuditById(Context context, int airConditionAuditId, AirConditionAuditModel airConditionAuditModel, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.putserviceCall("airconditionaudit/" + airConditionAuditId, authToken, airConditionAuditModel, language);
        servicecall(context, call, tag);
    }

    //AutoMobileAudit
    public void getAutomobileAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("automobileaudit", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addAutoMobileAudit(Context context, AutoMobileAuditModel autoMobileAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postAutoMobileAuditAudit("automobileaudit", autoMobileAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAutoMobileAuditById(Context context, int autoMobileAuditId, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("automobileaudit" + autoMobileAuditId, authToken, language);
        servicecall(context, call, tag);
    }

    public void updateAutoMobileAuditById(Context context, int autoMobileAuditId, AutoMobileAuditModel autoMobileAuditModel, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.putserviceCall("automobileaudit/" + autoMobileAuditId, authToken, autoMobileAuditModel, language);
        servicecall(context, call, tag);
    }

    //Car
    public void getElectricalCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("electricalcaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getElectricalCarMake(Context context, int carYear, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("electricalcarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getElectricalCarModel(Context context, String carYear, String carMake, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("electricalcarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getHybridCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("hybridcaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getHybridCarMake(Context context, int carYear, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("hybridcarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getHybridCarModel(Context context, String carYear, String carMake, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("hybridcarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getGasolineCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("gasolinecaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getGasolineCarMake(Context context, int carYear, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("gasolinecarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getGasolineCarModel(Context context, String carYear, String carMake, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("gasolinecarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getAllUserCar(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("usercar", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void listAlert(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("user/listalert", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void listAlertV1(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("user/listalertv1", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void currentcampaign(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("currentcampaign/list", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAllDonationOptions(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("donation/getAllDonationOptions", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void buyNow(Context context, BuyNowModel buyNowModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postServiceCall("donation/buynow", buyNowModel, authToken, language);
            servicecall(context, call, tag);

        }
    }

    public void updateHydro(Context context, ConnectWithHydroModel connectWithHydroModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postServiceCall("UpdateHydroPermission", connectWithHydroModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void enbridgeTokenApi(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClientForEnbridge().create(ApiInterface.class);
            String encodedAuth = Commons.getEncodedAuth(Commons.client_id_enbridge, Commons.client_secret_enbridge);
            Call<JsonElement> call = apiService.getEnbridgeToken("oauth2/default/v1/token", encodedAuth, "client_credentials", "FB=36_40");
            servicecall(context, call, tag);
        }
    }

    public void enbridgeAppInfoApi(Context context, String accessToken, String uriEndPoint, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClientForEnbridge().create(ApiInterface.class);
            Call<ResponseBody> call = apiService.getEnbrideAppInfo(accessToken, uriEndPoint);
            servicecall2(context, call, tag);
        }
    }

    public void buyNowForCarbonNeutral(Context context, BuyNowModel buyNowModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postServiceCall("carbonneutral/buynow", buyNowModel, authToken, language);
            servicecall(context, call, tag);

        }
    }

    public void readallmessages(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/readallmessages", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void readOneMessage(Context context, String notificationId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/readmessage/" + notificationId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void checkPostalCode(Context context, String postalCode, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("getdealersbygeolocation/" + postalCode, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addUserCar(Context context, UserCarModel carModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postUserCar("usercar", carModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateUserCar(Context context, int userCarId, UserCarModel userCarModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.putserviceCall("usercar/" + userCarId, authToken, userCarModel, language);
        servicecall(context, call, tag);
    }

    public void getVincentricUsedCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("vincentricusedcaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getVincentricUsedCarMake(Context context, int carYear, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricusedcarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricUsedCarModel(Context context, String carYear, String carMake, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricusedcarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricNewCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("vincentricnewcaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getVincentricNewCarMake(Context context, int carYear, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricnewcarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricNewCarModel(Context context, String carYear, String carMake, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricnewcarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricEvPhevCarYear(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("vincentricevphevcaryear", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getVincentricEvPhevCarMake(Context context, int carYear, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricevphevcarmake/" + carYear, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricEvPhevCarModel(Context context, String carYear, String carMake, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("vincentricevphevcarmodel/" + carYear + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getVincentricGasEvCost(Context context, VincentricGasEvCostModel vincentricGasEvCostModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postVincentricGasEvCost("vincentricgasevcost", vincentricGasEvCostModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getUserCarSuggestion(Context context, int vc_trimid, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getusercarsuggestion/" + vc_trimid, authToken, language);
        servicecall(context, call, tag);
    }

    public void getCarDetails(Context context, int carYear, int carModel, int carMake, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getcardetail/" + carYear + "/" + carModel + "/" + carMake, authToken, language);
        servicecall(context, call, tag);
    }

    public void getBranches(Context context, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getStatesServiceCall("branch/metabranch", language);
        servicecall(context, call, tag);
    }

    //cityState
    public void getAllStatesOfCanada(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getStatesServiceCall("states", language);
            servicecall(context, call, tag);
        }
    }

    public void getAllCitiesByState(Context context, int stateId, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getStatesServiceCall("cities/" + stateId, language);
            servicecall(context, call, tag);
        }
    }

    //FurnaceAudit
    public void getFurnaceAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("furanceaudit", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addFurnaceAudit(Context context, FurnaceAuditModel furnaceAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postFurnaceAudit("furanceaudit", furnaceAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateFood(Context context, FoodModel furnaceAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postFoodAudit("updatefoodcalculator", furnaceAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addFood(Context context, FoodModel furnaceAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postFoodAudit("userfoodcalculator", furnaceAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getFood(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("userfoodcalculator", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addFlightAudit(Context context, FlightModel furnaceAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postFlightAudit("userflightcalculator", furnaceAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateFlightAudit(Context context, FlightModel furnaceAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postFlightAudit("edituserflightcalculator", furnaceAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getFlightAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("userflightcalculator", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getCarbonFootPrintAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("getloginuserfootprint", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getFurnaceAuditById(Context context, int furanceAuditId, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("furanceaudit/" + furanceAuditId, authToken, language);
        servicecall(context, call, tag);
    }

    public void getTreesList(Context context, String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("user/trees/list", authToken, language);
        servicecall(context, call, tag);
    }

    public void updateFurnaceAuditById(Context context, int furanceAuditId, FurnaceAuditModel furnaceAuditModel,
                                       String tag) {
        String language = Commons.getSystemLanguage();
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.putserviceCall("furanceaudit/" + furanceAuditId, authToken, furnaceAuditModel, language);
        servicecall(context, call, tag);
    }

    public void uploadProofOfPurchase(Context context, String tag, ProofPurchaseModel proofPurchaseModel) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        String language = Commons.getSystemLanguage();
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.postProof("uploadproofofpurchase", proofPurchaseModel, authToken, language);
        servicecall(context, call, tag);
    }

    public void uploadImage(Context context, String tag, MultipartBody.Part part) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        String language = Commons.getSystemLanguage();
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.uploadProof(part, authToken, language);
        servicecall(context, call, tag);
    }

    //inHomeConsultation
    public void getAllInHomeConsultation(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("inhomeconsultation", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addInHomeConsultation(Context context, InHomeConsultationModel inHomeConsultationModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postInHomeConsultation("inhomeconsultation", inHomeConsultationModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getInHomeConsultationById(Context context, int inHomeConsultationId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("inhomeconsultation/" + inHomeConsultationId, authToken, language);
        servicecall(context, call, tag);
    }

    //newsLetter
    public void getNewsLetters(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("newsletter", authToken, language);
            servicecall(context, call, tag);
        }
    }

    //deals
    public void getdeals(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("dealsandoffers/active", authToken, language);
            servicecall(context, call, tag);
        }
    }

    //NrCanAutoMobileAudit
    public void getAllNrCanAutoMobileAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("nrcanautomobileaudit", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addNrCanAutoMobileAudit(Context context, NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postNrCanAutomobileAudit("nrcanautomobileaudit", nrCanAutoMobileAuditModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateNrCanAutoMobileAudit(Context context, int nrCanAutoMobileAuditId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.putserviceCall("nrcanautomobileaudit/" + nrCanAutoMobileAuditId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    //RedemRequest
    public void addRedemRequest(Context context, RedemRequestModel redemRequestModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postRedemRequest("redemrequest", redemRequestModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addEcoChampRedemRequest(Context context, RedemEcoChampRequestModel redemRequestModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postRedemRequest("addRedemRequest", redemRequestModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    //Redemoption
    public void getRedemOption(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("redemoption", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getRedemHistory(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("getAllUserRedemHistory", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getSurveyQuestions(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("surveyquestion/getSurveyQuestion", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getSurveyQuestionsByType(Context context, String type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("surveyquestion/getSurveyQuestionByType?type=" + type, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getQuickTipsByType(Context context, String type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("QuickTips/getQuickTips?type=" + type, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getSolarRecommendation(Context context, String type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postServiceCall("user/getSolarRecommendation?solar_pv=" + type, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getVacationMode(Context context, String mode, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/updatevacationmode?vacationmode_status=" + mode, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getEnergySpike(Context context, String mode, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/updateenergyspikealerts?energy_spike_alerts_status=" + mode, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getRedemOptionById(Context context, int redemOptionId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("redemoption/" + redemOptionId, authToken, language);
        servicecall(context, call, tag);
    }

    //TestDriveBooking
    public void getAllTestDrive(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("testdrivebooking", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addTestDrivebooking(Context context, TestDriveModel testDriveModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postTestDrive("testdrivebooking", testDriveModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAllTestDriveById(Context context, int testDriveBookingId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("testdrivebooking/" + testDriveBookingId, authToken, language);
        servicecall(context, call, tag);
    }

    //UserDailyEngagement
    public void getUserDailyEngagement(Context context, String entryDate, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("userdailyengagement/" + entryDate, authToken, language);
        servicecall(context, call, tag);
    }

    //UserDailyEngagement
    public void getUserDailyEngagementV2(Context context, String entryDate, String tag) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date convertedCurrentDate = sdf.parse(entryDate);
            Date startOfDay = atStartOfDay(convertedCurrentDate);
            Date endOfDay = atEndOfDay(convertedCurrentDate);

            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("userengagementbydate/" + startOfDay.getTime() / 1000 + "/" + endOfDay.getTime() / 1000, authToken, language);
            servicecall(context, call, tag);

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void getMonthlyUserEngagement(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("monthlyuserengagement", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getUserEngagementByMonthAndYear(Context context, String month, String year, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("userengagementbymonthyear/" + month + "/" + year, authToken, language);
        servicecall(context, call, tag);
    }

    public void getUserEngagementOfLastSevenDays(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("lastsevendaysuserengagement", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addUserDailyEngagement(Context context, DailyEngagementModel dailyEngagementModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postDailyEngagement("v1/userdailyengagement", dailyEngagementModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateUserDailyEngagement(Context context, DailyEngagementModel dailyEngagementModel, int userdailyengagementid, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.updateDailyEngagement("userdailyengagement/" + userdailyengagementid, dailyEngagementModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addUserAverageEngagement(Context context, ArrayList<AverageEngagementModel> dailyEngagementModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postDailyEngagement("averagedailytravel", dailyEngagementModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void surveyAnswerSubmission(Context context, ArrayList<SurveyAnswerModel> surveyAnswerModelList, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postSurveyAnswer("surveyquestion/answerv1", surveyAnswerModelList, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void recommendationAnswerSubmission(Context context, RecommendationAnswerModel recommendationAnswerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postRecommendationAnswer("user/getRecommendation", recommendationAnswerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAveragedailytravel(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("averagedailytravel", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void deleteDailyEngagement(Context context, int userDailyEngagementId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteserviceCall("userdailyengagement/" + userDailyEngagementId, authToken, language);
        servicecall(context, call, tag);
    }

    //User
    public void loginApiCall(Context context, String email_address, String password, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/login?email_address=" + email_address + "&password=" + password, language);
            servicecall(context, call, tag);
        }
    }

    public void resendEmail(Context context, String email_address, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/verifyemailaddress?email_address= " + email_address, language);
            servicecall(context, call, tag);
        }
    }

    public void signUpApiCall(Context context, UserModel userModel, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.signUpApiCall("user/signup", userModel, language);
        servicecall(context, call, tag);
    }

    public void signUpNewApiCall(Context context, UserModel userModel, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.signUpApiCall("user/signin", userModel, language);
        servicecall(context, call, tag);
    }

    public void signInNewApiCallRogers(Context context, UserModel userModel, String accessToken, String tag) {
        // accessToken="85f79c7a6879e9a2c211a007668ee43a";
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.signUpApiCall("user/signin", accessToken, userModel, language);
        servicecall(context, call, tag);
    }

    public void signInForOakVilleHydro(Context context, String userName, String password, String client_id, String tag) {
        ApiInterface apiService = ApiClient.getClientForOakVilleHydro().create(ApiInterface.class);
        MultipartBody.Part usernamePart = MultipartBody.Part.createFormData("username", userName);
        MultipartBody.Part passwordPart = MultipartBody.Part.createFormData("password", password);
        MultipartBody.Part clientIdPart = MultipartBody.Part.createFormData("client_id", client_id);
        Call<JsonElement> call = apiService.loginForOakVilleHydro(usernamePart, passwordPart, clientIdPart);
        servicecall(context, call, tag);
    }

    public void forgotPasswordApiCall(Context context, String email_address, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/forgotpassword?email_address=" + email_address, language);
            servicecall(context, call, tag);
        }
    }

    public void updateUser(Context context, UserModel userModel, String tag) {
        if (context != null && !isDestroyed()) {
            String language = Commons.getSystemLanguage();
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.updateUser("user/updateuser", userModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getUserDetailsById(Context context, int userId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("user/profile/" + userId, authToken, language);
        servicecall(context, call, tag);
    }

    public void updateDeviceToken(Context context, DeviceTokenModel deviceTokenModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.serviceCall("user/updatedevicetoken", authToken, deviceTokenModel, language);
        servicecall(context, call, tag);
    }

    public void getAllActivity(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/getallactivity", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getEarning(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/getearnings", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getHighLowDailyEngageAvg(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/gethighlowdailyengavg", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getHighLowGHGEmission(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/gethighlowavgghgemission", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void changePassword(Context context, String old_password, String new_password, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/changepassword?old_password=" +
                    old_password + "&new_password=" + new_password, authToken, language);
            servicecall(context, call, tag);
        }
    }

    //Q&A Question
    public void getAnswer(Context context, int questionid, int answerid, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("answer?questionid=" + questionid + "&answerid=" + answerid, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getAnswerV1(Context context, int questionid, int answerid, int filter, String tag) {
        if (context != null && !isDestroyed()) {
            //0 to 3 (0 for most latest,1 for more like,2 for most discussed
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("v1/answer?questionid=" + questionid + "&answerid=" + answerid + "&filter=" + filter, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getResources(Context context, int filterIncentive, int filter, String tag) {
        if (context != null && !isDestroyed()) {
            //0 to 3 (0 for most latest,1 for more like,2 for most discussed
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("resource/getResource?filter=" + filter + "&filterIncentive=" + filterIncentive, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getResourcesByType(Context context, int filterIncentive, int filter, int type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("resource/getResourceByType?type=" + type + "&filter=" + filter + "&filterIncentive=" + filterIncentive, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getListComments(Context context, String fk_post_id, String comment_type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("listcomment?fk_post_id=" + fk_post_id + "&comment_type=" + comment_type, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getListCommentsReplay(Context context, String fk_comment_id, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("listcommentreplies?fk_comment_id=" + fk_comment_id, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void privateUser(Context context, String is_private, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/updateuserprivacy?is_private=" + is_private, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void listfollowing(Context context, int followUserId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/follower/listfollowing?userId=" + followUserId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void listFollowers(Context context, int followUserId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/follower/listfollower?userId=" + followUserId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchusersuggestion(Context context, String searchterm, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/searchusersuggestion?searchterm=" + searchterm, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchuserfollow(Context context, String searchterm, String type, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/searchuserfollow?searchterm=" + searchterm + "&type=" + type, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void followUser(Context context, int followUserId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("user/follower/addfollow?followUserId=" + followUserId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void deleteFollowing(Context context, int followingId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.deleteServiceCall("user/follower/unfollow/" + followingId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void exitGroup(Context context, int groupId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("removegroupmemberlogin/" + groupId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void deleteGroup(Context context, int groupId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.deleteServiceCall("deletegroup/" + groupId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updategroup(Context context, GroupModel groupModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.putserviceCall("updategroup/" + groupModel.id, authToken, groupModel, language);
            servicecall(context, call, tag);
        }
    }

    public void postAnswer(Context context, AnswerModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postAnswer("answer", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void postAnswerV1(Context context, AnswerModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postAnswer("v1/answer", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void postComments(Context context, ListCommentModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postAnswer("addcomment", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void postReplayComments(Context context, ListCommentModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postAnswer("addcommentreplies", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void blockUser(Context context, BlockUserModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.blockUser("block/user", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void flagPost(Context context, FlagPostModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.flagPost("post/flag", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void reportpost(Context context, ReportUserModel answerModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postAnswer("user/reportpost", answerModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void updateAnswer(Context context, int answerId, AnswerModel answerModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.putAnswer("answer/" + answerId, authToken, answerModel, language);
        servicecall(context, call, tag);
    }

    public void updateComment(Context context, String answerId, ListCommentModel answerModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.putAnswer("updatecomment/" + answerId, authToken, answerModel, language);
        servicecall(context, call, tag);
    }

    public void updateCommentReply(Context context, String answerId, ListCommentModel answerModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.putAnswer("comment/updatecommentreplies/" + answerId, authToken, answerModel, language);
        servicecall(context, call, tag);
    }

    public void getUserMuteNotifications(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("notification/user/mute", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void postUserMuteNotification(Context context, MuteNotificationModel muteNotificationModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postMuteNotification("notification/user/mute", muteNotificationModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void likeQuestionAnswer(Context context, LikeModel likeModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.putserviceCall("like", authToken, likeModel, language);
            tag = "likeunlike";
            servicecall(context, call, tag);
        }
    }

    public void getQuestion(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call;
            if (authToken == null || authToken.equalsIgnoreCase("")) {
                call = apiService.getStatesServiceCall("question?filter=" + filter, language);
            } else {
                call = apiService.getserviceCall("question?filter=" + filter, authToken, language);
            }

            servicecall(context, call, tag);
        }
    }

    public void postUserBadges(Context context, BadgeModel badgeModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postBagde("user/badges", badgeModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void postEnbridgeCode(Context context, ConnectWithHydroModel connectWithHydroModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.postEnbridgeCode("UpdateEnbridgeCode", connectWithHydroModel, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getUserBadges(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/badges", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getUserBadges(Context context, int fk_user_id, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/v1/badges?fk_user_id=" + fk_user_id, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getQuestionByUser(Context context, int userId, int filter, int page, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("v1/questionsbyuser?userid=" + userId + "&filter=" + filter + "&page=" + page +
                    "&recordsperpage=" + Commons.pageRecordSize, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getOtherUser(Context context, int userId, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/profile/" + userId, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getpostsbyhashtag(Context context, String hashtag, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getStatesServiceCall("hashtag/getpostsbyhashtag?hashtag=" + hashtag, language);
            servicecall(context, call, tag);
        }
    }

    public void gettrendinghashtag(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getStatesServiceCall("hashtag/trendinghashtag?days=30", language);
            servicecall(context, call, tag);
        }
    }

    public void usersuggestion(Context context, int page, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/usersuggestion?page=" + page + "&recordsperpage=" + Commons.pageRecordSize, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getQuestionV1(Context context, int page, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call;
            if (authToken == null || authToken.equalsIgnoreCase("")) {
                call = apiService.getStatesServiceCall("v1/questions?filter=" + filter + "&page=" + page + "&recordsperpage=" + Commons.pageRecordSize, language);
            } else {
                call = apiService.getserviceCall("v1/questions?filter=" + filter + "&page=" + page + "&recordsperpage=" + Commons.pageRecordSize, authToken, language);
            }

            servicecall(context, call, tag);
        }
    }

    public void getMainFeed(Context context, int page, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call;
            if (authToken == null || authToken.equalsIgnoreCase("")) {
                call = apiService.getStatesServiceCall("getMainFeed" + "?page=" + page + "&recordsperpage=" + Commons.pageRecordSize, language);
            } else {
                call = apiService.getserviceCall("getMainFeed" + "?page=" + page + "&recordsperpage=" + Commons.pageRecordSize, authToken, language);
            }

            servicecall(context, call, tag);
        }
    }

    public void getQuestionById(Context context, int questionid, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("question/questionbyid?questionid=" + questionid, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void addQuestion(Context context, QuestionModel questionModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("question", authToken, questionModel, language);
            servicecall(context, call, tag);
        }
    }

    public void addChallenges(Context context, AddChallengesModel addChallengesModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("addUserChallengeEntry", authToken, addChallengesModel, language);
            servicecall(context, call, tag);
        }
    }

    public void addQuestionV1(Context context, QuestionModel questionModel, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.serviceCall("v1/question", authToken, questionModel, language);
            servicecall(context, call, tag);
        }
    }

    public void searchQuestion(Context context, String searchterm, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("question/searchquestion?searchterm=" + searchterm, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchQuestionV1(Context context, String searchterm, int page, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("v1/questions/searchquestion?searchterm=" + searchterm + "&page=" + page + "&recordsperpage=" + Commons.pageRecordSize, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchLeaderBoard(Context context, String searchterm, int leaderboardtype, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("searchuserleaderboardrank?searchterm=" + searchterm + "&leaderboardtype=" + leaderboardtype, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchCommunityLeaderBoard(Context context, String searchterm, int leaderboardtype, int fk_group_id, String tag) {
        if (context != null && !isDestroyed()) {

            if (leaderboardtype == 2) {
                leaderboardtype = 0;
            } else {
                leaderboardtype = 1;
            }

            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/searchusercommunityrank?searchterm=" + searchterm + "&page=1&recordsperpage=100&leaderboardtype=" + leaderboardtype + "&fk_group_id=" + fk_group_id, authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void searchbranchcommunityrank(Context context, String searchterm, String tag) {
        if (context != null && !isDestroyed()) {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            String language = Commons.getSystemLanguage();
            Call<JsonElement> call = apiService.getserviceCall("user/searchbranchcommunityrank?searchterm=" + searchterm + "&page=1&recordsperpage=100", authToken, language);
            servicecall(context, call, tag);
        }
    }

    public void getCommunityUserleaderboardrank(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("usercommunityleaderboardrank", authToken, language);
        servicecall(context, call, tag);
    }

    public void getContestCount(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getContestCount", authToken, language);
        servicecall(context, call, tag);
    }

    public void getUserRecommendation(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.postServiceCall("user/getUserRecommendation", authToken, language);
        servicecall(context, call, tag);
    }

    public void getContestLeaderboard(Context context, int contestId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getContestLeaderboard/" + contestId, authToken, language);
        servicecall(context, call, tag);
    }

    public void getUserContestLeaderboardRank(Context context, int contestId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getUserContestLeaderboardRank/" + contestId, authToken, language);
        servicecall(context, call, tag);
    }

    public void getIndividuals(Context context, int page, int fk_group_id, int filter, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("user/individualusercommunityrank?recordsperpage=" + Commons.pageRecordSize + "&page=" + page + "&fk_group_id=" + fk_group_id
                + "&filter=" + filter, authToken, language);
        servicecall(context, call, tag);
    }

    public void getBranchesLeaderboard(Context context, int page, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("user/branchcommunityrank?recordsperpage=" + Commons.pageRecordSize + "&page=" + page, authToken, language);
        servicecall(context, call, tag);
    }

    public void getEveryone(Context context, int page, int fk_group_id, int filter, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("user/allusercommunityrank?recordsperpage=" + Commons.pageRecordSize + "&page=" + page + "&fk_group_id=" + fk_group_id
                + "&filter=" + filter, authToken, language);
        servicecall(context, call, tag);
    }

    public void updateQuestion(Context context, int questionId, QuestionModel questionModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.putQuestion("v1/question/" + questionId, authToken, questionModel, language);
        servicecall(context, call, tag);
    }

    public void deleteQuestion(Context context, int questionId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteServiceCall("question/" + questionId, authToken, language);
        servicecall(context, call, tag);
    }

    public void deleteAnswer(Context context, int answerId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteServiceCall("answer/" + answerId, authToken, language);
        servicecall(context, call, tag);
    }

    public void deleteComment(Context context, String answerId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteServiceCall("deletecomment/" + answerId, authToken, language);
        servicecall(context, call, tag);
    }

    public void deleteCommentReplay(Context context, String answerId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteServiceCall("comment/deletecommentreplies/" + answerId, authToken, language);
        servicecall(context, call, tag);
    }

    public void deleteUser(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.deleteServiceCall("user/deleteuser", authToken, language);
        servicecall(context, call, tag);
    }

    public void getalltimeleaderboard(Context context, int filter, int page, int fk_group_id, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getalltimeleaderboard?filter=" + filter + "&recordsperpage=" + Commons.pageRecordSize + "&page=" + page
                + "&fk_group_id=" + fk_group_id, authToken, language);
        servicecall(context, call, tag);
    }

    public void getmonthlyleaderboard(Context context, int filter, int page, int fk_group_id, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getmonthlyleaderboard?filter=" + filter + "&recordsperpage=" + Commons.pageRecordSize + "&page=" + page
                + "&fk_group_id=" + fk_group_id, authToken, language);
        servicecall(context, call, tag);
    }

    public void getweeklyleaderboard(Context context, int filter, int page, int fk_group_id, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getweeklyleaderboard?filter=" + filter + "&recordsperpage=" + Commons.pageRecordSize + "&page=" + page
                + "&fk_group_id=" + fk_group_id, authToken, language);
        servicecall(context, call, tag);
    }

    public void getUserleaderboardrank(Context context, int leaderboardtype, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("userleaderboardrank?leaderboardtype=" + leaderboardtype, authToken, language);
        servicecall(context, call, tag);
    }

    public void getsustainbilityledger(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("sustainbilityledger/getsustainbilityledger", authToken, language);
        servicecall(context, call, tag);
    }

    public void getyeartodateconsumption(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getyeartodateconsumption", authToken, language);
        servicecall(context, call, tag);
    }

    public void userFoodCalculator(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("userfoodcalculator", authToken, language);
        servicecall(context, call, tag);
    }

    public void updateDailyFoodConsumption(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("updatedailyfoodconsumption", authToken, language);
        servicecall(context, call, tag);
    }

    public void sharePoints(Context context, int userId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();

        Call<JsonElement> call = apiService.serviceCall("user/setupuserpoint?pointtype=0&operation=0&userid=" + userId, authToken, language);
        servicecall(context, call, tag);
    }

    public void listgroup(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("listgroup", authToken, language);
        servicecall(context, call, tag);
    }

    public void creategroup(Context context, GroupModel groupModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.postGroup("creategroup", groupModel, authToken, language);
        servicecall(context, call, tag);
    }

    public void searchAirport(Context context, String searchTerm, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("searchairport?searchterm=" + searchTerm, authToken, language);
        servicecall(context, call, tag);
    }

    public void getdistancebetweenairport(Context context, int firstairportid, int secondairportid, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getdistancebetweenairport?firstairportid=" + firstairportid + "&secondairportid=" + secondairportid, authToken, language);
        servicecall(context, call, tag);
    }

    public void getActiveContest(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getActiveContest?filter=1", authToken, language);
        servicecall(context, call, tag);
    }

    public void getPastContest(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getPastContest?filter=1", authToken, language);
        servicecall(context, call, tag);
    }

    public void getFutureContest(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getFutureContest?filter=1", authToken, language);
        servicecall(context, call, tag);
    }

    public void getActiveChallenge(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("challenge/getActiveChallenge", authToken, language);
        servicecall(context, call, tag);
    }

    public void getPastChallenge(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("challenge/getPastChallenge", authToken, language);
        servicecall(context, call, tag);
    }

    public void getFutureChallenge(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("challenge/getFutureChallenge", authToken, language);
        servicecall(context, call, tag);
    }

    public void getElectrificationJourney(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getElectrificationJourney", authToken, language);
        servicecall(context, call, tag);
    }

    public void getElectrificationJourneyScore(Context context, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getElectrificationJourneyScore", authToken, language);
        servicecall(context, call, tag);
    }

    public void getContestQuestion(Context context, int contestId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("contest/getContestQuestion?contestId=" + contestId, authToken, language);
        servicecall(context, call, tag);
    }

    public void getParticipants(Context context, int challengeId, int filter, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("challenge/getparticipantslist?fk_challenge_id=" + challengeId + "&filter=" + filter, authToken, language);
        servicecall(context, call, tag);
    }

    public void getOnBoardingQuestion(Context context, int contestId, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.getserviceCall("getOnboardingQuestionList?fk_onboarding_question_group=" + contestId, authToken, language);
        servicecall(context, call, tag);
    }

    public void postConstestAnswer(Context context, PostModel postModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.postAnswer("contest/postAnswer", postModel, authToken, language);
        servicecall(context, call, tag);
    }

    public void postElectrificationJourneyAnswer(Context context, ElectrificationJourneyAnswerModel electrificationJourneyAnswerModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.postAnswer("addUserElectrificationJourneyAnswer", electrificationJourneyAnswerModel, authToken, language);
        servicecall(context, call, tag);
    }

    public void postBoardingAnswer(Context context, OnBoardingPostModel onBoardingPostModel, String tag) {
        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        String language = Commons.getSystemLanguage();
        Call<JsonElement> call = apiService.postAnswer("addUserOnboardingQuestionAnswer", onBoardingPostModel, authToken, language);
        servicecall(context, call, tag);
    }

    private void servicecall(final Context context, Call<JsonElement> call, final String tag) {

        if (!isInternetAvailable(context)) {
            if (!isDestroyed()) {
                showMessage(NoInternetConnection);
                return;
            }
        }

        if (!tag.equalsIgnoreCase(newsLetterApi) && !tag.equalsIgnoreCase(airGetApi) &&
                !tag.equalsIgnoreCase(listAlerts) &&
                !tag.equalsIgnoreCase(furanceGetApi) &&
                !tag.equalsIgnoreCase(automobileGetApi) &&
                !tag.equalsIgnoreCase(UsergetApi) &&
                !tag.equalsIgnoreCase(GetDailyChallenge) &&
                !tag.equalsIgnoreCase(Get7DaysChallenge) &&
                !tag.equalsIgnoreCase(getNrCanAutomobileAPi) &&
                !tag.equalsIgnoreCase(getQuestionsApi) &&
                !tag.equalsIgnoreCase(getFlight) &&
                !tag.equalsIgnoreCase(getFood) &&
                !tag.equalsIgnoreCase(getCarbonFootPrint) &&
                !tag.equalsIgnoreCase(getCarbonFootPrintNoProgress) &&
                !tag.equalsIgnoreCase("likeunlike") &&
                !tag.equalsIgnoreCase("hashTagsList") &&
                !tag.equalsIgnoreCase("getsearchUsers") &&
                !tag.equalsIgnoreCase("badgeModel") &&
                !tag.startsWith("imageuploadNew") &&
                !tag.startsWith("iimageuploadNew") &&
                !tag.startsWith("yearTodate") &&
                !tag.startsWith("usersuggestion") &&
                !tag.startsWith("accesstoken") &&
                !tag.startsWith("yearTodateRefresh") &&
                !tag.startsWith("getAveragedailytravel") &&
                !tag.startsWith("getFollowers") &&
                !tag.startsWith("searchAirportTo") &&
                !tag.startsWith("searchAirportFrom") &&
                !tag.startsWith("getFollowersSearch") &&
                !tag.startsWith("getFollowingSearch") &&
                !tag.startsWith("activeContest") &&
                !tag.startsWith("pastContest") &&
                !tag.startsWith("futureContest") &&
                !tag.startsWith("getActiveChallenge") &&
                !tag.startsWith("getPastChallenge") &&
                !tag.startsWith("getFutureChallenge") &&
                !tag.startsWith("searchUsers") &&
                !tag.startsWith("searchUsersCommunity") &&
                !tag.equalsIgnoreCase("searchQuestion")) {
            progressDialog = ProgressDialog.show(context);
        }

        call.enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> jsonElement) {
                if (!((AppCompatActivity) context).isDestroyed()) {
                    if (!tag.equalsIgnoreCase(listAlerts) &&
                            !tag.equalsIgnoreCase(newsLetterApi) &&
                            !tag.equalsIgnoreCase(airGetApi) &&
                            !tag.equalsIgnoreCase(furanceGetApi) &&
                            !tag.equalsIgnoreCase(automobileGetApi) &&
                            !tag.equalsIgnoreCase(UsergetApi) &&
                            !tag.equalsIgnoreCase(GetDailyChallenge) &&
                            !tag.equalsIgnoreCase(Get7DaysChallenge) &&
                            !tag.equalsIgnoreCase(getFlight) &&
                            !tag.equalsIgnoreCase(getFood) &&
                            !tag.equalsIgnoreCase(getCarbonFootPrint) &&
                            !tag.equalsIgnoreCase(getCarbonFootPrintNoProgress) &&
                            !tag.equalsIgnoreCase(getQuestionsApi) &&
                            !tag.equalsIgnoreCase("getsearchUsers") &&
                            !tag.equalsIgnoreCase("getFollowers") &&
                            !tag.equalsIgnoreCase("likeunlike") &&
                            !tag.equalsIgnoreCase("yearTodate") &&
                            !tag.equalsIgnoreCase("getAveragedailytravel") &&
                            !tag.equalsIgnoreCase("hashTagsList") &&
                            !tag.equalsIgnoreCase("accesstoken") &&
                            !tag.equalsIgnoreCase("badgeModel") &&
                            !tag.startsWith("imageuploadNew") &&
                            !tag.startsWith("iimageuploadNew") &&
                            !tag.startsWith("usersuggestion") &&
                            !tag.startsWith("yearTodateRefresh") &&
                            !tag.startsWith("searchAirportTo") &&
                            !tag.startsWith("searchAirportFrom") &&
                            !tag.startsWith("getFollowersSearch") &&
                            !tag.startsWith("getFollowingSearch") &&
                            !tag.startsWith("activeContest") &&
                            !tag.startsWith("pastContest") &&
                            !tag.startsWith("futureContest") &&
                            !tag.startsWith("getActiveChallenge") &&
                            !tag.startsWith("getPastChallenge") &&
                            !tag.startsWith("getFutureChallenge") &&
                            !tag.startsWith("searchUsersCommunity") &&
                            !tag.startsWith("searchUsers") &&
                            !tag.equalsIgnoreCase("searchQuestion") &&
                            !tag.equalsIgnoreCase(getNrCanAutomobileAPi)) {
                        dismissDialog(context);
                    }

                    if (jsonElement.isSuccessful()) {
                        if (!tag.equalsIgnoreCase("accesstoken") && !tag.equalsIgnoreCase("badgeModel")) {
                            ResponseInterface responseInterface = (ResponseInterface) context;
                            responseInterface.success(jsonElement.body(), tag);
                        }
                        Log.e("errorCheck", "success: " + jsonElement.body() + "url" + jsonElement.raw());
                    } else {
                        if (context != null && !((Activity) context).isDestroyed() && context instanceof RBCHomeScreen) {
                            ((RBCHomeScreen) context).counter();
                        }

                        try {
                            if (jsonElement.errorBody() != null) {
                                JSONObject jObjError = new JSONObject(jsonElement.errorBody().string());
                                if (jObjError != null) {
                                    if (tag.equals(loginApiCallForOakVilleHydro)) {
                                        if (jObjError.has("message")) {
                                            String message = jObjError.getString("message");
                                            if (message != null) {
                                                if (message.contains("registration.confirmation.pending")) {
                                                    showSnackbar(context, "The activation of this account is still pending, please check your email for activation link.", false);
                                                } else if (message.contains("username.notfound")) {
                                                    showSnackbar(context, "Invalid email or password.", false);
                                                } else {
                                                    showSnackbar(context, message, false);
                                                }

                                            }
                                        } else if (jObjError.has("error_description")) {
                                            String errorDescription = jObjError.getString("error_description");
                                            if (errorDescription != null) {
                                                if (errorDescription.contains("registration.confirmation.pending")) {
                                                    showSnackbar(context, "The activation of this account is still pending, please check your email for activation link.", false);
                                                } else if (errorDescription.contains("username.notfound")) {
                                                    showSnackbar(context, "Invalid email or password.", false);
                                                } else {
                                                    showSnackbar(context, errorDescription, false);
                                                }

                                            }
                                        } else if (jObjError.has("error")) {
                                            String error = jObjError.getString("error");

                                            showSnackbar(context, error, false);
                                        } else {
                                            Log.e("API Response", "Unknown error");
                                        }

                                    } else {
                                        String message = jObjError.getString("msg");
                                        if (message != null) {
                                            if (message.startsWith("Sorry! no dealer")) {
                                                showSnackbar(context, context.getString(R.string.provide_valid_postal), false);
                                            } else {
                                                showSnackbar(context, message, false);
                                            }
                                        }
                                    }

                                }
                            }
                        } catch (JSONException | IOException e) {
                            e.printStackTrace();
                            Log.e("errorCheck", "onFailure: " + e.getMessage() + "json: " + jsonElement.body() + "url" + jsonElement.raw());
                        }
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                if (!((AppCompatActivity) context).isDestroyed()) {
                    dismissDialog(context);
                    Log.e("errorCheck", "onFailure: " + t.getMessage() + " call " + call.toString());
                }
            }
        });
    }

    private void servicecall2(final Context context, Call<ResponseBody> call, final String tag) {
        if (!isInternetAvailable(context)) {
            if (!isDestroyed()) {
                showMessage(NoInternetConnection);
                return;
            }
        }
        progressDialog = ProgressDialog.show(context);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                dismissDialog(context);

                if (response.isSuccessful() && response.body() != null) {
                    try {
                        String responseBodyString = response.body().string();
                        if (responseBodyString != null && !responseBodyString.isEmpty()) {
                            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                            DocumentBuilder builder = factory.newDocumentBuilder();
                            InputSource is = new InputSource(new StringReader(responseBodyString));
                            Document doc = builder.parse(is);

                            // Extract values from XML
                            String clientId = doc.getElementsByTagName("espi:client_id").item(0).getTextContent();
                            String responseType = doc.getElementsByTagName("espi:response_types").item(0).getTextContent();
                            String scope = doc.getElementsByTagName("espi:scope").item(0).getTextContent(); // First scope only
                            String redirectUri = doc.getElementsByTagName("espi:redirect_uri").item(0).getTextContent();

                            // Create URL
                            String state = "X";  // Static value as per your note
                            String url = "https://myaccount.enbridgegas.com/green-button/sign-in" +
                                    "?client_id=" + clientId +
                                    "&response_type=" + responseType +
                                    "&scope=" + scope +
                                    "&redirect_uri=" + redirectUri +
                                    "&state=" + state;

                            Intent intent = new Intent(BaseActivity.this, WebViewActivity.class);
                            intent.putExtra("webview", 9);
                            intent.putExtra("hydro_customer_id", ((RBCHomeScreen) context).userModel.hydro_customer_id);
                            intent.putExtra("url", url);
                            startActivityForResult(intent, 115);

                            ResponseInterface responseInterface = (ResponseInterface) context;
                            responseInterface.success(new JsonElement() {
                                @Override
                                public JsonElement deepCopy() {
                                    return null;
                                }
                            }, tag);

                            Log.e("getUrl", "onResponse: " + url);
                        }

                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (ParserConfigurationException e) {
                        throw new RuntimeException(e);
                    } catch (SAXException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    Log.d("XML_RESPONSE", "Response Error: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("XML_RESPONSE", "Request Failed", t);
                if (!((AppCompatActivity) context).isDestroyed()) {
                    dismissDialog(context);
                    Log.e("errorCheck", "onFailure: " + t.getMessage() + " call " + call.toString());
                }
            }
        });
    }

    public void dismissDialog(Context context) {
        if (context != null && !((Activity) context).isDestroyed() &&
                progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private static boolean isNetworkConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            return cm.getActiveNetworkInfo() != null;
        }
        return false;
    }

    public static boolean isInternetAvailable(Context context) {
        try {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            if (isNetworkConnected(context)) {
                InetAddress ipAddr = InetAddress.getByName("google.com");
                return !ipAddr.toString().equals("");
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    public String getStringFromEditText(EditText editText) {
        return editText.getText().toString().trim();
    }

    public void parseLoginSignup(Context context, JsonElement jsonElement, boolean isLogin) {
        if (jsonElement == null || !(jsonElement instanceof JsonObject)) {
            if (isLogin) {
                showMessage("Username and password do not match");
            } else {
                showMessage("Something went wrong");
            }
            return;
        }
        String authToken = Commons.getJsonString(jsonElement.getAsJsonObject(), "authenticationToken");

        if (authToken == null || authToken.equalsIgnoreCase("")) {
            if (isLogin) {
                showMessage("Username and password do not match");
            } else {
                showMessage("Something went wrong");
            }
            return;
        }

        UserModel userModel = UserModel.getUserModel(jsonElement.getAsJsonObject().get("user").getAsJsonObject());
        if (isLogin && (userModel.is_verified.equalsIgnoreCase("") || userModel.is_verified.equalsIgnoreCase("0"))) {
            showLoginVerificationDialog(context, userModel.email_address);
            return;
        }

        if (!isLogin) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(getString(R.string.signup_verify))
                    .setCancelable(false)
                    .setPositiveButton(this.getResources().getString(R.string.str_okay), (dialog, id) -> {
                        dialog.dismiss();
                        setResult(RESULT_OK);

                        Intent intent = new Intent(this, LoginScreen.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    });
            AlertDialog alert = builder.create();
            alert.show();
            return;
        }

        LutaPreferences.getInstance().getEditor().putString(Commons.authToken, authToken).apply();
        if (!Commons.isEcoShiftEnable()) {
            LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.username).apply();
            LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
            LutaPreferences.getInstance().getEditor().putString(Commons.email, userModel.email_address).apply();
        }

        LutaPreferences.getInstance().getEditor().putInt(Commons.userId, userModel.id).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, userModel.air_mile_collector_number).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.profilepic, userModel.profile_image).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.province, userModel.province_territory_livein).apply();

        if (userModel.province_territory_livein.contains("live in Canada")) {
            Commons.setBoolean(isFromCanada, false);
        } else {
            Commons.setBoolean(isFromCanada, true);
        }

        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(this, token -> {
            DeviceTokenModel deviceTokenModel = new DeviceTokenModel(0, userModel.id,
                    authToken, "", "0", token, "1");
            updateDeviceToken(this, deviceTokenModel, "accesstoken");


            if (userModel.isUserCompletedOnBoardingQuestions == 0) {
                /*if (BuildConfig.FLAVOR.equals("Rogers")) {
                    Intent intent = new Intent(this, VideoScreen.class);
                    intent.putExtra("url", demoVideoUrl);
                    intent.putExtra("isFromOnBoarding", true);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();

                } else {*/
                Intent intent = new Intent(this, ProfileImageScreen.class);
                intent.putExtra("userModel", userModel);
                intent.putExtra("isSignup", true);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                //}

            } else {
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.userInfoAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.acAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.dailyGhgAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.flightAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.foodAdded, true).apply();
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingQuestionComplete, true).apply();

                boolean isOnBoardingVideoComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingVideoComplete, false);
                if (!isOnBoardingVideoComplete) {
                    if (Commons.isEcoShiftEnable()) {
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("isFromOnBoarding", true);
                        intent.putExtra("url", demoVideoUrlForEcoShift);
                        startActivity(intent);
                        finishAffinity();
                        return;
                    } else {
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("isFromOnBoarding", true);
                        intent.putExtra("url", demoVideoUrl);
                        startActivity(intent);
                        finish();
                        return;
                    }

                }

                Intent intent = new Intent(this, RBCHomeScreen.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    @NonNull
    public static MultipartBody.Part prepareFilePart(String fileUri) {
        File file = new File(fileUri);
        RequestBody requestFile = RequestBody.create(MediaType.parse(MULTIPART_FORM_DATA), file);
        return MultipartBody.Part.createFormData("fileMedia", file.getName(), requestFile);
    }

    public boolean callWhenNotLoggedin(JsonElement jsonElement) {
        if (jsonElement == null || !(jsonElement instanceof JsonObject)) {
            showMessage("Something went wrong");
            return false;
        }
        String authToken = Commons.getJsonString(jsonElement.getAsJsonObject(), "authenticationToken");

        if (authToken == null || authToken.equalsIgnoreCase("")) {
            showMessage("Something went wrong");
            return false;
        }

        UserModel userModel = UserModel.getUserModel(jsonElement.getAsJsonObject().get("user").getAsJsonObject());

        LutaPreferences.getInstance().getEditor().putString(Commons.authToken, authToken).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.username).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.fullName, userModel.full_name).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.email, userModel.email_address).apply();
        LutaPreferences.getInstance().getEditor().putInt(Commons.userId, userModel.id).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, userModel.air_mile_collector_number).apply();
        LutaPreferences.getInstance().getEditor().putString(Commons.province, userModel.province).apply();
        return true;
    }

    public void createDynamicLink(int questionId, int answerId, int subAnswerId, String title, String description, int questionUserId) {

        int fkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        ProgressDialog progressDialog = ProgressDialog.show(this);
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://www.rogers.com/app?questionId=" + questionId + "&answerId=" + answerId + "&subAnswerId=" + subAnswerId + "&fkUserId=" + fkUserId))
                .setDomainUriPrefix(this.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setTitle(title)
                                .setDescription(description)
                                //  .setImageUrl(Uri.parse(Commons.getSystemLanguage().equalsIgnoreCase("fr") ? dynamicLinkShareImageUrlFrench : dynamicLinkShareImageUrl))
                                .setImageUrl(Uri.parse(this.getResources().getString(R.string.str_dynamic_link_share_img)))
                                .build())
                .setNavigationInfoParameters(new DynamicLink.NavigationInfoParameters.Builder().setForcedRedirectEnabled(false).build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {

                        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                        BadgeModel badgeModel = new BadgeModel(0, userId, "Social Butterfly", "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/16818941624_en.png", "3");
                        postUserBadges(this, badgeModel, "badgeModel");

                        sharePoints(this, questionUserId, "accesstoken");
                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name_app));
                        shareIntent.putExtra(Intent.EXTRA_TEXT, title + "\n" + task.getResult().getShortLink().toString() + Html.fromHtml("<br>&nbsp;"));
                        startActivity(Intent.createChooser(shareIntent, getString(R.string.invite)));
                    }
                });
    }

    public void createDynamicLinkCertificates(String pdfUrl) {
        String title = "";
        if (isRogersEnable()) {
            title = getString(R.string.dynamic_link_planted_trees_rogers);
        } else {
            title = getString(R.string.dynamic_link_planted_trees);
        }
        //String description = "";

        int fkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        ProgressDialog progressDialog = ProgressDialog.show(this);
        String finalTitle = title;
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://www.rogers.com/app?&certificate_url=" + pdfUrl))
                .setDomainUriPrefix(this.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setTitle(title)
                                //.setDescription(description)
                                .setImageUrl(Uri.parse(pdfUrl))
                                .build())
                .setNavigationInfoParameters(new DynamicLink.NavigationInfoParameters.Builder().setForcedRedirectEnabled(false).build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {
                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name_app));
                        shareIntent.putExtra(Intent.EXTRA_TEXT, finalTitle + "\n" + task.getResult().getShortLink().toString() + Html.fromHtml("<br>&nbsp;"));
                        startActivity(Intent.createChooser(shareIntent, getString(R.string.invite)));
                    }
                });
    }

    public enum CategoryType {
        Heating(0),
        Daily(1),
        Sustainable(2),
        Single(3),
        Food(4),
        Travel(5),
        Water(6),
        Other(7),
        Renewable(8);

        public int value;

        CategoryType(int value) {
            this.value = value;
        }
    }


    public void finalVideoCompression(final String input, final String output, Context context) {
        uploadVideo(input, context);

        /*final File compressFile;
        try {
            String fileName = "." + Calendar.getInstance().getTimeInMillis();
            File dir;
            String dirPath;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                dirPath = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/Fanmods";
                dir = new File(dirPath);
            } else {
                dirPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Eco";
                dir = new File(dirPath);
            }
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File compressCachePath = new File(dirPath, fileName);
            compressCachePath.mkdir();
            compressFile = File.createTempFile("compress", ".mp4", compressCachePath);
        } catch (IOException e) {
            Toast.makeText(this, "Failed to create temporary file.", Toast.LENGTH_LONG).show();
            return;
        }
        try {
            boolean isVideoCompressed = compressVideo(input, compressFile.getAbsolutePath());
            if (isVideoCompressed) {
                uploadVideo(compressFile.getAbsolutePath(), context);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/
        /* VideoCompressor.Listener listener = new VideoCompressor.Listener() {
            @Override
            public void onTranscodeProgress(double progress) {
                Log.d("Compression Progress", String.valueOf(progress));
            }

            @Override
            public void onTranscodeCompleted() {
                String compressPath = compressFile.getAbsolutePath();
                uploadVideo(compressPath, context);
            }

            @Override
            public void onTranscodeCanceled() {

            }

            @Override
            public void onTranscodeFailed(Exception exception) {
                Log.e("Compression error", exception.getMessage());
                new Handler().postDelayed(() -> uploadVideo(input, context), 3000);
            }
        };
        try {

            MediaEntity mediaEntity = new MediaEntity(input, 0, MimeType.ofVideo(), MimeTypeMap.getFileExtensionFromUrl(input));
            VideoCompressor.with().asyncTranscodeVideo(mediaEntity.getLocalPath(), compressFile.getAbsolutePath(),
                    MediaFormatStrategyPresets.createExportPreset960x540Strategy(), listener);
        } catch (IOException e) {
            e.printStackTrace();
        }*/
    }

    public void loadFFmpeg() {
        FFmpeg ffmpeg = FFmpeg.getInstance(this);
        try {
            ffmpeg.loadBinary(new LoadBinaryResponseHandler() {

                @Override
                public void onStart() {
                }

                @Override
                public void onFailure() {

                }

                @Override
                public void onSuccess() {

                }

                @Override
                public void onFinish() {

                }
            });
        } catch (FFmpegNotSupportedException e) {
            e.printStackTrace();
        }
    }

    public void uploadVideo(String videoPath, Context context) {
        File file = new File(videoPath);
        long fileSizeInBytes = file.length();
        long fileSizeInKB = fileSizeInBytes / 1024;
        long fileSizeInMB = fileSizeInKB / 1024;
        if (fileSizeInMB > 25) {
            if (context instanceof AskQuestionScreenV2) {
                ((AskQuestionScreenV2) context).dismissProgressDialog();
            } else if (context instanceof AnswersScreen) {
                ((AnswersScreen) context).dismissProgressDialog();
            } else if (context instanceof ChallengesDetailsScreen) {
                ((ChallengesDetailsScreen) context).dismissProgressDialog();
            }

            Toast.makeText(this, "File size is larger. Maximum size to. upload a file is 25 MB.", Toast.LENGTH_SHORT).show();
            return;
        }

        Bitmap bitmap = ThumbnailUtils.createVideoThumbnail(videoPath, MediaStore.Video.Thumbnails.MINI_KIND);
        String videoImage = store(bitmap, "." + Calendar.getInstance().getTimeInMillis() + ".png");

        if (context instanceof AskQuestionScreenV2) {
            ((AskQuestionScreenV2) context).videoSet(videoImage, videoPath);
        } else if (context instanceof AnswersScreen) {
            ((AnswersScreen) context).videoSet(videoImage, videoPath);
        } else if (context instanceof ChallengesDetailsScreen) {
            ((ChallengesDetailsScreen) context).videoSet(videoImage, videoPath);
        }
    }

    public void requestPermission() {

    }

    public void requestGPermission() {
        String[] permissions = {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE};
        ActivityCompat.requestPermissions(this, permissions, 4);
    }

    public Date atEndOfDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTime();
    }

    public Date atStartOfDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    private void showLoginVerificationDialog(Context context, String emailAddress) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_verify_email);

        TextView resendTextView = dialog.findViewById(R.id.resendTextView);
        TextView okayTextView = dialog.findViewById(R.id.okayTextView);

        okayTextView.setOnClickListener(view -> dialog.dismiss());
        resendTextView.setOnClickListener(view -> {
            dialog.dismiss();

            resendEmail(context, emailAddress, "resendEmail");
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public void referAFriend() {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ProgressDialog progressDialog = ProgressDialog.show(this);
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://www.rogers.com/app/inviteUser?uid=" + userId))
                .setDomainUriPrefix(this.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setDescription("")
                                //.setImageUrl(Uri.parse(Commons.getSystemLanguage().equalsIgnoreCase("fr") ? dynamicLinkShareImageUrlFrench : dynamicLinkShareImageUrl))
                                .setImageUrl(Uri.parse(this.getResources().getString(R.string.str_dynamic_link_share_img)))
                                .build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {

                        BadgeModel badgeModel = new BadgeModel(0, userId, "Social Butterfly", "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/16818941624_en.png", "3");
                        postUserBadges(this, badgeModel, "badgeModel");

                        String shortLink = task.getResult().getShortLink().toString();

                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, (Commons.isRogersEnable() ? getString(R.string.app_name_come_rogers) : getString(R.string.app_name_come)) + "\n" + shortLink);
                        startActivity(Intent.createChooser(shareIntent, getString(R.string.invite)));
                    }
                });
    }

    public void createLinkForChallengesShare() {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ProgressDialog progressDialog = ProgressDialog.show(this);
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://www.rogers.com/app/inviteUser?uid=" + userId))
                .setDomainUriPrefix(this.getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setDescription("")
                                .setImageUrl(Uri.parse(this.getResources().getString(R.string.str_dynamic_link_share_img)))
                                .build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {

                        BadgeModel badgeModel = new BadgeModel(0, userId, "Social Butterfly", "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/16818941624_en.png", "3");
                        postUserBadges(this, badgeModel, "badgeModel");

                        String shortLink = task.getResult().getShortLink().toString();

                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.str_challenges_share_msg) + "\n" + shortLink);
                        startActivity(Intent.createChooser(shareIntent, getString(R.string.invite)));
                    }
                });
    }

    public Intent getHomeIntent(Intent home) {
        home.putExtra("fromNotification", true);
        home.putExtra("notification_id", getIntent().getExtras().get("notification_id").toString());
        if (getIntent().getExtras().get("alert_id") != null) {
            home.putExtra("alert_id", getIntent().getExtras().get("alert_id").toString());
        }
        home.putExtra("notifyType", isQuestion());
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                home.putExtra("type", nType);
            } else {
                home.putExtra("type", "");
            }
        } else {
            home.putExtra("type", "");
        }
        home.putExtra("followUser", isFollowUser());
        return home;
    }

    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") || nType.equalsIgnoreCase("10") || nType.equalsIgnoreCase("11") || nType.equalsIgnoreCase("12") || nType.equalsIgnoreCase("13") || nType.equalsIgnoreCase("17") || nType.equalsIgnoreCase("18") || nType.equalsIgnoreCase("19") || nType.equalsIgnoreCase("20") || nType.equalsIgnoreCase("21")
                        || nType.equalsIgnoreCase("26") || nType.equalsIgnoreCase("27") || nType.equalsIgnoreCase("28");
            }
        } else if (getIntent().getExtras().containsKey("notifyType")) {
            return getIntent().getBooleanExtra("notifyType", false);
        }
        return false;
    }

    private boolean isFollowUser() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("13");
            }
        }
        return false;
    }
}