package com.luta.carbon.calculator.application;

import android.app.Application;
import android.content.Context;

import com.luta.carbon.calculator.utils.LutaPreferences;

public class LutaApplication extends Application {

    private static Context context;
    private static LutaApplication mInstance;

    @Override
    public void onCreate() {
        super.onCreate();
        mInstance = this;

        LutaApplication.context = getApplicationContext();
        LutaPreferences.getInstance().init();
    }

    public static Context getAppContext() {
        return LutaApplication.context;
    }
}