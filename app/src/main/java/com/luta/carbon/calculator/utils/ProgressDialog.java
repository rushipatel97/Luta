package com.luta.carbon.calculator.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.luta.carbon.calculator.R;

public class ProgressDialog extends Dialog {

    private static ProgressDialog dialog;

    @NonNull
    public static ProgressDialog show(@NonNull Context context) {

        if (dialog == null || !dialog.isShowing()) {
            dialog = new ProgressDialog(context);
            dialog.setCancelable(false);

            View view = View.inflate(context, R.layout.dialog_progressbar, null);
            dialog.addContentView(view, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));

            if (!((Activity) context).isDestroyed() && dialog.getWindow() != null) {
                dialog.show();
            }
        }

        return dialog;
    }

    private ProgressDialog(@NonNull Context context) {
        super(context, R.style.NewDialog);
    }
}