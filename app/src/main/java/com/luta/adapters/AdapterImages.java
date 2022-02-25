package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.models.MediaPostModel;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterImages extends RecyclerView.Adapter<AdapterImages.MyViewHolder> {

    private final Context context;
    private final ArrayList<MediaPostModel> models;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private final RoundedImageView imageView;
        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
        }
    }

    public AdapterImages(Context context, ArrayList<MediaPostModel> models) {
        this.context = context;
        this.models = models;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_images, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        MediaPostModel model = models.get(position);
        Glide.with(context).load(model.media_url).into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

