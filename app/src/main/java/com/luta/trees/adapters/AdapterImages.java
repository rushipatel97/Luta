package com.luta.trees.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.AnswersScreen;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.activities.VideoScreen;
import com.luta.trees.models.MediaPostModel;
import com.luta.trees.utils.Commons;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class AdapterImages extends RecyclerView.Adapter<AdapterImages.MyViewHolder> {

    private final Context context;
    private final ArrayList<MediaPostModel> models;
    private boolean isAddMedia;

    static class MyViewHolder extends RecyclerView.ViewHolder {
        private final RoundedImageView imageView2;
        private final RoundedImageView imageView;
        private final ImageView removeImageView;
        private final ImageView playImageView;
        private final ImageView playImageView2;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            imageView2 = view.findViewById(R.id.imageView2);
            removeImageView = view.findViewById(R.id.removeImageView);
            playImageView = view.findViewById(R.id.playImageView);
            playImageView2 = view.findViewById(R.id.playImageView2);
        }
    }

    public AdapterImages(Context context, ArrayList<MediaPostModel> models) {
        this.context = context;
        this.models = models;
    }

    public AdapterImages(Context context, ArrayList<MediaPostModel> models, boolean isAddMedia) {
        this.context = context;
        this.models = models;
        this.isAddMedia = isAddMedia;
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
        if (isAddMedia) {
            holder.removeImageView.setVisibility(View.VISIBLE);
            holder.imageView2.setVisibility(View.VISIBLE);
            holder.imageView.setVisibility(View.GONE);
            Glide.with(context).load(model.media_url).into(holder.imageView2);

            if (model.media_type != null && model.media_type.equalsIgnoreCase("1")) {
                holder.playImageView2.setVisibility(View.VISIBLE);
            } else {
                holder.playImageView2.setVisibility(View.GONE);
            }
        } else {
            holder.removeImageView.setVisibility(View.GONE);
            holder.imageView2.setVisibility(View.GONE);
            holder.imageView.setVisibility(View.VISIBLE);
            Glide.with(context).load(model.media_thumb_url).into(holder.imageView);

            if (model.media_type != null && model.media_type.equalsIgnoreCase("1")) {
                holder.playImageView.setVisibility(View.VISIBLE);
            } else {
                holder.playImageView.setVisibility(View.GONE);
            }
        }

        if (context instanceof AnswersScreen) {
            holder.removeImageView.setOnClickListener(view -> ((AnswersScreen) context).removeImage());
        } else if (context instanceof ChallengesDetailsScreen) {
            holder.removeImageView.setOnClickListener(view -> ((ChallengesDetailsScreen) context).removeImage());
        }


        holder.imageView.setOnClickListener(view -> {
            if (model.media_type.equalsIgnoreCase("1")) {
                Intent intent = new Intent(context, VideoScreen.class);
                intent.putExtra("url", model.media_url);
                context.startActivity(intent);
            } else {
                Commons.displayImage(context, model.media_thumb_url);
            }
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }
}

