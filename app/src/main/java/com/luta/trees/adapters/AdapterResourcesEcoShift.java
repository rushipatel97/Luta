package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.WebViewActivity;
import com.luta.trees.models.ResourcesItemModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterResourcesEcoShift extends RecyclerView.Adapter<AdapterResourcesEcoShift.MyViewHolder> {

    private Context context;
    private boolean isFromResources;
    private ArrayList<ResourcesItemModel> newsLetterModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private RoundedImageView itemImageView;
        private ImageView videoPlayButton;
        private TextView titleTv, dateTv, subTitleOneTv, subTitleTwoTv, continueReadingTv;

        MyViewHolder(View view) {
            super(view);
            itemImageView = view.findViewById(R.id.itemImageView);
            videoPlayButton = view.findViewById(R.id.videoPlayButton);
            titleTv = view.findViewById(R.id.titleTv);
            dateTv = view.findViewById(R.id.dateTv);
            subTitleOneTv = view.findViewById(R.id.subTitleOneTv);
            subTitleTwoTv = view.findViewById(R.id.subTitleTwoTv);
            continueReadingTv = view.findViewById(R.id.continueReadingTv);
        }
    }

    public AdapterResourcesEcoShift(Context context, ArrayList<ResourcesItemModel> newsLetterModels, boolean isFromResources) {
        this.context = context;
        this.newsLetterModels = newsLetterModels;
        this.isFromResources = isFromResources;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_resources_item, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        ResourcesItemModel newsLetterModel = newsLetterModels.get(position);

        Glide.with(context).load(newsLetterModel.cover_image).placeholder(R.drawable.treecanada_logo).into(holder.itemImageView);

        holder.dateTv.setText(newsLetterModel.date);
        holder.subTitleOneTv.setText(newsLetterModel.title);


        holder.videoPlayButton.setVisibility(View.GONE);
        holder.subTitleTwoTv.setVisibility(View.VISIBLE);
        holder.continueReadingTv.setVisibility(View.VISIBLE);
        holder.subTitleTwoTv.setText(newsLetterModel.short_description);

        if (isFromResources) {
            holder.titleTv.setVisibility(View.GONE);
        } else {
            holder.titleTv.setVisibility(View.VISIBLE);

            if (newsLetterModel.category.equals("0")) {
                holder.titleTv.setTextColor(context.getResources().getColor(R.color.green_title));
                holder.titleTv.setText(context.getResources().getString(R.string.str_provincial));
            } else {
                holder.titleTv.setTextColor(context.getResources().getColor(R.color.brown_title));
                holder.titleTv.setText(context.getResources().getString(R.string.str_fedaral));
            }

        }

        holder.itemImageView.setOnClickListener(view -> {
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra("url", newsLetterModel.web_page_url);
            intent.putExtra("webview", 7);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return newsLetterModels.size();
    }
}

