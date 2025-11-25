package com.luta.trees.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

import com.google.gson.Gson;
import com.luta.trees.R;
import com.luta.trees.application.LutaApplication;
import com.luta.trees.models.CustomerModel;

public class LutaPreferences {

    private static final String PREFERENCE_NAME = "Rogers";
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private static final String IS_FIRST_TIME = "isFirstTime";
    private static final String KEY_APP_COLOR = "primary_color";
    private static final String KEY_APP_COLORProgress = "primary_color_progressbar";
    private static final String KEY_CUSTOMER = "customer_data";
    private final Gson gson = new Gson();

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

    /**
     * Save hex color like "#00D07C"
     */
    public void saveAppColor(String colorHex) {
        if (colorHex != null && !colorHex.trim().isEmpty()) {
            getEditor().putString(KEY_APP_COLOR, colorHex).apply();
        }
    }

    public void saveAppColorProgress(String colorHex) {
        if (colorHex != null && !colorHex.trim().isEmpty()) {
            getEditor().putString(KEY_APP_COLORProgress, colorHex).apply();
        }
    }

    /**
     * Get app color (fallback to default if null/invalid)
     */
    public int getAppColor(Context context) {
        String colorHex = getPref().getString(KEY_APP_COLOR, null);

        if (colorHex == null || colorHex.trim().isEmpty()) {
            return context.getColor(R.color.appColor);
        }

        try {
            return Color.parseColor(colorHex);
        } catch (Exception e) {
            return context.getColor(R.color.appColor);
        }
    }

    public int getAppColorProgress(Context context) {
        String colorHex = getPref().getString(KEY_APP_COLORProgress, null);

        if (colorHex == null || colorHex.trim().isEmpty()) {
            return context.getColor(R.color.appColor);
        }

        try {
            return Color.parseColor(colorHex);
        } catch (Exception e) {
            return context.getColor(R.color.appColor);
        }
    }

    /**
     * Check if user saved custom color
     */
    public boolean hasCustomAppColor() {
        String colorHex = getPref().getString(KEY_APP_COLOR, null);
        return colorHex != null && !colorHex.trim().isEmpty();
    }

    /**
     * Save CustomerModel object
     */
    public void saveCustomer(CustomerModel customer) {
        if (customer != null) {
            String json = gson.toJson(customer);
            getEditor().putString(KEY_CUSTOMER, json).apply();
        }
    }

    /**
     * Retrieve CustomerModel object
     */
    public CustomerModel getCustomer() {
        String json = getPref().getString(KEY_CUSTOMER, null);
        if (json != null) {
            try {
                return gson.fromJson(json, CustomerModel.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /**
     * Clear saved customer
     */
    public void clearCustomer() {
        getEditor().remove(KEY_CUSTOMER).apply();
    }

}