package com.luta.carbon.calculator.adapters;

import static com.luta.carbon.calculator.utils.Commons.getLevel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.AnswersScreen;
import com.luta.carbon.calculator.activities.OtherUserProfileScreen;
import com.luta.carbon.calculator.activities.TrendingHashTagQuestions;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.models.ReportUserModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tylersuehr.socialtextview.SocialTextView;

import java.util.ArrayList;
import java.util.Calendar;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterFeedQAndA extends RecyclerView.Adapter<AdapterFeedQAndA.MyViewHolder> {

    private final Context context;
    public ArrayList<QuestionModel> answerModels;
    public ArrayList<UserModel> connectionsList = new ArrayList<>();
    public boolean isFeed;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private final CircleImageView userImageview;
        private final TextView userNameTextView;
        private final TextView timeTextView;
        private final TextView designationTextView;
        private SocialTextView descriptionTextView;
        private final TextView viewTextView;
        private final TextView likeCountTextView;
        private final TextView dislikeCountTextView;
        private final TextView commentTextView;
        private final ImageView likeImageView;
        private final ImageView dislikeImageView;
        private final RoundedImageView imageView1;
        private final RoundedImageView imageView2;
        private final LinearLayout imagesLinear;
        private final ConstraintLayout constraint;
        private final RelativeLayout connectionView;
        private final RelativeLayout relativeLayout;
        private final RecyclerView recyclerView;
        private final ImageView shareImageView;
        private final ImageView playImageView1;
        private final ImageView playImageView2;
        private final ImageView blockUser;
        private final RoundedImageView textCountView;
        private final TextView imagesCountTextView;

        MyViewHolder(View view) {
            super(view);
            userImageview = view.findViewById(R.id.userImageview);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            designationTextView = view.findViewById(R.id.designationTextView);
            timeTextView = view.findViewById(R.id.timeTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            likeImageView = view.findViewById(R.id.likeImageView);
            dislikeImageView = view.findViewById(R.id.dislikeImageView);
            viewTextView = view.findViewById(R.id.viewTextView);
            likeCountTextView = view.findViewById(R.id.likeCountTextView);
            dislikeCountTextView = view.findViewById(R.id.dislikeCountTextView);
            commentTextView = view.findViewById(R.id.commentTextView);
            imageView1 = view.findViewById(R.id.imageView1);
            imageView2 = view.findViewById(R.id.imageView2);
            imagesLinear = view.findViewById(R.id.imagesLinear);
            connectionView = view.findViewById(R.id.connectionView);
            relativeLayout = view.findViewById(R.id.relativeLayout);
            recyclerView = view.findViewById(R.id.recyclerView);
            shareImageView = view.findViewById(R.id.shareImageView);
            textCountView = view.findViewById(R.id.textCountView);
            imagesCountTextView = view.findViewById(R.id.imagesCountTextView);
            playImageView1 = view.findViewById(R.id.playImageView1);
            playImageView2 = view.findViewById(R.id.playImageView2);
            constraint = view.findViewById(R.id.constraint);
            blockUser = view.findViewById(R.id.blockUser);
        }
    }

    public AdapterFeedQAndA(Context context, ArrayList<QuestionModel> answerModels) {
        this.context = context;
        this.answerModels = answerModels;
    }

    public AdapterFeedQAndA(Context context, ArrayList<QuestionModel> answerModels, boolean isFeed) {
        this.context = context;
        this.answerModels = answerModels;
        this.isFeed = isFeed;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_q_and_a_feed, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        QuestionModel questionModel = answerModels.get(position);

        if (position == 1 && isFeed) {
            holder.connectionView.setVisibility(View.VISIBLE);
            holder.relativeLayout.setVisibility(View.GONE);

            AdapterConnections adapterConnections = new AdapterConnections(context, connectionsList);
            holder.recyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
            holder.recyclerView.setAdapter(adapterConnections);
        } else {
            holder.connectionView.setVisibility(View.GONE);
            holder.relativeLayout.setVisibility(View.VISIBLE);

            Glide.with(context).load(questionModel.userModel.profile_image).placeholder(R.drawable.default_user).into(holder.userImageview);

            holder.userNameTextView.setText(questionModel.userModel.full_name);
            holder.designationTextView.setText(getLevel(questionModel.userModel.emulative_score));

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(questionModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            holder.timeTextView.setText(dateStr);

            String text = questionModel.title + "\n" + questionModel.description;
            holder.descriptionTextView.setLinkText(text.trim());

            holder.descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
                if (linkType == 16) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
                    context.startActivity(browserIntent);
                } else if (linkType == 1) {
                    Intent intent = new Intent(context, TrendingHashTagQuestions.class);
                    intent.putExtra("hashtag", matchedText);
                    context.startActivity(intent);
                }
            });

            holder.descriptionTextView.setOnClickListener(view -> {
                Intent intent = new Intent(context, AnswersScreen.class);
                intent.putExtra("questionModel", questionModel);
                intent.putExtra("questionId", questionModel.id);
                ((Activity) context).startActivityForResult(intent, 112);
            });

            holder.viewTextView.setText(questionModel.viewCount + " views");
            holder.likeCountTextView.setText(String.valueOf(questionModel.likeCount));
            holder.dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
            holder.commentTextView.setText(String.valueOf(questionModel.replyCount));

            if (questionModel.MediaPostInfo.size() > 0) {
                holder.constraint.setVisibility(View.VISIBLE);
                holder.imagesLinear.setVisibility(View.VISIBLE);
                Glide.with(context).load(questionModel.MediaPostInfo.get(0).media_url).into(holder.imageView1);

                if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")) {
                    holder.playImageView1.setVisibility(View.VISIBLE);
                } else {
                    holder.playImageView1.setVisibility(View.GONE);
                }

                holder.imageView2.setVisibility(View.VISIBLE);

                if (questionModel.MediaPostInfo.size() > 1) {
                    Glide.with(context).load(questionModel.MediaPostInfo.get(1).media_url).into(holder.imageView2);
                    if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")) {
                        holder.playImageView2.setVisibility(View.VISIBLE);
                    } else {
                        holder.playImageView2.setVisibility(View.GONE);
                    }
                } else {
                    holder.imagesLinear.setWeightSum(1);
                    holder.imagesLinear.invalidate();
                    holder.imageView2.setVisibility(View.GONE);
                }

                if (questionModel.MediaPostInfo.size() > 2) {
                    holder.textCountView.setVisibility(View.VISIBLE);
                    holder.imagesCountTextView.setVisibility(View.VISIBLE);
                    holder.imagesCountTextView.setText("+" + (questionModel.MediaPostInfo.size() - 2));
                } else {
                    holder.textCountView.setVisibility(View.GONE);
                    holder.imagesCountTextView.setVisibility(View.GONE);
                }
            } else {
                holder.constraint.setVisibility(View.GONE);
                holder.imagesLinear.setVisibility(View.GONE);
            }
        }

        if (questionModel.isLikeByYou == 1) {
            holder.likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appGreen)));
        } else {
            holder.likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
        }

        if (questionModel.isDisLikeByYou == 1) {
            holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appGreen)));
        } else {
            holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
        }

        holder.userImageview.setOnClickListener(view -> {
            Intent intent = new Intent(context, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            context.startActivity(intent);
        });

        holder.userNameTextView.setOnClickListener(view -> {
            Intent intent = new Intent(context, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            context.startActivity(intent);
        });

        holder.designationTextView.setOnClickListener(view -> {
            Intent intent = new Intent(context, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            context.startActivity(intent);
        });

        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, AnswersScreen.class);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("questionId", questionModel.id);
            ((Activity) context).startActivityForResult(intent, 112);
        });

        holder.likeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (questionModel.isLikeByYou == 1) {
                status = 1;
                answerModels.get(position).isLikeByYou = 0;
                answerModels.get(position).likeCount = answerModels.get(position).likeCount - 1;
            } else {
                answerModels.get(position).isLikeByYou = 1;
                answerModels.get(position).likeCount = answerModels.get(position).likeCount + 1;
            }

            if (questionModel.isDisLikeByYou == 1) {
                answerModels.get(position).dislikeCount = answerModels.get(position).dislikeCount - 1;
                answerModels.get(position).isDisLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        holder.likeCountTextView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (questionModel.isLikeByYou == 1) {
                status = 1;
                answerModels.get(position).isLikeByYou = 0;
                answerModels.get(position).likeCount = answerModels.get(position).likeCount - 1;
            } else {
                answerModels.get(position).isLikeByYou = 1;
                answerModels.get(position).likeCount = answerModels.get(position).likeCount + 1;
            }

            if (questionModel.isDisLikeByYou == 1) {
                answerModels.get(position).dislikeCount = answerModels.get(position).dislikeCount - 1;
                answerModels.get(position).isDisLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        holder.dislikeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 2;
            if (questionModel.isDisLikeByYou == 1) {
                status = 1;
                answerModels.get(position).isDisLikeByYou = 0;
                answerModels.get(position).dislikeCount = answerModels.get(position).dislikeCount - 1;
            } else {
                answerModels.get(position).isDisLikeByYou = 1;
                answerModels.get(position).dislikeCount = answerModels.get(position).dislikeCount + 1;
            }

            if (questionModel.isLikeByYou == 1) {
                answerModels.get(position).likeCount = answerModels.get(position).likeCount - 1;
                answerModels.get(position).isLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        holder.blockUser.setOnClickListener(view -> {
            showAlert(questionModel);
        });

        holder.shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description, questionModel.fkUserId));
    }

    @Override
    public int getItemCount() {
        return answerModels.size();
    }

    public interface LikeApi {
        void likeApi(int status, int post_id, int likeType);
    }

    private void showAlert(QuestionModel questionModel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage("Are you sure you want to report this post as inappropriate?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();

                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    ReportUserModel reportUserModel = new ReportUserModel(0, "1", questionModel.id, questionModel.fkUserId, userId);
                    ((BaseActivity)context).reportpost(context, reportUserModel, "reportPost");
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}