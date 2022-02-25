package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.luta.R;
import com.luta.models.MediaPostModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterMedia extends RecyclerView.Adapter<AdapterMedia.MyViewHolder> {

    private Context context;
    public ArrayList<MediaPostModel> mediaPostModels;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private RoundedImageView imageView;
        private RelativeLayout relativeLayout;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            relativeLayout = view.findViewById(R.id.relativeLayout);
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

        if (position == mediaPostModels.size() - 1) {
            holder.relativeLayout.setVisibility(View.VISIBLE);
            holder.imageView.setVisibility(View.GONE);

            holder.relativeLayout.setOnClickListener(view -> {
                StartImagePicker startImagePicker = (StartImagePicker) context;
                startImagePicker.start();
            });
        } else {
            holder.relativeLayout.setVisibility(View.GONE);
            holder.imageView.setVisibility(View.VISIBLE);

            Glide.with(context).load(mediaPostModels.get(position).media_thumb_url).into(holder.imageView);
        }
    }

    @Override
    public int getItemCount() {
        return mediaPostModels.size();
    }

    public interface StartImagePicker{
        void start();
    }
}