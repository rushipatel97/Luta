package com.luta.baseclass;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.StrictMode;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.JsonElement;
import com.luta.api.ApiClient;
import com.luta.interfaces.ApiInterface;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.UserModel;
import com.luta.utils.ProgressDialog;

import java.net.InetAddress;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.luta.utils.Commons.NoInternetConnection;

public class BaseActivity extends AppCompatActivity {

    private ProgressDialog progressDialog;

    public void login(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.serviceCall("user/login", "");
            servicecall(context, call, tag);
        }
    }

    public void signUpApiCall(Context context, UserModel userModel, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.serviceCall("user/signup", userModel);
        servicecall(context, call, tag);
    }

    public void uploadImage(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.serviceCall("user/uploadimage", "");
            servicecall(context, call, tag);
        }
    }

    //AirConditionAudit

    public void getAirConditionAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("airconditionaudit", "");
            servicecall(context, call, tag);
        }
    }

    public void addAirConditionAudit(Context context, AirConditionAuditModel addAirConditionAudit, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postAirConditionAudit("airconditionaudit", addAirConditionAudit);
            servicecall(context, call, tag);
        }
    }

    public void getAirConditionAuditById(Context context, int airConditionAuditId, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("airconditionaudit/" + airConditionAuditId, "");
        servicecall(context, call, tag);
    }

    //FurnaceAudit

    public void getFurnaceAudit(Context context, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.getserviceCall("furanceaudit", "");
            servicecall(context, call, tag);
        }
    }

    public void addFurnaceAudit(Context context, AirConditionAuditModel addAirConditionAudit, String tag) {
        if (context != null && !isDestroyed()) {
            ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
            Call<JsonElement> call = apiService.postAirConditionAudit("furanceaudit", addAirConditionAudit);
            servicecall(context, call, tag);
        }
    }

    public void getFurnaceAuditById(Context context, int furanceAuditId, String tag) {
        ApiInterface apiService = ApiClient.getClient().create(ApiInterface.class);
        Call<JsonElement> call = apiService.getserviceCall("furanceaudit/" + furanceAuditId, "");
        servicecall(context, call, tag);
    }


    private void servicecall(final Context context, Call<JsonElement> call, final String tag) {

        if (!isInternetAvailable(context)) {
            if (!isDestroyed()) {
                showMessage(NoInternetConnection);
                return;
            }
        }

        progressDialog = ProgressDialog.show(context);

        call.enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> jsonElement) {
                if (!((AppCompatActivity) context).isDestroyed()) {
                    dismissDialog(context);

                    if (!tag.equalsIgnoreCase("accesstoken")) {
                        ResponseInterface responseInterface = (ResponseInterface) context;
                        responseInterface.success(jsonElement.body(), tag);
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                if (!((AppCompatActivity) context).isDestroyed()) {
                    dismissDialog(context);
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
}