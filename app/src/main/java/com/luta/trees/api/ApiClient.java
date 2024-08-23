package com.luta.trees.api;

import com.luta.trees.BuildConfig;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class ApiClient {

    public static final String BASE_URL = "https://dev.weisetechdev.com/lutatreecanada/public/api/"; // Local
    public static final String BASE_URLFORENBRIDGE = "https://api.enbridgegas.com/"; // Live
    public static final String BASE_URLForOakVilleHydro = "https://iamapi-dot-oakvillehydro-myaccount-qa.appspot.com/"; // Local
    //public static final String BASE_URLForOakVilleHydro = "https://iamapi-dot-oakvillehydro-myaccount-prod.appspot.com/"; // Live

    // public static final String BASE_URL = "https://dev.weisetechdev.com/betatesting/public/api/"; // BetaSever
    //public static final String BASE_URL = "https://treecanada.lutaapp.com/api/"; // Live
    //old private static final String BASE_URL = "http://18.222.130.174/api/";
    //public static final String BASE_URL = "https://api.lutaapp.com/api/";
    private static Retrofit retrofit = null;
    private static Retrofit retrofit2 = null;
    private static Retrofit retrofit3 = null;

    public static Retrofit getClient() {
        String baseUrl = BuildConfig.BASE_URL;
        if (retrofit == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(120, TimeUnit.SECONDS)
                    .writeTimeout(120, TimeUnit.SECONDS)
                    .readTimeout(120, TimeUnit.SECONDS)
                    .build();
            retrofit = new Retrofit.Builder().client(okHttpClient)
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static Retrofit getClientForOakVilleHydro() {
        String baseUrl = BASE_URLForOakVilleHydro;
        if (retrofit2 == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(120, TimeUnit.SECONDS)
                    .writeTimeout(120, TimeUnit.SECONDS)
                    .readTimeout(120, TimeUnit.SECONDS)
                    .build();
            retrofit2 = new Retrofit.Builder().client(okHttpClient)
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit2;
    }
    public static Retrofit getClientForEnbridge() {
        String baseUrl = BASE_URLFORENBRIDGE;
        if (retrofit3 == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(120, TimeUnit.SECONDS)
                    .writeTimeout(120, TimeUnit.SECONDS)
                    .readTimeout(120, TimeUnit.SECONDS)
                    .build();
            retrofit3 = new Retrofit.Builder().client(okHttpClient)
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(SimpleXmlConverterFactory.create())
                    .build();
        }
        return retrofit3;
    }
}