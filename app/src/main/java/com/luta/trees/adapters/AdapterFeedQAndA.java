package com.luta.trees.adapters;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.trees.utils.Commons.getLevel;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luta.trees.R;
import com.luta.trees.activities.AnswersScreen;
import com.luta.trees.activities.FollowingUnFollowingActivity;
import com.luta.trees.activities.HomeScreen;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.LikeApi;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.weisetechsocialtextview.WeisetechSocialTextView;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.Calendar;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterFeedQAndA extends RecyclerView.Adapter<AdapterFeedQAndA.MyViewHolder> {
    private final Context context;
    public ArrayList<QuestionModel> answerModels;
    public ArrayList<UserModel> connectionsList = new ArrayList<>();
    public boolean isFeed;

    public int pageNumber = 1;
    private LinearLayoutManager mLayoutManager;
    public int pastVisiblesItems, visibleItemCount, totalItemCount = 0;
    public  AdapterConnections adapterConnections;
    public boolean loading = true;
    public int totalitems = 0;

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        private final CircleImageView userImageview;
        private final TextView userNameTextView;
        private final TextView timeTextView;
        private final TextView designationTextView;
        private WeisetechSocialTextView descriptionTextView;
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
        private final ImageView searchImageView;
        private final ImageView playImageView1;
        private final ImageView playImageView2;
        private final ImageView blockUser;
        private final RoundedImageView textCountView;
        private final TextView imagesCountTextView;
        private final View metaDataView;
        private final RoundedImageView metaImageView;
        private final TextView metaTitleTextView;
        private final TextView metaDescriptionTextView;
        private final TextView metaUrlTextView;
        private final ImageView dialog1;
        //private boolean isMetaFound;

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
            searchImageView = view.findViewById(R.id.searchImageView);
            relativeLayout = view.findViewById(R.id.relativeLayout);
            recyclerView = view.findViewById(R.id.recyclerView);
            shareImageView = view.findViewById(R.id.shareImageView);
            textCountView = view.findViewById(R.id.textCountView);
            imagesCountTextView = view.findViewById(R.id.imagesCountTextView);
            playImageView1 = view.findViewById(R.id.playImageView1);
            playImageView2 = view.findViewById(R.id.playImageView2);
            constraint = view.findViewById(R.id.constraint);
            blockUser = view.findViewById(R.id.blockUser);
            metaDataView = view.findViewById(R.id.metaDataView);
            metaImageView = metaDataView.findViewById(R.id.metaImageView);
            metaTitleTextView = metaDataView.findViewById(R.id.metaTitleTextView);
            metaDescriptionTextView = metaDataView.findViewById(R.id.metaDescriptionTextView);
            metaUrlTextView = metaDataView.findViewById(R.id.metaUrlTextView);
            dialog1 = view.findViewById(R.id.dialog1);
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
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                holder.descriptionTextView.setUrlColor(backgroundColor);
            }
        }
        if (questionModel.id == 0 && isFeed) {
            holder.connectionView.setVisibility(View.VISIBLE);
            holder.relativeLayout.setVisibility(View.GONE);

            holder.searchImageView.setOnClickListener(v -> {
                Intent intent = new Intent(context, FollowingUnFollowingActivity.class);
                intent.putExtra("isSearchPeople", true);
                context.startActivity(intent);
            });
                    if (connectionsList.size()==0){
                        holder.connectionView.setVisibility(View.GONE);
                    }else {
                        holder.connectionView.setVisibility(View.VISIBLE);
                    }
                adapterConnections = new AdapterConnections(context, connectionsList);
                mLayoutManager = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false);
                holder.recyclerView.setLayoutManager(mLayoutManager);
                holder.recyclerView.setAdapter(adapterConnections);
                holder.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
                    @Override
                    public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                        if (dx > 0) {
                            visibleItemCount = mLayoutManager.getChildCount();
                            totalItemCount = mLayoutManager.getItemCount();
                            pastVisiblesItems = mLayoutManager.findFirstVisibleItemPosition();

                            loading = totalitems < totalItemCount;
                            if (loading) {
                                if ((visibleItemCount + pastVisiblesItems) >= totalItemCount) {
                                    totalitems = totalItemCount;
                                    loading = false;
                                    pageNumber = pageNumber + 1;

                                    ((HomeScreen) context).usersuggestion(context, pageNumber, "usersuggestionLoadMore");

                                }
                            }
                        }
                    }
                });
        } else {
            holder.connectionView.setVisibility(View.GONE);
            holder.relativeLayout.setVisibility(View.VISIBLE);

            Glide.with(context).load(questionModel.userModel.profile_image).placeholder(R.drawable.default_user).into(holder.userImageview);

            holder.userNameTextView.setText(questionModel.userModel.full_name);
            holder.designationTextView.setText(getLevel(questionModel.userModel.emulative_score, context));
            holder.dialog1.setOnClickListener(view -> showEngagerDialog2());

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

            if (!questionModel.metaUrl.equalsIgnoreCase("") &&
                    !questionModel.metaTitle.equalsIgnoreCase("") &&
                    !questionModel.metaDescription.equalsIgnoreCase("") &&
                    !questionModel.metaImage.equalsIgnoreCase("")) {
                holder.metaTitleTextView.setText(questionModel.metaTitle);
                holder.metaDescriptionTextView.setText(questionModel.metaDescription);
                holder.metaUrlTextView.setText(questionModel.metaUrl);
                Glide.with(context).load(questionModel.metaImage).into(holder.metaImageView);

                holder.metaDataView.setVisibility(View.VISIBLE);
                //new displayMetaData(holder, url).execute();
            } else {
                holder.metaDataView.setVisibility(View.GONE);
            }
            //}

            holder.viewTextView.setText(questionModel.viewCount + context.getResources().getString(R.string.str_views));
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

        if (questionModel.isDisLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                    holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
            } else {
                holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
            }
        } else {
            holder.dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
        }

        holder.userImageview.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
        });

        holder.userNameTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
        });

        holder.designationTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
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

        if (questionModel.isQuestionFlagByYou == 1) {
            holder.blockUser.setImageDrawable(context.getResources().getDrawable(R.drawable.reportred));
        } else {
            holder.blockUser.setImageDrawable(context.getResources().getDrawable(R.drawable.report));
        }

        holder.blockUser.setOnClickListener(view -> {

            if (questionModel.isQuestionFlagByYou == 0) {
                showAlert(questionModel, holder.getAbsoluteAdapterPosition());
            }
        });

        holder.shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description, questionModel.fkUserId));
    }

    @Override
    public int getItemCount() {
        return answerModels.size();
    }

    /*public interface LikeApi {
        void likeApi(int status, int post_id, int likeType);
    }*/

    private void showAlert(QuestionModel questionModel, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(context.getResources().getString(R.string.str_are_you_sure_you_want))
                .setCancelable(false)
                .setPositiveButton(context.getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    questionModel.isQuestionFlagByYou = 1;
                    notifyItemChanged(position);

                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    /*ReportUserModel reportUserModel = new ReportUserModel(0, "1", questionModel.id, questionModel.fkUserId, userId);
                    ((BaseActivity) context).reportpost(context, reportUserModel, "reportPost");*/

                    FlagPostModel flagPostModel = new FlagPostModel(0, userId, questionModel.id, "0");
                    ((BaseActivity) context).flagPost(context, flagPostModel, "reportPost");
                })
                .setNegativeButton(context.getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    /*class displayMetaData extends AsyncTask<Void, Void, Void> {

        private String url = "";
        private String title = "";
        private String descriptionStr = "";
        private String imageUrl = "";
        private MyViewHolder holder;

        public displayMetaData(MyViewHolder holder, String url) {
            this.holder = holder;
            this.url = url;
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                Document document = Jsoup.connect(url).userAgent(UserAgent).get();
                title = document.title();
                System.out.println("src :<<<------>>> " + title);

                Elements description = document.select("meta[name=description]");
                descriptionStr = description.attr("content");
                System.out.println("src :<<<------>>> " + descriptionStr);

                Elements metaOgImage = document.select("meta[property=og:image]");
                if (metaOgImage != null) {
                    imageUrl = metaOgImage.first().attr("content");
                    System.out.println("src :<<<------>>> " + imageUrl);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            super.onPostExecute(unused);
            holder.metaDataView.setVisibility(View.VISIBLE);

            holder.metaDataView.setOnClickListener(view -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                context.startActivity(browserIntent);
            });

            //holder.isMetaFound = true;

            if (title == null) {
                title = "";
            }
            if (descriptionStr == null) {
                descriptionStr = "";
            }
            if (imageUrl == null) {
                imageUrl = "";
            }

            holder.metaTitleTextView.setText(title);
            holder.metaDescriptionTextView.setText(descriptionStr);
            holder.metaUrlTextView.setText(url);
            Glide.with(context).load(imageUrl).into(holder.metaImageView);
        }
    }*/

    private void showEngagerDialog2() {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_engager_2);

        TextView okText = dialog.findViewById(R.id.okText);

        okText.setOnClickListener(view -> dialog.dismiss());

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }
}