package com.luta.trees.application;

import android.app.Application;
import android.content.Context;

import androidx.appcompat.app.AppCompatDelegate;

import com.luta.trees.utils.LutaPreferences;

public class LutaApplication extends Application {

    private static Context context;
    private static LutaApplication mInstance;

    @Override
    public void onCreate() {
        super.onCreate();
        mInstance = this;

        LutaApplication.context = getApplicationContext();
        LutaPreferences.getInstance().init();

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }

    public static Context getAppContext() {
        return LutaApplication.context;
    }
}