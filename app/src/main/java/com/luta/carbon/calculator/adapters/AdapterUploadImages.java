package com.luta.carbon.calculator.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.carbon.calculator.R;

import java.util.ArrayList;

public class AdapterUploadImages extends RecyclerView.Adapter<AdapterUploadImages.MyViewHolder> {

    private Context context;
    private ArrayList<Uri> uris = new ArrayList<>();

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private ImageView imageView;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
        }
    }

    public AdapterUploadImages(Context context, ArrayList<Uri> uris) {
        this.context = context;
        this.uris = uris;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_upload_images, parent, false);
        return new MyViewHolder(itemView);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Glide.with(context).load(uris.get(position)).into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return uris.size();
    }
}

