package com.luta.carbon.calculator.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

import com.luta.carbon.calculator.R;

public class IntroSlidesFragment extends Fragment {

    private int drawble;
    private int background;

    public IntroSlidesFragment(int drawble, int background) {
        this.drawble = drawble;
        this.background = background;
    }

    public IntroSlidesFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_image_intro_screen, container, false);
        ImageView imageView = view.findViewById(R.id.imageView);

        if (background == 0) {
            imageView.setBackground(null);
        }else{
            imageView.setBackground(getResources().getDrawable(background));
        }
        imageView.setImageResource(drawble);

        return view;
    }
}