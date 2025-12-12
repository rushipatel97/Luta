package com.luta.trees.adapters;

import static com.luta.trees.utils.Commons.filter;
import static com.luta.trees.utils.MentionParser.parseMentions;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.activities.VideoScreen;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.MentionParser;
import com.luta.trees.weisetechsocialtextview.WeisetechSocialTextView;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterComments extends RecyclerView.Adapter<AdapterComments.MyViewHolder> {

    private final Context context;
    private final ArrayList<AnswerModel> models;
    private int fk_answer_id = 0;
    private int fk_question_id = 0;
    private int selectedQuestionId = -1;


    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView userNameTextView;
        private final TextView designationTextView;
        private WeisetechSocialTextView descriptionTextView;
        private final TextView likeCountTextView;
        private final TextView dislikeCountTextView;
        private final TextView commentTextView;
        private final TextView repliesCountTextView;
        private final CircleImageView userImageview;
        private final ImageView dislikeImageView;
        private final ImageView likeImageView;
        private final ImageView commentImageView;
        private final ImageView moreImageView;
        private final RoundedImageView mediaImageView;
        private final RecyclerView replyRecyclerView;
        private final ImageView playImageView1;

        MyViewHolder(View view) {
            super(view);
            userNameTextView = view.findViewById(R.id.userNameTextView);
            userImageview = view.findViewById(R.id.userImageview);
            designationTextView = view.findViewById(R.id.designationTextView);
            descriptionTextView = view.findViewById(R.id.descriptionTextView);
            likeCountTextView = view.findViewById(R.id.likeCountTextView);
            dislikeCountTextView = view.findViewById(R.id.dislikeCountTextView);
            commentTextView = view.findViewById(R.id.commentTextView);
            dislikeImageView = view.findViewById(R.id.dislikeImageView);
            likeImageView = view.findViewById(R.id.likeImageView);
            commentImageView = view.findViewById(R.id.commentImageView);
            moreImageView = view.findViewById(R.id.moreImageView);
            replyRecyclerView = view.findViewById(R.id.replyRecyclerView);
            mediaImageView = view.findViewById(R.id.mediaImageView);
            repliesCountTextView = view.findViewById(R.id.repliesCountTextView);
            playImageView1 = view.findViewById(R.id.playImageView1);
        }
    }

    public AdapterComments(Context context, ArrayList<AnswerModel> models, int selectedNotificationId) {
        this.context = context;
        this.models = models;
        this.selectedQuestionId = selectedNotificationId;
    }

    public AdapterComments(Context context, ArrayList<AnswerModel> models, int fk_answer_id, int fk_question_id) {
        this.context = context;
        this.models = models;
        this.fk_answer_id = fk_answer_id;
        this.fk_question_id = fk_question_id;
    }
    public List<AnswerModel> getCommentList() {
        return models;
    }
    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_comments_v1, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        AnswerModel model = models.get(position);
        /*if(selectedQuestionId != -1 && model.id == selectedQuestionId){
            holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.appColor));
        }else{
            holder.itemView.setBackgroundColor(context.getResources().getColor(R.color.white));
        }*/
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                holder.descriptionTextView.setUrlColor(backgroundColor);
            }
        }
        Glide.with(context).load(model.userModel.profile_image).placeholder(R.drawable.default_user).into(holder.userImageview);
        holder.userImageview.setOnClickListener(view -> Commons.displayImage(context, model.userModel.profile_image));

        holder.userNameTextView.setText(model.userModel.full_name);

        CharSequence dateStr = DateUtils.getRelativeTimeSpanString(model.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
        holder.designationTextView.setText(dateStr);

        int color = ContextCompat.getColor(context, R.color.blue1);
        if (model.answer.contains("@")) {
            List<MentionParser.Mention> mentions = parseMentions(model.answer);
/*
            if (!mentions.isEmpty()) {
                SpannableStringBuilder builder = new SpannableStringBuilder();
                for (MentionParser.Mention m : mentions) {
                    System.out.println("Text3 Mentions:"+m.attributeName+" "+m.attributeValue+" "+m.innerText+" "+m.afterText);

                    if (!m.beforeText.isEmpty()) {
                        int startAfter = builder.length();
                        builder.append(m.beforeText);
                        int endAfter = builder.length();
                        builder.append(" ");

                        builder.setSpan(
                                new ForegroundColorSpan(Color.parseColor("#353635")),
                                startAfter, endAfter,
                                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        );
                    }
                    int startInner = builder.length();
                    builder.append(m.innerText);
                    int endInner = builder.length();

                    builder.setSpan(
                            new ForegroundColorSpan(color),
                            startInner, endInner,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    );

                    if (!m.afterText.isEmpty()) {
                        builder.append(" ");
                        int startAfter = builder.length();
                        builder.append(m.afterText);
                        int endAfter = builder.length();

                        builder.setSpan(
                                new ForegroundColorSpan(Color.parseColor("#353635")),
                                startAfter, endAfter,
                                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        );
                    }
                }
                holder.descriptionTextView.setText(builder);
            }
*/
            SpannableStringBuilder builder = new SpannableStringBuilder();
            if (!mentions.isEmpty()) {

                int lastEnd = 0;

                for (MentionParser.Mention m : mentions) {
                    // Add text before current <u> (unformatted)
                    int mentionStart = model.answer.indexOf("<u " + m.attributeName + "=\"" + m.attributeValue + "\">" + m.innerText + "</u>", lastEnd);
                    if (mentionStart > lastEnd) {
                        String before = model.answer.substring(lastEnd, mentionStart);
                        builder.append(before).append(" ");
                    }

                    // Add the mention with color span
                    int start = builder.length();
                    builder.append(m.innerText).append(" ");
                    int end = builder.length();
                    builder.setSpan(
                            new ForegroundColorSpan(color),
                            start, end,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    );

                    // Update lastEnd after this mention
                    lastEnd = mentionStart + ("<u " + m.attributeName + "=\"" + m.attributeValue + "\">" + m.innerText + "</u>").length();
                }

                // Append remaining text after last mention
                if (lastEnd < model.answer.length()) {
                    String tail = model.answer.substring(lastEnd);
                    builder.append(tail).append(" ");
                }
            } else {
                builder.append(model.answer);
                int fullLen = builder.length();
                if (fullLen > 0) {
                    builder.setSpan(
                            new ForegroundColorSpan(Color.parseColor("#352523")),
                            0, fullLen,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    );
                }
                Pattern mentionPattern = Pattern.compile("@\\w+");
                Matcher matcher = mentionPattern.matcher(model.answer);
                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    if (start >= 0 && end <= builder.length()) {
                        builder.setSpan(
                                new ForegroundColorSpan(color),
                                start, end,
                                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                        );
                    }
                }

            }
            holder.descriptionTextView.setText(builder);
            //setTextView(holder.descriptionTextView, comment, ss1, ss);
        } else {
            //holder.descriptionTextView.setText(model.answer);

            holder.descriptionTextView.setLinkText(model.answer.trim());
            holder.descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
                if (linkType == 16) {
                    if (matchedText.startsWith("http")) {
                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
                        context.startActivity(browserIntent);
                    }
                } else if (linkType == 1) {
                    Intent intent = new Intent(context, TrendingHashTagQuestions.class);
                    intent.putExtra("hashtag", matchedText);
                    context.startActivity(intent);
                }
            });
        }

        holder.likeCountTextView.setText(String.valueOf(model.likeCount));
        holder.dislikeCountTextView.setText(String.valueOf(model.dislikeCount));
        holder.commentTextView.setText(String.valueOf(model.replyCount));

        if (model.isLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                    holder.likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    holder.likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
            } else {
                holder.likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
            }
            holder.likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new_filled));
        } else {
            holder.likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
            holder.likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new));
        }

        if (model.isDisLikeByYou == 1) {
            holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
        } else {
            holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
        }

        if (fk_question_id > 0) {
            holder.repliesCountTextView.setVisibility(View.GONE);
        } else {
            if (model.replyCount > 0) {
                holder.repliesCountTextView.setVisibility(View.VISIBLE);
            } else {
                holder.repliesCountTextView.setVisibility(View.GONE);
            }
        }

        if (model.MediaPostInfo.size() > 0) {
            holder.mediaImageView.setVisibility(View.VISIBLE);
            Glide.with(context).load(model.MediaPostInfo.get(0).media_url).into(holder.mediaImageView);
            if (model.MediaPostInfo.get(0).media_type != null && model.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")) {
                holder.playImageView1.setVisibility(View.VISIBLE);
            } else {
                holder.playImageView1.setVisibility(View.GONE);
            }
            holder.mediaImageView.setOnClickListener(view -> {

                if (holder.playImageView1.getVisibility() == View.VISIBLE) {
                    Intent intent = new Intent(context, VideoScreen.class);
                    intent.putExtra("url", model.MediaPostInfo.get(0).media_url);
                    context.startActivity(intent);
                } else {
                    Commons.displayImage(context, model.MediaPostInfo.get(0).media_url);
                }
            });
        } else {
            holder.mediaImageView.setVisibility(View.GONE);
        }

        holder.userImageview.setOnClickListener(view -> {
            if (model.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", model.userModel.id);
                context.startActivity(intent);
            }
        });

        holder.userNameTextView.setOnClickListener(view -> {
            if (model.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", model.userModel.id);
                context.startActivity(intent);
            }
        });

        holder.repliesCountTextView.setOnClickListener(view -> {
            ReplyComment replyComment = (ReplyComment) context;
            replyComment.commentReply(model.id, model.userModel.full_name, position, model.userModel, holder.commentTextView, holder, false);
        });

        holder.likeImageView.setOnClickListener(view -> {

            int status = 0;
            if (model.isLikeByYou == 1) {
                status = 1;
                models.get(position).isLikeByYou = 0;
                models.get(position).likeCount = models.get(position).likeCount - 1;
            } else {
                models.get(position).isLikeByYou = 1;
                models.get(position).likeCount = models.get(position).likeCount + 1;
            }

            if (model.isDisLikeByYou == 1) {
                models.get(position).dislikeCount = models.get(position).dislikeCount - 1;
                models.get(position).isDisLikeByYou = 0;
            }

            LikeApiAnswer likeApi = (LikeApiAnswer) context;
            likeApi.likeApi(status, model.id, 1);

            notifyDataSetChanged();
        });

        holder.dislikeImageView.setOnClickListener(view -> {

            int status = 2;
            if (model.isDisLikeByYou == 1) {
                status = 1;
                models.get(position).isDisLikeByYou = 0;
                models.get(position).dislikeCount = models.get(position).dislikeCount - 1;
            } else {
                models.get(position).isDisLikeByYou = 1;
                models.get(position).dislikeCount = models.get(position).dislikeCount + 1;
            }

            if (model.isLikeByYou == 1) {
                models.get(position).likeCount = models.get(position).likeCount - 1;
                models.get(position).isLikeByYou = 0;
            }

            LikeApiAnswer likeApi = (LikeApiAnswer) context;
            likeApi.likeApi(status, model.id, 1);

            notifyDataSetChanged();
        });

        holder.commentImageView.setOnClickListener(view -> {
            ReplyComment replyComment = (ReplyComment) context;
            replyComment.commentReply(fk_answer_id > 0 ? fk_answer_id : model.id, model.userModel.full_name, position, model.userModel, holder.commentTextView, holder, true);
        });

        holder.commentTextView.setOnClickListener(view -> {
            ReplyComment replyComment = (ReplyComment) context;
            replyComment.commentReply(fk_answer_id > 0 ? fk_answer_id : model.id, model.userModel.full_name, position, model.userModel, holder.commentTextView, holder, true);
        });

        holder.moreImageView.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            PopupMenu popup = new PopupMenu(context, holder.moreImageView);
            if (model.fkUserId == userId) {
                popup.getMenuInflater().inflate(R.menu.popup_report_mine, popup.getMenu());
            } else {
                popup.getMenuInflater().inflate(R.menu.popup_report, popup.getMenu());
            }

            popup.setOnMenuItemClickListener(item -> {

                if (item.getItemId() == R.id.edit) {
                    /*Intent intent = new Intent(context, ReplyScreen.class);
                    intent.putExtra("answerModel", model);
                    intent.putExtra("isEdit", true);
                    intent.putExtra("isReply", fk_answer_id > 0);
                    if (fk_answer_id > 0) {
                        intent.putExtra("fkParentAnswerId", fk_answer_id);
                    } else {
                        intent.putExtra("fkParentAnswerId", 0);
                    }
                    context.startActivity(intent);*/
                    OnEditAnswerListener editAnswer = (OnEditAnswerListener) context;
                    editAnswer.onEditAnswer(model, true, fk_answer_id > 0, fk_answer_id > 0 ? fk_answer_id : 0);

                } else if (item.getItemId() == R.id.delete) {
                    DeleteAnswer deleteAnswer = (DeleteAnswer) context;
                    deleteAnswer.deleteAnswe(model.id);
                } else {
                    ReportUser reportUser = (ReportUser) context;
                    reportUser.report(model.userModel.id, model.id);
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public interface LikeApiAnswer {
        void likeApi(int status, int post_id, int likeType);
    }

    public interface ReplyComment {
        void commentReply(int id, String username, int position, UserModel user, TextView textView, MyViewHolder holder, boolean isReply);
    }

    public interface DeleteAnswer {
        void deleteAnswe(int id);
    }

    public interface OnEditAnswerListener {
        void onEditAnswer(AnswerModel model, boolean isEdit, boolean isReply, int fkParentAnswerId);
    }
    private void setTextView(TextView textView, String s, List<String> tag, final List<String> username) {
        SpannableString ss = new SpannableString(s);
        for (int j = 0; j < tag.size(); j++) {
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(@NonNull View textView) {
                    /*Intent newintent = new Intent(context, OtherUserProfileScreen.class);
                    newintent.putExtra("userId", username.get(finalJ));
                    context.startActivity(newintent);*/
                }

                @Override
                public void updateDrawState(@NonNull TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }
            };

            if (j != 0) {
                int counter2 = 0;
                for (int idx = 0; (idx = s.indexOf(tag.get(j), idx)) >= 0; idx++) {
                    counter2++;
                }
                List<Integer> integers = filter(tag.get(j), tag);
                if (counter2 > 1 && integers.size() > 1 && integers.get(0) != j) {
                    int start = s.indexOf(tag.get(j), s.lastIndexOf(tag.get(j)));
                    int end = start + tag.get(j).length();

                    if (end > start) {
                        ss.setSpan(clickableSpan, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    }
                } else {
                    int start = s.indexOf(tag.get(j));
                    int end = start + tag.get(j).length();
                    if (end > start) {
                        ss.setSpan(clickableSpan, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    }
                }
            } else {
                int start = s.indexOf(tag.get(j));
                int end = start + tag.get(j).length();
                if (end > start) {
                    ss.setSpan(clickableSpan, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                }
            }
        }
        Log.d("SS=>", ss.toString());
        textView.setText(ss);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(context.getResources().getColor(R.color.blue1));
    }

    public interface ReportUser {
        void report(int userId, int post_id);
    }

    public void setAdapter(ArrayList<AnswerModel> answerModels, int fkAnswerId, int questionId, MyViewHolder holder) {

        holder.replyRecyclerView.setVisibility(View.VISIBLE);

        AdapterComments adapterQAndA = new AdapterComments(context, answerModels, fkAnswerId, questionId);
        holder.replyRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        holder.replyRecyclerView.setAdapter(adapterQAndA);
    }
}