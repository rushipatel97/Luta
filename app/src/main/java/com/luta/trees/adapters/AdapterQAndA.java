package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.getDateString;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Log;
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
import com.luta.trees.R;
import com.luta.trees.activities.ReplyScreen;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterQAndA extends RecyclerView.Adapter<AdapterQAndA.MyViewHolder> {

    private Context context;
    private String title;
    private MyViewHolder holder;
    public ArrayList<AnswerModel> answerModels;
    public int followingUserId = 0;
    public boolean isFollow;
    private int fkAnswerId = 0;
    private int questionId = 0;
    private boolean isReply;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private CircleImageView userImageView;
        //private ImageView shareIcon;
        private ImageView upicon;
        private TextView userNameText;
        private TextView dateTextView;
        private TextView viewReplyText;
        private TextView answerText;
        private TextView likeCountText;
        private TextView editText;
        private TextView followUnfollow;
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
            //shareIcon = view.findViewById(R.id.shareIcon);
            replyText = view.findViewById(R.id.notificatnIcon);
            upvoteRelative = view.findViewById(R.id.upvoteRelative);
            viewReplyText = view.findViewById(R.id.viewReplyText);
            replyRecyclerView = view.findViewById(R.id.replyRecyclerView);
            editText = view.findViewById(R.id.editText);
            followUnfollow = view.findViewById(R.id.followUnfollow);
        }
    }

    public AdapterQAndA(Context context, ArrayList<AnswerModel> answerModels, String title) {
        this.context = context;
        this.answerModels = answerModels;
        this.title = title;
    }

    public AdapterQAndA(Context context, ArrayList<AnswerModel> answerModels, boolean isReply, int fkAnswerId, int questionId, String title,
                        MyViewHolder holder) {
        this.context = context;
        this.answerModels = answerModels;
        this.questionId = questionId;
        this.isReply = isReply;
        this.fkAnswerId = fkAnswerId;
        this.title = title;
        this.holder = holder;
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
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        Glide.with(context).load(answerModel.userModel.profile_image)
                .placeholder(R.drawable.default_user).into(holder.userImageView);
        holder.dateTextView.setText(getDateString(answerModel.createdtimestamp));
        holder.userNameText.setText(answerModel.userModel.full_name);
        holder.answerText.setText(answerModel.answer);
        holder.likeCountText.setText(String.valueOf(answerModel.likeCount));

        if (answerModel.isLikeByYou == 1) {
            holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else {
            holder.upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9E9E9E")));
        }

        if (userId == answerModel.userModel.id) {
            holder.followUnfollow.setVisibility(View.GONE);
        } else {
            holder.followUnfollow.setVisibility(View.VISIBLE);
        }

        setFollowUnfollow(holder, answerModel);
        AdapterQAndA addReceiptsAdapter = (AdapterQAndA) holder.replyRecyclerView.getAdapter();
        if (addReceiptsAdapter != null) {
            setAdapterFollow(addReceiptsAdapter, followingUserId, isFollow);
        } else {
            Log.d("Perform", "Nothing");
        }

        holder.followUnfollow.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(context, context.getString(R.string.login_first_t), false);
                return;
            }
            boolean followUnfollow = false;
            if (answerModel.userModel.isFollowingByYou == 0) {
                answerModel.userModel.isFollowingByYou = 1;
                followUnfollow = true;
            } else {
                answerModel.userModel.isFollowingByYou = 0;
            }
            setFollowUnfollow(holder, answerModel);

            FollowUnfollow followUnfollowInt = (FollowUnfollow) context;
            followUnfollowInt.sendFollow(answerModel.userModel.id, followUnfollow, isReply, this);
        });

        /*holder.shareIcon.setOnClickListener(view -> {
            if (isReply) {
                ((QAndAListing) context).createDynamicLink(answerModel.fkQuestionId, answerModel.fkParentAnswerId, answerModel.id, title + " has this helpful answer.");
            } else {
                ((QAndAListing) context).createDynamicLink(answerModel.fkQuestionId, answerModel.id, 0, title + " has this helpful reply.");
            }
        });*/

        holder.replyText.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(context, context.getResources().getString(R.string.str_please_login_first), false);
                return;
            }

            if (isReply) {
                GetAnswers getAnswers = (GetAnswers) context;
                getAnswers.sendId(answerModel.fkParentAnswerId, true, answerModel.fkQuestionId, this.holder, true);
            }

            Intent intent = new Intent(context, ReplyScreen.class);
            intent.putExtra("answerModel", answerModel);
            intent.putExtra("isReply", isReply);
            if (isReply) {
                intent.putExtra("fkParentAnswerId", fkAnswerId);
            } else {
                intent.putExtra("fkParentAnswerId", answerModel.id);
            }

            ((Activity) context).startActivityForResult(intent, 123);
        });

        holder.upvoteRelative.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(context, context.getResources().getString(R.string.str_please_login_first), false);
                return;
            }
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
            likeAnswer.sendId(answerModel.isLikeByYou, answerModel.id, "1");
        });

        if (!isReply && answerModel.replyCount > 0) {
            holder.viewReplyText.setVisibility(View.VISIBLE);
        } else {
            holder.viewReplyText.setVisibility(View.GONE);
        }

        if (userId == answerModel.userModel.id) {
            holder.editText.setVisibility(View.VISIBLE);
        } else {
            holder.editText.setVisibility(View.GONE);
        }

        holder.editText.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(context, context.getResources().getString(R.string.str_please_login_first), false);
                return;
            }
            if (isReply) {
                GetAnswers getAnswers = (GetAnswers) context;
                getAnswers.sendId(answerModel.fkParentAnswerId, true, answerModel.fkQuestionId, this.holder, true);
            }

            Intent intent = new Intent(context, ReplyScreen.class);
            intent.putExtra("isEdit", true);
            intent.putExtra("answerModel", answerModel);
            intent.putExtra("isReply", isReply);
            if (isReply) {
                intent.putExtra("fkParentAnswerId", fkAnswerId);
            } else {
                intent.putExtra("fkParentAnswerId", 0);
            }
            ((Activity) context).startActivityForResult(intent, 123);
        });

        holder.viewReplyText.setOnClickListener(view -> {
            GetAnswers getAnswers = (GetAnswers) context;
            getAnswers.sendId(answerModel.id, true, answerModel.fkQuestionId, holder, false);
        });
    }

    @Override
    public int getItemCount() {
        return answerModels.size();
    }

    public interface LikeAnswer {
        void sendId(int likeBool, int postId, String like_type);
    }

    public interface GetAnswers {
        void sendId(int answerId, boolean isReply, int questionId, MyViewHolder holder, boolean onlyOpen);
    }

    public interface FollowUnfollow {
        void sendFollow(int userId, boolean isFollow, boolean isReply, AdapterQAndA adapterQAndA);
    }

    public void setAdapter(ArrayList<AnswerModel> answerModels, boolean isReply, int fkAnswerId, int questionId, MyViewHolder holder, String title) {

        holder.replyRecyclerView.setVisibility(View.VISIBLE);

        AdapterQAndA adapterQAndA = new AdapterQAndA(context, answerModels, isReply, fkAnswerId, questionId, title, holder);
        holder.replyRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        holder.replyRecyclerView.setAdapter(adapterQAndA);
    }

    private void setFollowUnfollow(MyViewHolder holder, AnswerModel answerModel) {
        if (answerModel.userModel.isFollowingByYou == 1) {
            holder.followUnfollow.setBackground(context.getResources().getDrawable(R.drawable.edittext_background_selected));
            holder.followUnfollow.setTextColor(context.getResources().getColor(R.color.white));
            holder.followUnfollow.setText(context.getString(R.string.following));
        } else {
            holder.followUnfollow.setBackground(context.getResources().getDrawable(R.drawable.edittext_background));
            holder.followUnfollow.setTextColor(context.getResources().getColor(R.color.black));
            holder.followUnfollow.setText(context.getString(R.string.follow));
        }
    }

    private void setAdapterFollow(AdapterQAndA adapterQAndA, int userId, boolean isFollow) {
        if (adapterQAndA != null && followingUserId != 0) {
            for (int i = 0; i < adapterQAndA.answerModels.size(); i++) {
                if (adapterQAndA.answerModels.get(i).userModel.id == userId) {
                    if (isFollow) {
                        adapterQAndA.answerModels.get(i).userModel.isFollowingByYou = 1;
                    } else {
                        adapterQAndA.answerModels.get(i).userModel.isFollowingByYou = 0;
                    }
                }
            }

            adapterQAndA.isFollow = isFollow;
            adapterQAndA.followingUserId = userId;
            adapterQAndA.notifyDataSetChanged();
        }
    }
}