package com.luta.trees.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.CampaignModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;
import java.util.Locale;

public class AdapterCampaign extends RecyclerView.Adapter<AdapterCampaign.MyViewHolder> {

    private final Context context;
    private final ArrayList<CampaignModel> campaignModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private final AppCompatImageView imageView;
        private final TextView textView;
        private final TextView textViewDesc;

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
            textView = view.findViewById(R.id.textView);
            textViewDesc = view.findViewById(R.id.textViewDesc);
        }
    }

    public AdapterCampaign(Context context, ArrayList<CampaignModel> campaignModels) {
        this.context = context;
        this.campaignModels = campaignModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_campaign, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        CampaignModel campaignModel = campaignModels.get(position);


        holder.textView.setText(campaignModel.title);
        holder.textViewDesc.setText(campaignModel.description);
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            String imageFrench = BuildConfig.FLAVOR.toLowerCase() + "_logoforfrench";
            int imageResourceId=Commons.getDrawableResourceId(imageFrench, context);
            Glide.with(context).load(campaignModel.image).placeholder(context.getResources().getDrawable(imageResourceId)).into(holder.imageView);
        }else {
            String image = BuildConfig.FLAVOR.toLowerCase() + "_logofirebase";
            int imageResourceId=Commons.getDrawableResourceId(image, context);
            Glide.with(context).load(campaignModel.image).placeholder(context.getResources().getDrawable(imageResourceId)).into(holder.imageView);
        }
        holder.itemView.setOnClickListener(v -> {
            if (campaignModel.url.equalsIgnoreCase("")) {
                return;
            }

            if (campaignModel.title.toLowerCase(Locale.ROOT).contains(context.getResources().getString(R.string.str_refer_a_friend).toLowerCase(Locale.ROOT))) {
                if (!((Activity) context).isDestroyed()) {
                    ((BaseActivity) context).referAFriend();
                }
                return;
            }

            if (!campaignModel.url.startsWith("http")) {
                return;
            }
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(campaignModel.url));
            context.startActivity(browserIntent);
        });
    }

    @Override
    public int getItemCount() {
        return campaignModels.size();
    }
}

