package com.luta.carbon.calculator.utils;

import android.content.SharedPreferences;

import com.luta.carbon.calculator.application.LutaApplication;

public class LutaPreferences {

    private static final String PREFERENCE_NAME = "rbc_luta";
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private static final String IS_FIRST_TIME = "isFirstTime";

    /* Singleton Class */
    private static LutaPreferences instance = new LutaPreferences();

    private LutaPreferences() {

    }

    public static LutaPreferences getInstance() {
        return instance;
    }

    public void init() {
        boolean isFirstTime = getIsFirstTime();
        if (isFirstTime) {
            setIsFirstTime(false);
        }
    }

    private boolean getIsFirstTime() {
        boolean value = true;
        if (getPref() != null && getPref().contains(IS_FIRST_TIME)) {
            value = getPref().getBoolean(IS_FIRST_TIME, true);
        }
        return value;
    }

    private void setIsFirstTime(boolean value) {
        getEditor().putBoolean(IS_FIRST_TIME, value);
        getEditor();
    }

    public SharedPreferences getPref() {
        if (pref == null) {
            int PRIVATE_MODE = 0;
            pref = LutaApplication.getAppContext().getSharedPreferences(PREFERENCE_NAME, PRIVATE_MODE);
        }
        return pref;
    }

    public SharedPreferences.Editor getEditor() {
        if (editor == null) {
            editor = getPref().edit();
        }
        return editor;
    }
}