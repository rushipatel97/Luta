package com.luta.trees.api;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    public static final String BASE_URL = "https://dev.weisetechdev.com/lutatreecanada/public/api/"; // Local
    // public static final String BASE_URL = "https://dev.weisetechdev.com/betatesting/public/api/"; // BetaSever
     //public static final String BASE_URL = "https://treecanada.lutaapp.com/api/"; // Live
    //old private static final String BASE_URL = "http://18.222.130.174/api/";
    //public static final String BASE_URL = "https://api.lutaapp.com/api/";
    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(120, TimeUnit.SECONDS)
                    .writeTimeout(120, TimeUnit.SECONDS)
                    .readTimeout(120, TimeUnit.SECONDS)
                    .build();
            retrofit = new Retrofit.Builder().client(okHttpClient)
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}