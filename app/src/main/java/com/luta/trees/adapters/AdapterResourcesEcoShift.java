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
import com.luta.trees.models.DealsModel;
import com.luta.trees.models.ResourcesItemModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterResourcesEcoShift extends RecyclerView.Adapter<AdapterResourcesEcoShift.MyViewHolder> {

    private Context context;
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

    public AdapterResourcesEcoShift(Context context, ArrayList<ResourcesItemModel> newsLetterModels) {
        this.context = context;
        this.newsLetterModels = newsLetterModels;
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

        Glide.with(context).load(newsLetterModel.imageUrl).into(holder.itemImageView);
        holder.titleTv.setText(newsLetterModel.title);
        holder.dateTv.setText(newsLetterModel.date);
        holder.subTitleOneTv.setText(newsLetterModel.subTitleOne);


        if (newsLetterModel.isVideoAvailable) {
            holder.videoPlayButton.setVisibility(View.VISIBLE);
            holder.subTitleTwoTv.setVisibility(View.GONE);
            holder.continueReadingTv.setVisibility(View.GONE);
            holder.titleTv.setTextColor(context.getResources().getColor(R.color.brown_title));
        } else {
            holder.videoPlayButton.setVisibility(View.GONE);
            holder.subTitleTwoTv.setVisibility(View.VISIBLE);
            holder.continueReadingTv.setVisibility(View.VISIBLE);
            holder.subTitleTwoTv.setText(newsLetterModel.subTitleTwo);
            holder.titleTv.setTextColor(context.getResources().getColor(R.color.green_title));
        }

        holder.itemImageView.setOnClickListener(view -> {
            if (newsLetterModel.isVideoAvailable) {
                Intent intent = new Intent(context, WebViewActivity.class);
                intent.putExtra("url", newsLetterModel.videoUrl);
                intent.putExtra("webview", 5);
                context.startActivity(intent);
            }

        });
    }

    @Override
    public int getItemCount() {
        return newsLetterModels.size();
    }
}

