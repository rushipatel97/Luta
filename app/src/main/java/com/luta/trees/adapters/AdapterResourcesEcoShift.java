package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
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
        private RelativeLayout mainLayout;
        private ProgressBar imageLoadingProgress;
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
            imageLoadingProgress = view.findViewById(R.id.imageLoadingProgress);
            mainLayout = view.findViewById(R.id.mainLayout);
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

        if (newsLetterModel.cover_image == null || newsLetterModel.cover_image.isEmpty()) {
            holder.itemImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.treecanada_logo));
        } else {
            holder.imageLoadingProgress.setVisibility(View.VISIBLE);

            Glide.with(context)
                    .load(newsLetterModel.cover_image)
                    .listener(new RequestListener<Drawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                            holder.imageLoadingProgress.setVisibility(View.GONE);
                            return false;
                        }
                    })
                    .into(holder.itemImageView);
            //Glide.with(context).load(newsLetterModel.cover_image).into(holder.itemImageView);
        }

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

        holder.mainLayout.setOnClickListener(view -> {
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra("url", newsLetterModel.web_page_url);
            intent.putExtra("isFromResources", isFromResources);
            intent.putExtra("webview", 7);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return newsLetterModels.size();
    }
}

