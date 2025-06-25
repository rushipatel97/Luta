package com.luta.trees.baseclass;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;

import java.util.ArrayList;

@SuppressWarnings({"SameParameterValue", "WeakerAccess"})
public abstract class SimpleFragment extends Fragment {

    private Typeface tf;
    protected Context context;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public SimpleFragment() {

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        tf = Typeface.createFromAsset(context.getAssets(), "OpenSans-Regular.ttf");
        return super.onCreateView(inflater, container, savedInstanceState);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.setOnApplyWindowInsetsListener((v, insets) -> {
            int topInset = insets.getInsets(WindowInsets.Type.statusBars()).top;
            v.setPadding(
                    v.getPaddingLeft(),
                    topInset,
                    v.getPaddingRight(),
                    v.getPaddingBottom()
            );
            return insets;
        });
    }
    protected BarData generateBarData(int count, ArrayList<String> xAxisLables,
                                      ArrayList<String> arrayList, ArrayList<String> daysList) {

       /* ArrayList<IBarDataSet> sets = new ArrayList<>();
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int j = 0; j < count; j++) {
            entries.add(new BarEntry(j, Float.valueOf(arrayList.get(j)), daysList.get(j)));
        }

        BarDataSet ds = new BarDataSet(entries, "description");
        ds.setColor(context.getResources().getColor(R.color.appGreen));
        sets.add(ds);

        BarData d = new BarData(sets);
        d.setValueTypeface(tf);
        d.setBarWidth(0.2f);
        return d;*/
        ArrayList<IBarDataSet> sets = new ArrayList<>();

        int which = 0;
        for (int i = 0; i < xAxisLables.size(); i++) {
            ArrayList<BarEntry> entries = new ArrayList<>();
            for (int j = which; j < count; j++) {
                which = j + 1;
                if (xAxisLables.size() > j) {
                    entries.add(new BarEntry(j, Float.parseFloat((arrayList.get(j)))));
                } else {
                    entries.add(new BarEntry(j, 0f));
                }
                break;
            }

            BarDataSet ds = new BarDataSet(entries, daysList.get(i));
            if (i == 0) {
                ds.setColors(Color.parseColor("#03DAC5"));
            } else if (i == 1) {
                ds.setColors(Color.parseColor("#ED3833"));
            } else if (i == 2) {
                ds.setColors(Color.parseColor("#F5A641"));
            } else if (i == 3) {
                ds.setColors(Color.parseColor("#CE65D6"));
            } else if (i == 4) {
                ds.setColors(Color.parseColor("#4DA8EB"));
            } else if (i == 5) {
                ds.setColors(Color.parseColor("#26AF26"));
            } else if (i == 6) {
                ds.setColors(Color.parseColor("#9E9E9E"));
            }

            sets.add(ds);
        }

        BarData d = new BarData(sets);
        d.setBarWidth(0.2f);
        d.setValueTypeface(tf);
        return d;
    }
}