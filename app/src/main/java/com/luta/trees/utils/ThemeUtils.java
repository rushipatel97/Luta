package com.luta.trees.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.Window;

import com.luta.trees.R;

public class ThemeUtils {
    private static final String PREF_NAME = "theme_pref";
    private static final String KEY_APP_COLOR = "primary_color";

    public static void saveAppColor(Context context, String colorHex) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_APP_COLOR, colorHex).apply();
    }
    public static int getAppColor(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String colorHex = prefs.getString(KEY_APP_COLOR, null); // no fallback yet

        if (colorHex == null || colorHex.trim().isEmpty()) {
            // color string is null, empty, or just whitespace
            colorHex = context.getString(R.color.appColor); // use default
        }

        try {
            return Color.parseColor(colorHex);
        } catch (Exception e) {
            return Color.parseColor(context.getString(R.color.appColor));
        }
    }

    public static void applyDynamicTheme(Activity activity) {
        int color = getAppColor(activity);
        Window window = activity.getWindow();
        window.setStatusBarColor(color);
        window.setNavigationBarColor(color);

        // Toolbar background
        if (activity.findViewById(R.id.toolbar) != null)
            activity.findViewById(R.id.toolbar).setBackgroundColor(color);

        // Root background (optional)
        activity.findViewById(android.R.id.content).setBackgroundColor(color);
    }
}