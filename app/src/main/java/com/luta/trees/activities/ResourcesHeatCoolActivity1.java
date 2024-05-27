package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.dpToPx;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.adapters.AdapterComments;
import com.luta.trees.adapters.AdapterResourcesEcoShift;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.ResourcesItemModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ResourcesHeatCoolActivity1 extends BaseActivity {
    private int whichSelected = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resources_heat_cool1);
        init();
    }

    private void init() {
        RecyclerView resourcesRv = findViewById(R.id.resourcesRv);
        TextView sortedTextView = findViewById(R.id.sortedTextView);
        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView sortedImageView = findViewById(R.id.sortedImageView);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        sortedTextView.setOnClickListener(v -> {
            shopPopup(this, sortedTextView);
        });
        sortedImageView.setOnClickListener(v -> {
            shopPopup(this, sortedTextView);
        });

        ArrayList<ResourcesItemModel> resourcesItemModelArrayList = new ArrayList<>();

        resourcesItemModelArrayList.add(new ResourcesItemModel("Trees & Nature",
                "Growing Hope: The Power of Planting Trees",
                "I’ve seen fires in my career, but nothing has been so catastrophic as the thousands that devastated Canadian forests this year. 18.4...",
                "December 4, 2023",
                "https://fastly.picsum.photos/id/10/2500/1667.jpg?hmac=J04WWC_ebchx3WwzbM-Z4_KC_LeLBWr5LZMaAkWkF68",
                "",
                false));

        resourcesItemModelArrayList.add(new ResourcesItemModel("Our stories",
                "Reviving Nature’s Resilience at Calgary’s Fish Creek Provincial Park",
                "",
                "December 4, 2023",
                "https://fastly.picsum.photos/id/11/2500/1667.jpg?hmac=xxjFJtAPgshYkysU_aqx2sZir-kIOjNR9vx0te7GycQ",
                "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                true));

        AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, resourcesItemModelArrayList);
        resourcesRv.setLayoutManager(new LinearLayoutManager(this));
        resourcesRv.setAdapter(adapterComments);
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
                TextView option3 = layout.findViewById(R.id.option3);
                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);
                ImageView option3ImageView = layout.findViewById(R.id.option3ImageView);

                option1ImageView.setVisibility(View.INVISIBLE);
                option2ImageView.setVisibility(View.INVISIBLE);
                option3ImageView.setVisibility(View.INVISIBLE);
                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));
                option3.setTextColor(getResources().getColor(R.color.black));

                if (whichSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(getResources().getColor(R.color.appColor));
                }

                option1.setOnClickListener(view -> {
                    whichSelected = 0;
                    sortedTextView.setText(option1.getText().toString().trim());
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    whichSelected = 1;
                    sortedTextView.setText(option2.getText().toString().trim());
                    popup.dismiss();
                });

                option3.setOnClickListener(view -> {
                    whichSelected = 2;
                    sortedTextView.setText(option3.getText().toString().trim());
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
}