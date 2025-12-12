package com.luta.trees.activities;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.LabeledIntent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.luta.trees.PDFView;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.shockwave.pdfium.PdfDocument;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PdfViewScreen extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_view_screen);

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        WebView csrWebView = findViewById(R.id.csrviewWebView);
        TextView doneTextView = findViewById(R.id.doneTextView);
        PDFView pdfView = findViewById(R.id.pdfView);

        doneTextView.setOnClickListener(view -> finish());

        String uri = getIntent().getStringExtra("uri");
        String report = getIntent().getStringExtra("report");

        int eventIndex = getIntent().getIntExtra("eventIndex", 0);

        if (report!= null && report.equals("4")) {
            pdfView.setVisibility(GONE);
            csrWebView.setVisibility(VISIBLE);
            csrWebView.getSettings().setLoadWithOverviewMode(true);
            csrWebView.getSettings().setUseWideViewPort(true);
            csrWebView.getSettings().setBuiltInZoomControls(true);
            csrWebView.getSettings().setDisplayZoomControls(false);
            csrWebView.getSettings().setDomStorageEnabled(true);
            csrWebView.setVerticalScrollBarEnabled(false);
            csrWebView.setHorizontalScrollBarEnabled(false);
            csrWebView.setWebViewClient(new WebViewClient());
            if (uri != null) {
                csrWebView.loadUrl(uri);
            }
        } else {
            csrWebView.setVisibility(GONE);
            pdfView.setVisibility(VISIBLE);
            if (uri != null && uri.contains("http")) {
                pdfView.showPdfFromUrl(uri);
            } else if (uri != null) {
                File file = new File(uri);
                if (file.exists()) {
                    pdfView.showPdfFromPath(file.getAbsolutePath());
                }
            }
        }


    }

    public void printBookmarksTree(List<PdfDocument.Bookmark> tree, String sep) {
        for (PdfDocument.Bookmark b : tree) {
            if (b.hasChildren()) {
                printBookmarksTree(b.getChildren(), sep + "-");
            }
        }
    }


    private Intent createIntentForPdf(Uri path) {
        PackageManager pm = getPackageManager();
        Intent sendIntent = new Intent(Intent.ACTION_VIEW);
        sendIntent.setType("application/pdf");
        List<ResolveInfo> resInfo = pm.queryIntentActivities(sendIntent, 0);
        List<LabeledIntent> intentList = new ArrayList<>();
        for (int i = 0; i < resInfo.size(); i++) {
            ResolveInfo ri = resInfo.get(i);
            String packageName = ri.activityInfo.packageName;
            if (!packageName.contains("om.luta.trees")) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setComponent(new ComponentName(packageName, ri.activityInfo.name));
                intent.setDataAndType(path, "application/pdf");
                intent.setPackage(packageName);
                intentList.add(new LabeledIntent(intent, packageName, ri.loadLabel(pm), ri.icon));
            }
        }

        Intent openInChooser = Intent.createChooser(new Intent(), "Open File");
        openInChooser.putExtra(Intent.EXTRA_INITIAL_INTENTS, intentList.toArray(new Parcelable[]{}));
        return openInChooser;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 108) {
            finish();
        }
    }
}
