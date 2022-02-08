package com.luta.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.models.AnswerModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterFeedQAndA extends RecyclerView.Adapter<AdapterFeedQAndA.MyViewHolder> {

    private Context context;
    public ArrayList<AnswerModel> answerModels;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private CircleImageView userImageview;
        private TextView titleTextView;
        private TextView timeTextView;
        private TextView descriptionTextView;
        private TextView likesCountTextView;
        private TextView commentsCountTextView;
        private ImageView likeImageView;
        private ImageView commentImageView;

        MyViewHolder(View view) {
            super(view);
            userImageview = view.findViewById(R.id.userImageView);
            titleTextView = view.findViewById(R.id.titleTextView);
            timeTextView = view.findViewById(R.id.timeTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            likesCountTextView = view.findViewById(R.id.likesCountTextView);
            commentsCountTextView = view.findViewById(R.id.commentsCountTextView);
            likeImageView = view.findViewById(R.id.likeImageView);
            commentImageView = view.findViewById(R.id.commentImageView);
        }
    }

    public AdapterFeedQAndA(Context context, ArrayList<AnswerModel> answerModels) {
        this.context = context;
        this.answerModels = answerModels;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_q_and_a_feed, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
    }

    @Override
    public int getItemCount() {
        return answerModels.size();
    }
}