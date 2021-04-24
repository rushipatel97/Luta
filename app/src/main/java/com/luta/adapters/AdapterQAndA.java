package com.luta.adapters;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.activities.ReplyScreen;
import com.luta.models.AnswerModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

import static com.luta.utils.Commons.getDateString;

public class AdapterQAndA extends RecyclerView.Adapter<AdapterQAndA.MyViewHolder> {

    private Context context;
    private ArrayList<AnswerModel> answerModels;
    private int fkAnswerId = 0;
    private int questionId = 0;
    private boolean isReply;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private CircleImageView userImageView;
        private ImageView upicon;
        private TextView userNameText;
        private TextView dateTextView;
        private TextView viewReplyText;
        private TextView answerText;
        private TextView likeCountText;
        private ImageView replyText;
        private RelativeLayout upvoteRelative;
        private RecyclerView replyRecyclerView;

        MyViewHolder(View view) {
            super(view);
            userImageView = view.findViewById(R.id.userImageView);
            userNameText = view.findViewById(R.id.userNameText);
            dateTextView = view.findViewById(R.id.userNameText1);
            answerText = view.findViewById(R.id.dateTimeText1);
            likeCountText = view.findViewById(R.id.replyCountText);
            upicon = view.findViewById(R.id.upicon);
            replyText = view.findViewById(R.id.notificatnIcon);
            upvoteRelative = view.findViewById(R.id.upvoteRelative);
            viewReplyText = view.findViewById(R.id.viewReplyText);
            replyRecyclerView = view.findViewById(R.id.replyRecyclerView);
        }
    }

    public AdapterQAndA(Context context, ArrayList<AnswerModel> answerModels) {
        this.context = context;
        this.answerModels = answerModels;
    }

    public AdapterQAndA(Context context, ArrayList<AnswerModel> answerModels, boolean isReply, int fkAnswerId, int questionId) {
        this.context = context;
        this.answerModels = answerModels;
        this.questionId = questionId;
        this.isReply = isReply;
        this.fkAnswerId = fkAnswerId;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_q_and_a, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        AnswerModel answerModel = answerModels.get(position);

        Glide.with(context).load(answerModel.userModel.profile_image)
                .placeholder(R.drawable.default_user).into(holder.userImageView);
        holder.dateTextView.setText(getDateString(answerModel.createdtimestamp));
        holder.userNameText.setText(answerModel.userModel.username);
        holder.answerText.setText(answerModel.answer);
        holder.likeCountText.setText(String.valueOf(answerModel.likeCount));

        if (answerModel.isLikeByYou == 1) {
            holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else {
            holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9E9E9E")));
        }

        holder.replyText.setOnClickListener(view -> {
            Intent intent = new Intent(context, ReplyScreen.class);
            intent.putExtra("answerModel", answerModel);
            intent.putExtra("fkParentAnswerId", fkAnswerId);
            context.startActivity(intent);
        });

        holder.upvoteRelative.setOnClickListener(view -> {
            if (answerModel.isLikeByYou == 1) {
                answerModel.isLikeByYou = 0;
                answerModel.likeCount = answerModel.likeCount - 1;
                holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9E9E9E")));
            } else {
                answerModel.isLikeByYou = 1;
                answerModel.likeCount = answerModel.likeCount + 1;
                holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
            }

            holder.likeCountText.setText(String.valueOf(answerModel.likeCount));

            LikeAnswer likeAnswer = (LikeAnswer) context;
            likeAnswer.sendId(answerModel.isLikeByYou, answerModel.id);
        });

        if (!isReply && answerModel.replyCount > 0) {
            holder.viewReplyText.setVisibility(View.VISIBLE);
        } else {
            holder.viewReplyText.setVisibility(View.GONE);
        }

        holder.viewReplyText.setOnClickListener(view -> {
            GetAnswers getAnswers = (GetAnswers) context;
            getAnswers.sendId(answerModel.id, true, answerModel.fkQuestionId, holder);
        });
    }

    @Override
    public int getItemCount() {
        return answerModels.size();
    }

    public interface LikeAnswer {
        void sendId(int likeBool, int postId);
    }

    public interface GetAnswers {
        void sendId(int answerId, boolean isReply, int questionId, MyViewHolder holder);
    }

    public void setAdapter(ArrayList<AnswerModel> answerModels, boolean isReply, int fkAnswerId, int questionId, MyViewHolder holder) {

        holder.replyRecyclerView.setVisibility(View.VISIBLE);

        AdapterQAndA adapterQAndA = new AdapterQAndA(context, answerModels);
        holder.replyRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        holder.replyRecyclerView.setAdapter(adapterQAndA);
        holder.replyRecyclerView.setAdapter(adapterQAndA);
    }
}