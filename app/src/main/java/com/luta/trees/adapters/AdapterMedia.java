package com.luta.trees.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.AskQuestionScreenV2;
import com.luta.trees.models.MediaPostModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterMedia extends RecyclerView.Adapter<AdapterMedia.MyViewHolder> {

    private Context context;
    public ArrayList<MediaPostModel> mediaPostModels;

    int backgroundColor = 0;
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private RoundedImageView imageView;
        private ImageView playImageView,image1;
        private ImageView removeImageView;
        private ImageView imageViewExtra;
        private TextView addMediaTitle;
        private RelativeLayout relativeLayout;

        MyViewHolder(View view) {
            super(view);
            playImageView = view.findViewById(R.id.playImageView);
            imageView = view.findViewById(R.id.imageView);
            image1 = view.findViewById(R.id.image1);
            relativeLayout = view.findViewById(R.id.relativeLayout);
            removeImageView = view.findViewById(R.id.removeImageView);
            imageViewExtra = view.findViewById(R.id.imageViewExtra);
            addMediaTitle = view.findViewById(R.id.addMediaTitle);
        }
    }

    public AdapterMedia(Context context, ArrayList<MediaPostModel> mediaPostModels) {
        this.context = context;
        this.mediaPostModels = mediaPostModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_add_media, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                holder.image1.setImageTintList(ColorStateList.valueOf(backgroundColor));
                holder.imageViewExtra.setImageTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        if (position == mediaPostModels.size() - 1) {
            holder.relativeLayout.setVisibility(View.VISIBLE);
            holder.imageView.setVisibility(View.GONE);
            holder.removeImageView.setVisibility(View.GONE);

            holder.addMediaTitle.setVisibility(View.VISIBLE);
            holder.imageViewExtra.setVisibility(View.VISIBLE);

            holder.relativeLayout.setOnClickListener(view -> {
                StartImagePicker startImagePicker = (StartImagePicker) context;
                startImagePicker.start();
            });
        } else {
            holder.relativeLayout.setVisibility(View.GONE);
            holder.imageView.setVisibility(View.VISIBLE);
            holder.removeImageView.setVisibility(View.VISIBLE);

            Glide.with(context).load(mediaPostModels.get(position).media_thumb_url).into(holder.imageView);

            if (mediaPostModels.get(position).media_type.equalsIgnoreCase("1")) {
                holder.playImageView.setVisibility(View.VISIBLE);
            } else {
                holder.playImageView.setVisibility(View.GONE);
            }
        }

        holder.removeImageView.setOnClickListener(view -> {
            ((AskQuestionScreenV2) context).removeImage(position);
        });
    }

    @Override
    public int getItemCount() {
        return mediaPostModels.size();
    }

    public interface StartImagePicker {
        void start();
    }
}