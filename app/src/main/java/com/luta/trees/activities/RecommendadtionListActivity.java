package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class RecommendadtionListActivity extends BaseActivity {
    private ImageView backIcon;
    private TextView titleTv,subTitleTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendadtion_list);
        backIcon = findViewById(R.id.backIcon);
        titleTv = findViewById(R.id.titleTv);
        subTitleTv = findViewById(R.id.subTitleTv);
        ImageView itemImageView = findViewById(R.id.itemImageView);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        Intent intent = getIntent();
        String jsonString = intent.getStringExtra("jsonString");
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            String title = jsonObject.getString("title");
            String image = jsonObject.getString("images");

            JSONArray subTitleArray = jsonObject.getJSONArray("sub_title");
            String[] subTitles = new String[subTitleArray.length()];
            for (int i = 0; i < subTitleArray.length(); i++) {
                JSONObject subTitleObject = subTitleArray.getJSONObject(i);
                subTitles[i] = subTitleObject.getString("title");
            }

            Glide.with(this).load(image).placeholder(R.drawable.treecanada_logo).into(itemImageView);
            titleTv.setText(title);

            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int bulletGapWidth = 10;

            for (String s : subTitles) {
                int start = spannableStringBuilder.length();
                spannableStringBuilder.append(s).append("\n");
                int end = spannableStringBuilder.length();
                spannableStringBuilder.setSpan(new BulletSpan(bulletGapWidth), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(bulletGapWidth), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            subTitleTv.setText(spannableStringBuilder);

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}