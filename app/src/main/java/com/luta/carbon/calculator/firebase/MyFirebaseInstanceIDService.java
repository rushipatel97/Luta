package com.luta.carbon.calculator.firebase;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class MyFirebaseInstanceIDService extends Service {

    private static final String TAG = "MyFirebaseIIDService";

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
