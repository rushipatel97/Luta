package com.luta.utils;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class Commons {

    public static final String NoInternetConnection = "No Internet Connection";
    public static final String SettingsApi = "settingsApi";
    public static final String authToken = "authToken";
    public static final String loginApi = "loginApiCall";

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
        return LutaPreferences.getInstance().getPref().getBoolean(key, false);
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
}
