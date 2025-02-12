package com.luta.trees.activities;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.luta.trees.utils.Commons.dpToPx;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterResourcesEcoShift;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ResourcesItemModel;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class ResourcesHeatCoolActivity1 extends BaseActivity implements ResponseInterface {
    private int fromWhichScreen = -1;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    private int whichSelected = 0;
    private int whichFilterSelected = -1;
    private RecyclerView resourcesRv;
    private TextView noDataFound;
    private TextView solarDisclaimer;
    private ImageView filterImg;
    private boolean isFromResources = true;
    private ArrayList<ResourcesItemModel> resourcesItemModelArrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resources_heat_cool1);
        init();
        if (isFromResources) {
            if (fromWhichScreen == -1) {
                getResources(this, 0, 1, "getResources");
            } else {
                filterImg.setVisibility(View.GONE);
                getResourcesByType(this, 0, 1, fromWhichScreen, "getResources");
            }

        } else {
            if (fromWhichScreen == -1) {
                getResources(this, 1, 1, "getResources");
            } else {
                getResourcesByType(this, 1, 1, fromWhichScreen, "getResources");
            }

        }

    }

    private void init() {
        resourcesRv = findViewById(R.id.resourcesRv);
        filterImg = findViewById(R.id.filterImg);
        noDataFound = findViewById(R.id.noDataFound);
        solarDisclaimer = findViewById(R.id.solarDisclaimer);
        TextView sortedTextView = findViewById(R.id.sortedTextView);
        TextView titleTv = findViewById(R.id.titleTv);
        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView sortedImageView = findViewById(R.id.sortedImageView);
        isFromResources = getIntent().getBooleanExtra("isFromResources", true);
        TextView headerTv = findViewById(R.id.headerTv);
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", -1);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        sortedTextView.setOnClickListener(v -> {
            shopPopup(this, sortedTextView);
        });
        filterImg.setOnClickListener(v -> {
            shopFilterPopup(this, filterImg);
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
            solarDisclaimer.setVisibility(VISIBLE);
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
        } else {
            if (isFromResources) {
                headerTv.setText(getResources().getString(R.string.str_resources));
            } else {
                headerTv.setText(getResources().getString(R.string.str_incentives));
            }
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
                        if (fromWhichScreen == -1) {
                            getResources(this, 0, 1, "getResources");
                        } else {
                            getResourcesByType(this, 0, 1, fromWhichScreen, "getResources");
                        }
                    } else {
                        if (fromWhichScreen == -1) {
                            getResources(this, 1, 1, "getResources");
                        } else {
                            getResourcesByType(this, 1, 1, fromWhichScreen, "getResources");
                        }
                    }

                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    whichSelected = 1;
                    sortedTextView.setText(option2.getText().toString().trim());

                    if (isFromResources) {
                        if (fromWhichScreen == -1) {
                            getResources(this, 0, 0, "getResources");
                        } else {
                            getResourcesByType(this, 0, 0, fromWhichScreen, "getResources");
                        }
                    } else {
                        if (fromWhichScreen == -1) {
                            getResources(this, 1, 0, "getResources");
                        } else {
                            getResourcesByType(this, 1, 0, fromWhichScreen, "getResources");
                        }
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

    private void shopFilterPopup(final Activity context, ImageView filterImg) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options_answers_v3, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);
                TextView option3 = layout.findViewById(R.id.option3);
                TextView option4 = layout.findViewById(R.id.option4);
                TextView option5 = layout.findViewById(R.id.option5);
                TextView option6 = layout.findViewById(R.id.option6);
                TextView option7 = layout.findViewById(R.id.option7);

                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);
                ImageView option3ImageView = layout.findViewById(R.id.option3ImageView);
                ImageView option4ImageView = layout.findViewById(R.id.option4ImageView);
                ImageView option5ImageView = layout.findViewById(R.id.option5ImageView);
                ImageView option6ImageView = layout.findViewById(R.id.option6ImageView);
                ImageView option7ImageView = layout.findViewById(R.id.option7ImageView);

                option1ImageView.setVisibility(View.INVISIBLE);
                option2ImageView.setVisibility(View.INVISIBLE);
                option3ImageView.setVisibility(View.INVISIBLE);
                option4ImageView.setVisibility(View.INVISIBLE);
                option5ImageView.setVisibility(View.INVISIBLE);
                option6ImageView.setVisibility(View.INVISIBLE);
                option7ImageView.setVisibility(View.INVISIBLE);

                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));
                option3.setTextColor(getResources().getColor(R.color.black));
                option4.setTextColor(getResources().getColor(R.color.black));
                option5.setTextColor(getResources().getColor(R.color.black));
                option6.setTextColor(getResources().getColor(R.color.black));
                option7.setTextColor(getResources().getColor(R.color.black));

                if (whichFilterSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 3) {
                    option4ImageView.setVisibility(View.VISIBLE);
                    option4.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 4) {
                    option5ImageView.setVisibility(View.VISIBLE);
                    option5.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 5) {
                    option6ImageView.setVisibility(View.VISIBLE);
                    option6.setTextColor(getResources().getColor(R.color.appColor));
                } else if (whichFilterSelected == 6) {
                    option7ImageView.setVisibility(View.VISIBLE);
                    option7.setTextColor(getResources().getColor(R.color.appColor));
                }

                if (isFromResources) {
                    if (fromWhichScreen == -1) {
                        option4.setVisibility(View.GONE);
                        option5.setVisibility(View.GONE);
                        option6.setVisibility(View.GONE);
                        option4ImageView.setVisibility(View.GONE);
                        option5ImageView.setVisibility(View.GONE);
                        option6ImageView.setVisibility(View.GONE);
                    } else {
                        option7.setVisibility(View.GONE);
                        option7ImageView.setVisibility(View.INVISIBLE);
                    }
                } else {
                    if (fromWhichScreen != -1) {
                        option1.setVisibility(View.GONE);
                        option2.setVisibility(View.GONE);
                        option3.setVisibility(View.GONE);
                        option7.setVisibility(View.GONE);
                        option7ImageView.setVisibility(View.INVISIBLE);
                        option1ImageView.setVisibility(View.INVISIBLE);
                        option2ImageView.setVisibility(View.INVISIBLE);
                        option3ImageView.setVisibility(View.INVISIBLE);
                    }
                }
                option1.setOnClickListener(view -> {
                    if (whichFilterSelected != 0) {
                        whichFilterSelected = 0;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    if (whichFilterSelected != 1) {
                        whichFilterSelected = 1;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });

                option3.setOnClickListener(view -> {
                    if (whichFilterSelected != 2) {
                        whichFilterSelected = 2;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });
                option4.setOnClickListener(view -> {
                    if (whichFilterSelected != 3) {
                        whichFilterSelected = 3;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });
                option5.setOnClickListener(view -> {
                    if (whichFilterSelected != 4) {
                        whichFilterSelected = 4;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });
                option6.setOnClickListener(view -> {
                    if (whichFilterSelected != 5) {
                        whichFilterSelected = 5;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });
                option7.setOnClickListener(view -> {
                    if (whichFilterSelected != 6) {
                        whichFilterSelected = 6;
                    } else {
                        whichFilterSelected = -1;
                    }
                    updateAdapterData(whichFilterSelected);
                    popup.dismiss();
                });

                popup.setWidth(dpToPx(180, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);

                if (!popup.isShowing()) {
                    popup.showAsDropDown(filterImg);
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

    private void updateAdapterData(int whichFilterSelected) {

        if (whichFilterSelected == 1 || fromWhichScreen == 1) {
            solarDisclaimer.setVisibility(VISIBLE);
        } else {
            solarDisclaimer.setVisibility(GONE);
        }

        if (whichFilterSelected == 0 || whichFilterSelected == 1 || whichFilterSelected == 2 || whichFilterSelected == 6) {
            // filter by Type
            if (!resourcesItemModelArrayList.isEmpty()) {

                ArrayList<ResourcesItemModel> filteredList = filterByType(resourcesItemModelArrayList, String.valueOf(whichFilterSelected == 6 ? 3 : whichFilterSelected));
                if (!filteredList.isEmpty()) {
                    noDataFound.setVisibility(View.GONE);
                    resourcesRv.setVisibility(View.VISIBLE);

                    AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, filteredList, isFromResources);
                    resourcesRv.setLayoutManager(new LinearLayoutManager(this));
                    resourcesRv.setAdapter(adapterComments);
                } else {
                    noDataFound.setVisibility(View.VISIBLE);
                    resourcesRv.setVisibility(View.GONE);
                }

            }
        } else {
            // filter by category
            if (!resourcesItemModelArrayList.isEmpty() && whichFilterSelected != -1) {
                if (whichFilterSelected == 3) {
                    ArrayList<ResourcesItemModel> filteredList = filterByCategory(resourcesItemModelArrayList, "0");
                    updateTypeBaseData(filteredList);
                } else if (whichFilterSelected == 4) {
                    ArrayList<ResourcesItemModel> filteredList = filterByCategory(resourcesItemModelArrayList, "1");
                    updateTypeBaseData(filteredList);
                } else if (whichFilterSelected == 5) {
                    ArrayList<ResourcesItemModel> filteredList = filterByCategory(resourcesItemModelArrayList, "2");
                    updateTypeBaseData(filteredList);
                }
            } else {
                if (!resourcesItemModelArrayList.isEmpty()) {
                    noDataFound.setVisibility(View.GONE);
                    resourcesRv.setVisibility(View.VISIBLE);

                    AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, resourcesItemModelArrayList, isFromResources);
                    resourcesRv.setLayoutManager(new LinearLayoutManager(this));
                    resourcesRv.setAdapter(adapterComments);
                }
            }

        }
    }

    private void updateTypeBaseData(ArrayList<ResourcesItemModel> filteredList) {
        if (!filteredList.isEmpty()) {
            noDataFound.setVisibility(View.GONE);
            resourcesRv.setVisibility(View.VISIBLE);

            AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, filteredList, isFromResources);
            resourcesRv.setLayoutManager(new LinearLayoutManager(this));
            resourcesRv.setAdapter(adapterComments);
        } else {
            noDataFound.setVisibility(View.VISIBLE);
            resourcesRv.setVisibility(View.GONE);
        }


    }


    public ArrayList<ResourcesItemModel> filterByCategory(ArrayList<ResourcesItemModel> list, String category) {
        ArrayList<ResourcesItemModel> filteredList = new ArrayList<>();
        for (ResourcesItemModel item : list) {
            if (item.category.equals(category)) {
                filteredList.add(item);
            }
        }
        return filteredList;
    }

    public ArrayList<ResourcesItemModel> filterByType(ArrayList<ResourcesItemModel> list, String type) {
        ArrayList<ResourcesItemModel> filteredList = new ArrayList<>();
        for (ResourcesItemModel item : list) {
            if (item.type.equals(type) || item.types.contains(type)) {
                filteredList.add(item);
            }
        }
        return filteredList;
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getResources")) {
            resourcesItemModelArrayList.clear();
            resourcesItemModelArrayList = new ArrayList<>();

            resourcesItemModelArrayList = ResourcesItemModel.getResourcesFeed(jsonElement);
            if (!resourcesItemModelArrayList.isEmpty()) {
                noDataFound.setVisibility(View.GONE);
                resourcesRv.setVisibility(View.VISIBLE);

                AdapterResourcesEcoShift adapterComments = new AdapterResourcesEcoShift(this, resourcesItemModelArrayList, isFromResources);
                resourcesRv.setLayoutManager(new LinearLayoutManager(this));
                resourcesRv.setAdapter(adapterComments);
                whichFilterSelected = -1;
                Log.e("getData", "success: " + jsonElement);
            } else {
                noDataFound.setVisibility(View.VISIBLE);
                if (isFromResources) {
                    noDataFound.setText("Resources are currently unavailable. Please check back later for updates!");
                } else {
                    noDataFound.setText("Incentives are currently unavailable. Please check back later for updates!");
                }
                resourcesRv.setVisibility(View.GONE);
            }

        }
    }
}