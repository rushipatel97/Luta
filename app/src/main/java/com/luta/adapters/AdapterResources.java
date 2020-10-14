package com.luta.adapters;

import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.activities.WebViewActivity;
import com.luta.models.DealsModel;
import com.luta.models.NewsLetterModel;

import java.util.ArrayList;

public class AdapterResources extends RecyclerView.Adapter<AdapterResources.MyViewHolder> {

    private Context context;
    private ArrayList<DealsModel> newsLetterModels;

    static class MyViewHolder extends RecyclerView.ViewHolder {

        private ImageView imageView;
/*        private TextView titleOne;
        private TextView textView2;*/

        MyViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.imageView);
/*            titleOne = view.findViewById(R.id.titleOne);
            textView2 = view.findViewById(R.id.textView2);*/
        }
    }

    public AdapterResources(Context context, ArrayList<DealsModel> newsLetterModels) {
        this.context = context;
        this.newsLetterModels = newsLetterModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_resource, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        DealsModel newsLetterModel = newsLetterModels.get(position);

        /*holder.textView2.setText(Html.fromHtml(newsLetterModel.short_description));
        holder.titleOne.setText(newsLetterModel.newsletter_title);*/
        Glide.with(context).load(newsLetterModel.banner_image_url).into(holder.imageView);

        holder.imageView.setOnClickListener(view -> {
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra("url", newsLetterModel.redirection_url);
            intent.putExtra("webview", 5);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return newsLetterModels.size();
    }
}

