package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.dpToPx;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterComments;
import com.luta.trees.adapters.AdapterResourcesEcoShift;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ResourcesItemModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ResourcesHeatCoolActivity1 extends BaseActivity implements ResponseInterface {
    private int fromWhichScreen = 0;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    private int whichSelected = 0;
    private RecyclerView resourcesRv;
    private boolean isFromResources = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resources_heat_cool1);
        init();
        if (isFromResources) {
            getResources(this, 0, 1, "getResources");
        } else {
            getResources(this, 1, 1, "getResources");
        }

    }

    private void init() {
        resourcesRv = findViewById(R.id.resourcesRv);
        TextView sortedTextView = findViewById(R.id.sortedTextView);
        TextView titleTv = findViewById(R.id.titleTv);
        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView sortedImageView = findViewById(R.id.sortedImageView);
        isFromResources = getIntent().getBooleanExtra("isFromResources", true);
        TextView headerTv = findViewById(R.id.headerTv);
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        sortedTextView.setOnClickListener(v -> {
            shopPopup(this, sortedTextView);
        });

        sortedImageView.setOnClickListener(v -> {
            shopPopup(this, sortedTextView);
        });
        if (isFromResources) {
            titleTv.setText(getResources().getString(R.string.str_resources));
        } else {
            titleTv.setText(getResources().getString(R.string.str_incentives));
        }

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
        }
    }

    private void shopPopup(final Activity context, TextView sortedTextView) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options_answers_v2, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);

                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);

                option1ImageView.setVisibility(View.INVISIBLE);
                option2ImageView.setVisibility(View.INVISIBLE);
                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));

                if (whichSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appColor));
                }

                option1.setOnClickListener(view -> {
                    whichSelected = 0;
                    sortedTextView.setText(option1.getText().toString().trim());

                    if (isFromResources) {
                        getResources(this, 0, 1, "getResources");
                    } else {
                        getResources(this, 1, 1, "getResources");
                    }

                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    whichSelected = 1;
                    sortedTextView.setText(option2.getText().toString().trim());

                    if (isFromResources) {
                        getResources(this, 0, 0, "getResources");
                    } else {
                        getResources(this, 1, 0, "getResources");
                    }

                    popup.dismiss();
                });

                popup.setWidth(dpToPx(180, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);

                if (!popup.isShowing()) {
                    popup.showAsDropDown(sortedTextView);
                }

                View container = popup.getContentView().getRootView();
                if (container != null) {
                    WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
                    WindowManager.LayoutParams p = (WindowManager.LayoutParams) container.getLayoutParams();
                    p.flags = WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                    p.dimAmount = 0.3f;
                    if (wm != null) {
                        wm.updateViewLayout(container, p);
                    }
                }
            }
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getResources")) {
            ArrayList<ResourcesItemModel> resourcesItemModelArrayList = ResourcesItemModel.getResourcesFeed(jsonElement);

            AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, resourcesItemModelArrayList, isFromResources);
            resourcesRv.setLayoutManager(new LinearLayoutManager(this));
            resourcesRv.setAdapter(adapterComments);
            Log.e("getData", "success: " + jsonElement);
        }
    }
}