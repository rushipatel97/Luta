package com.luta.trees.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.luta.trees.R;

public class ProgressDialog extends Dialog {

    private static ProgressDialog dialog;

    @NonNull
    public static ProgressDialog show(@NonNull Context context) {

        if (dialog == null || !dialog.isShowing()) {
            dialog = new ProgressDialog(context);
            dialog.setCancelable(false);

            View view = View.inflate(context, R.layout.dialog_progressbar, null);
            if (Commons.isLutaDemoEnable()) {
                android.widget.ProgressBar progressBar = view.findViewById(R.id.progressBar);
                int backgroundColor = LutaPreferences.getInstance().getAppColorProgress(context);
                progressBar.getIndeterminateDrawable().setTint(backgroundColor);
            }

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