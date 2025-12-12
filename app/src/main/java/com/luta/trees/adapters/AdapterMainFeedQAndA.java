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
import com.google.gson.Gson;
import com.luta.trees.R;
import com.luta.trees.activities.AnswersScreen;
import com.luta.trees.activities.ChallengesDetailsScreen;
import com.luta.trees.activities.FollowingUnFollowingActivity;
import com.luta.trees.activities.HomeScreen;
import com.luta.trees.activities.OtherUserProfileScreen;
import com.luta.trees.activities.TrendingHashTagQuestions;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.LikeApi;
import com.luta.trees.models.ChallengeInfoModel;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.MainFeedModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.weisetechsocialtextview.WeisetechSocialTextView;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.Calendar;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterMainFeedQAndA extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final Context context;
    public ArrayList<MainFeedModel> answerModels;
    public ArrayList<UserModel> connectionsList = new ArrayList<>();
    public boolean isFeed;

    public int pageNumber = 1;
    private LinearLayoutManager mLayoutManager;
    public int pastVisiblesItems, visibleItemCount, totalItemCount = 0;
    public AdapterConnections adapterConnections;
    public boolean loading = true;
    public int totalitems = 0;

    public AdapterMainFeedQAndA(Context context, ArrayList<MainFeedModel> answerModels, boolean isFeed) {
        this.context = context;
        this.answerModels = answerModels;
        this.isFeed = isFeed;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == 0) {
            view = LayoutInflater.from(context).inflate(R.layout.adapter_q_and_a_feed, parent, false);
            return new QuestionViewHolder(view);
        } else if (viewType == 1) {
            view = LayoutInflater.from(context).inflate(R.layout.adapter_joined_challenge_feed, parent, false);
            return new ChallengeJoinedViewHolder(view);
        } else if (viewType == 2) {
            view = LayoutInflater.from(context).inflate(R.layout.adapter_added_challenge_feed, parent, false);
            return new ChallengeAddedViewHolder(view);
        } else {
            view = LayoutInflater.from(context).inflate(R.layout.adapter_winner_challenge_feed, parent, false);
            return new ChallengeWinnerViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MainFeedModel mainFeedModel = answerModels.get(position);
        if (holder instanceof QuestionViewHolder) {
            setQuestionViewHolderData(((QuestionViewHolder) holder), position, mainFeedModel);
        } else if (holder instanceof ChallengeJoinedViewHolder) {

            Glide.with(context).load(mainFeedModel.challengeinfo.challenge_cover_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).userImageview);
            ((ChallengeJoinedViewHolder) holder).userNameTextView.setText(mainFeedModel.challengeinfo.challenge_name);
            //((ChallengeJoinedViewHolder) holder).designationTextView.setText(getLevel(mainFeedModel.user.emulative_score, context));

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(mainFeedModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            ((ChallengeJoinedViewHolder) holder).timeTextView.setText(dateStr);

            //String message = "I just signed up for the " + mainFeedModel.challengeinfo.challenge_name + "! Come join me and let's have some fun together!";
            String message = mainFeedModel.user.full_name + " just signed up for the " + mainFeedModel.challengeinfo.challenge_name + "! Join in and make it a fun, impactful journey together!";
            if (mainFeedModel.challengeinfo.joined_user_count > 1) {
                int remainPerson = mainFeedModel.challengeinfo.joined_user_count - 1;
                message = mainFeedModel.user.full_name + " and " + remainPerson + " others just signed up for the " + mainFeedModel.challengeinfo.challenge_name + "! Join in and make it a fun, impactful journey together!";
            }
            ((ChallengeJoinedViewHolder) holder).descriptionTextView.setText(message);

            ((ChallengeJoinedViewHolder) holder).relativeLayout1.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });

            ((ChallengeJoinedViewHolder) holder).commentImageView.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });
          /*  ((ChallengeJoinedViewHolder) holder).joinedPeopleLayout.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });*/

            ((ChallengeJoinedViewHolder) holder).userImageview.setOnClickListener(view -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });

            ((ChallengeJoinedViewHolder) holder).userNameTextView.setOnClickListener(view -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });

            ChallengesModel challengeInfoModel = mainFeedModel.challengeinfo;

            ((ChallengeJoinedViewHolder) holder).likeCountTextView.setText(String.valueOf(challengeInfoModel.likeCount));
            ((ChallengeJoinedViewHolder) holder).commentTextView.setText(String.valueOf(challengeInfoModel.commentCount));

            if (challengeInfoModel.isLikeByYou == 1) {
                if (Commons.isLutaDemoEnable()) {
                    if (LutaPreferences.getInstance().hasCustomAppColor()) {
                        int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                        ((ChallengeJoinedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    } else {
                        ((ChallengeJoinedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                    }
                } else {
                    ((ChallengeJoinedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
                ((ChallengeJoinedViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new_filled));
            } else {
                ((ChallengeJoinedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
                ((ChallengeJoinedViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new));
            }

            ((ChallengeJoinedViewHolder) holder).likeImageView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeJoinedViewHolder) holder).likeCountTextView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeJoinedViewHolder) holder).shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(challengeInfoModel.id, 0, 0, challengeInfoModel.challenge_name, challengeInfoModel.challenge_description, challengeInfoModel.fk_user_id));

           /* if (mainFeedModel.joined_user_response.isEmpty()) {
                ((ChallengeJoinedViewHolder) holder).imagesLayout.setVisibility(View.GONE);
                if (mainFeedModel.user_count != 0) {
                    ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setVisibility(View.VISIBLE);
                    ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setText(mainFeedModel.user_count + " Joined challenge!");
                } else {
                    ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setVisibility(View.GONE);
                }
            } else {
                ((ChallengeJoinedViewHolder) holder).imagesLayout.setVisibility(View.VISIBLE);
                ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setVisibility(View.VISIBLE);

                if (mainFeedModel.joined_user_response.size() > 5) {
                    // Create a new list to hold the limited responses
                    List<UserModel> limitedList = new ArrayList<>(mainFeedModel.joined_user_response.subList(0, 5));

                    // Clear the original list and add the limited list
                    mainFeedModel.joined_user_response.clear();
                    mainFeedModel.joined_user_response.addAll(limitedList);
                }

                ((ChallengeJoinedViewHolder) holder).ivOne.setVisibility(View.GONE);
                ((ChallengeJoinedViewHolder) holder).ivTwo.setVisibility(View.GONE);
                ((ChallengeJoinedViewHolder) holder).ivThree.setVisibility(View.GONE);
                ((ChallengeJoinedViewHolder) holder).ivFour.setVisibility(View.GONE);
                ((ChallengeJoinedViewHolder) holder).ivFive.setVisibility(View.GONE);

                for (int i = 0; i < mainFeedModel.joined_user_response.size(); i++) {
                    if (i == 0) {
                        ((ChallengeJoinedViewHolder) holder).ivOne.setVisibility(View.VISIBLE);
                        Glide.with(context).load(mainFeedModel.joined_user_response.get(i).profile_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).ivOne);
                    } else if (i == 1) {
                        ((ChallengeJoinedViewHolder) holder).ivTwo.setVisibility(View.VISIBLE);
                        Glide.with(context).load(mainFeedModel.joined_user_response.get(i).profile_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).ivTwo);
                    } else if (i == 2) {
                        ((ChallengeJoinedViewHolder) holder).ivThree.setVisibility(View.VISIBLE);
                        Glide.with(context).load(mainFeedModel.joined_user_response.get(i).profile_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).ivThree);
                    } else if (i == 3) {
                        ((ChallengeJoinedViewHolder) holder).ivFour.setVisibility(View.VISIBLE);
                        Glide.with(context).load(mainFeedModel.joined_user_response.get(i).profile_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).ivFour);
                    } else if (i == 4) {
                        ((ChallengeJoinedViewHolder) holder).ivFive.setVisibility(View.VISIBLE);
                        Glide.with(context).load(mainFeedModel.joined_user_response.get(i).profile_image).placeholder(R.drawable.default_user).into(((ChallengeJoinedViewHolder) holder).ivFive);
                    }
                }
                if (mainFeedModel.user_count > mainFeedModel.joined_user_response.size()) {
                    int remainUser = mainFeedModel.user_count - mainFeedModel.joined_user_response.size();
                    ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setText("+" + remainUser + " other joined challenge!");
                } else {
                    if (!mainFeedModel.joined_user_response.isEmpty()) {
                        ((ChallengeJoinedViewHolder) holder).joinedPplTextView.setText("joined challenge!");
                    }
                }
            }*/

        } else if (holder instanceof ChallengeAddedViewHolder) {
            Glide.with(context).load(mainFeedModel.user.profile_image).placeholder(R.drawable.default_user).into(((ChallengeAddedViewHolder) holder).userImageview);

            ((ChallengeAddedViewHolder) holder).userNameTextView.setText(mainFeedModel.user.full_name);
            ((ChallengeAddedViewHolder) holder).designationTextView.setText(getLevel(mainFeedModel.user.emulative_score, context));

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(mainFeedModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            ((ChallengeAddedViewHolder) holder).timeTextView.setText(dateStr);
            String message = "Join the latest " + mainFeedModel.challengeinfo.challenge_name;
            ((ChallengeAddedViewHolder) holder).descriptionTextView.setText(message);

            ((ChallengeAddedViewHolder) holder).descriptionTextView.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });

            ((ChallengeAddedViewHolder) holder).commentImageView.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("challengesModel", challengesModelJson);
                intent.putExtra("isFromChallengeFeed", true);
                context.startActivity(intent);
            });

            ((ChallengeAddedViewHolder) holder).gotoChallengeButton.setOnClickListener(v -> {
                Gson gson = new Gson();
                String challengesModelJson = gson.toJson(mainFeedModel.challengeinfo);
                Intent intent = new Intent(context, ChallengesDetailsScreen.class);
                intent.putExtra("isFromChallengeFeed", true);
                intent.putExtra("challengesModel", challengesModelJson);
                context.startActivity(intent);
            });

            ((ChallengeAddedViewHolder) holder).userImageview.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });

            ((ChallengeAddedViewHolder) holder).userNameTextView.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });

            ((ChallengeAddedViewHolder) holder).designationTextView.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });

            ChallengesModel challengeInfoModel = mainFeedModel.challengeinfo;

            ((ChallengeAddedViewHolder) holder).likeCountTextView.setText(String.valueOf(challengeInfoModel.likeCount));
            ((ChallengeAddedViewHolder) holder).commentTextView.setText(String.valueOf(challengeInfoModel.commentCount));

            if (challengeInfoModel.isLikeByYou == 1) {
                if (Commons.isLutaDemoEnable()) {
                    if (LutaPreferences.getInstance().hasCustomAppColor()) {
                        int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                        ((ChallengeAddedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    } else {
                        ((ChallengeAddedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                    }
                } else {
                    ((ChallengeAddedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
                ((ChallengeAddedViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new_filled));
            } else {
                ((ChallengeAddedViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
                ((ChallengeAddedViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new));
            }

            ((ChallengeAddedViewHolder) holder).likeImageView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeAddedViewHolder) holder).likeCountTextView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeAddedViewHolder) holder).shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(challengeInfoModel.id, 0, 0, challengeInfoModel.challenge_name, challengeInfoModel.challenge_description, challengeInfoModel.fk_user_id));

        } else if (holder instanceof ChallengeWinnerViewHolder) {
            Glide.with(context).load(mainFeedModel.user.profile_image).placeholder(R.drawable.default_user).into(((ChallengeWinnerViewHolder) holder).userImageview);

            ((ChallengeWinnerViewHolder) holder).userNameTextView.setText(mainFeedModel.user.full_name);
            ((ChallengeWinnerViewHolder) holder).designationTextView.setText(getLevel(mainFeedModel.user.emulative_score, context));

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(mainFeedModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            ((ChallengeWinnerViewHolder) holder).timeTextView.setText(dateStr);
            String message = context.getResources().getString(R.string.str_a_huge_round_of_applause_to_the_winners_of_the, mainFeedModel.challengeinfo.challenge_name);
            ((ChallengeWinnerViewHolder) holder).titleTextView.setText(message);

            ArrayList<ChallengeInfoModel> winnerArrayList = mainFeedModel.challengeentrywinnerinfo;
            for (ChallengeInfoModel infoModel : winnerArrayList) {
                int rank = infoModel.rank;
                Glide.with(context)
                        .load(infoModel.user.profile_image)
                        .placeholder(R.drawable.default_user)
                        .into(getImageViewForRank(rank, (ChallengeWinnerViewHolder) holder));
                getUserNameTextViewForRank(rank, (ChallengeWinnerViewHolder) holder).setText(infoModel.user.full_name);
            }

            ((ChallengeWinnerViewHolder) holder).userImageview.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });

            ((ChallengeWinnerViewHolder) holder).userNameTextView.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });

            ((ChallengeWinnerViewHolder) holder).designationTextView.setOnClickListener(view -> {
                if (mainFeedModel.user.isUserBlockByYou != 1) {
                    Intent intent = new Intent(context, OtherUserProfileScreen.class);
                    intent.putExtra("userId", mainFeedModel.user.id);
                    context.startActivity(intent);
                }
            });
            ChallengesModel challengeInfoModel = mainFeedModel.challengeinfo;

            ((ChallengeWinnerViewHolder) holder).likeCountTextView.setText(String.valueOf(challengeInfoModel.likeCount));
            ((ChallengeWinnerViewHolder) holder).commentTextView.setText(String.valueOf(challengeInfoModel.commentCount));

            if (challengeInfoModel.isLikeByYou == 1) {
                if (Commons.isLutaDemoEnable()) {
                    if (LutaPreferences.getInstance().hasCustomAppColor()) {
                        int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                        ((ChallengeWinnerViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    } else {
                        ((ChallengeWinnerViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                    }
                } else {
                    ((ChallengeWinnerViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
                ((ChallengeWinnerViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new_filled));
            } else {
                ((ChallengeWinnerViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
                ((ChallengeWinnerViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new));
            }

            ((ChallengeWinnerViewHolder) holder).likeImageView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeWinnerViewHolder) holder).likeCountTextView.setOnClickListener(view -> {
                //0 Upvote, 1 Unvote, 2 Downvote

                int status = 0;
                if (challengeInfoModel.isLikeByYou == 1) {
                    status = 1;
                    answerModels.get(position).challengeinfo.isLikeByYou = 0;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount - 1;
                } else {
                    answerModels.get(position).challengeinfo.isLikeByYou = 1;
                    answerModels.get(position).challengeinfo.likeCount = answerModels.get(position).challengeinfo.likeCount + 1;
                }

                LikeApi likeApi = (LikeApi) context;
                likeApi.likeApi(status, challengeInfoModel.id, 4);

                notifyDataSetChanged();
            });

            ((ChallengeWinnerViewHolder) holder).shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(challengeInfoModel.id, 0, 0, challengeInfoModel.challenge_name, challengeInfoModel.challenge_description, challengeInfoModel.fk_user_id));
        }
    }

    private ImageView getImageViewForRank(int rank, RecyclerView.ViewHolder holder) {
        switch (rank) {
            case 1:
                return ((ChallengeWinnerViewHolder) holder).oneImageView;
            case 2:
                return ((ChallengeWinnerViewHolder) holder).secondserImageView;
            case 3:
                return ((ChallengeWinnerViewHolder) holder).thirdserImageView;
            default:
                return null;
        }
    }

    private TextView getUserNameTextViewForRank(int rank, RecyclerView.ViewHolder holder) {
        switch (rank) {
            case 1:
                return ((ChallengeWinnerViewHolder) holder).firstRankUserName;
            case 2:
                return ((ChallengeWinnerViewHolder) holder).secondRankUserName;
            case 3:
                return ((ChallengeWinnerViewHolder) holder).thirdRankUserName;
            default:
                return null;
        }
    }

    private void setQuestionViewHolderData(QuestionViewHolder holder, int position, MainFeedModel mainFeedModel) {
        QuestionModel questionModel = mainFeedModel.questioninfo;
        questionModel.userModel = mainFeedModel.user;
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                holder.descriptionTextView.setUrlColor(backgroundColor);
            }
        }
        if (questionModel.id == 0 && isFeed) {
            ((QuestionViewHolder) holder).connectionView.setVisibility(View.VISIBLE);
            ((QuestionViewHolder) holder).relativeLayout.setVisibility(View.GONE);

            ((QuestionViewHolder) holder).searchImageView.setOnClickListener(v -> {
                Intent intent = new Intent(context, FollowingUnFollowingActivity.class);
                intent.putExtra("isSearchPeople", true);
                context.startActivity(intent);
            });

            adapterConnections = new AdapterConnections(context, connectionsList);
            mLayoutManager = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false);
            ((QuestionViewHolder) holder).recyclerView.setLayoutManager(mLayoutManager);
            ((QuestionViewHolder) holder).recyclerView.setAdapter(adapterConnections);
            ((QuestionViewHolder) holder).recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
            ((QuestionViewHolder) holder).connectionView.setVisibility(View.GONE);
            ((QuestionViewHolder) holder).relativeLayout.setVisibility(View.VISIBLE);

            Glide.with(context).load(mainFeedModel.user.profile_image).placeholder(R.drawable.default_user).into(((QuestionViewHolder) holder).userImageview);

            ((QuestionViewHolder) holder).userNameTextView.setText(mainFeedModel.user.full_name);
            ((QuestionViewHolder) holder).designationTextView.setText(getLevel(mainFeedModel.user.emulative_score, context));
            ((QuestionViewHolder) holder).dialog1.setOnClickListener(view -> showEngagerDialog2());

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(mainFeedModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            ((QuestionViewHolder) holder).timeTextView.setText(dateStr);

            String text = questionModel.title + "\n" + questionModel.description;
            ((QuestionViewHolder) holder).descriptionTextView.setLinkText(text.trim());

            ((QuestionViewHolder) holder).descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
                if (linkType == 16) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
                    context.startActivity(browserIntent);
                } else if (linkType == 1) {
                    Intent intent = new Intent(context, TrendingHashTagQuestions.class);
                    intent.putExtra("hashtag", matchedText);
                    context.startActivity(intent);
                }
            });

            ((QuestionViewHolder) holder).descriptionTextView.setOnClickListener(view -> {
                Intent intent = new Intent(context, AnswersScreen.class);
                intent.putExtra("questionModel", questionModel);
                intent.putExtra("questionId", questionModel.id);
                ((Activity) context).startActivityForResult(intent, 112);
            });

            if (!questionModel.metaUrl.equalsIgnoreCase("") &&
                    !questionModel.metaTitle.equalsIgnoreCase("") &&
                    !questionModel.metaDescription.equalsIgnoreCase("") &&
                    !questionModel.metaImage.equalsIgnoreCase("")) {
                ((QuestionViewHolder) holder).metaTitleTextView.setText(questionModel.metaTitle);
                ((QuestionViewHolder) holder).metaDescriptionTextView.setText(questionModel.metaDescription);
                ((QuestionViewHolder) holder).metaUrlTextView.setText(questionModel.metaUrl);
                Glide.with(context).load(questionModel.metaImage).into(((QuestionViewHolder) holder).metaImageView);

                ((QuestionViewHolder) holder).metaDataView.setVisibility(View.VISIBLE);
                //new displayMetaData(holder, url).execute();
            } else {
                ((QuestionViewHolder) holder).metaDataView.setVisibility(View.GONE);
            }
            //}

            ((QuestionViewHolder) holder).viewTextView.setText(questionModel.viewCount + context.getResources().getString(R.string.str_views));
            ((QuestionViewHolder) holder).likeCountTextView.setText(String.valueOf(questionModel.likeCount));
            ((QuestionViewHolder) holder).dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
            ((QuestionViewHolder) holder).commentTextView.setText(String.valueOf(questionModel.replyCount));

            if (questionModel.MediaPostInfo.size() > 0) {
                ((QuestionViewHolder) holder).constraint.setVisibility(View.VISIBLE);
                ((QuestionViewHolder) holder).imagesLinear.setVisibility(View.VISIBLE);
                Glide.with(context).load(questionModel.MediaPostInfo.get(0).media_url).into(((QuestionViewHolder) holder).imageView1);

                if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")) {
                    ((QuestionViewHolder) holder).playImageView1.setVisibility(View.VISIBLE);
                } else {
                    ((QuestionViewHolder) holder).playImageView1.setVisibility(View.GONE);
                }

                ((QuestionViewHolder) holder).imageView2.setVisibility(View.VISIBLE);

                if (questionModel.MediaPostInfo.size() > 1) {
                    Glide.with(context).load(questionModel.MediaPostInfo.get(1).media_url).into(((QuestionViewHolder) holder).imageView2);
                    if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")) {
                        ((QuestionViewHolder) holder).playImageView2.setVisibility(View.VISIBLE);
                    } else {
                        ((QuestionViewHolder) holder).playImageView2.setVisibility(View.GONE);
                    }
                } else {
                    ((QuestionViewHolder) holder).imagesLinear.setWeightSum(1);
                    ((QuestionViewHolder) holder).imagesLinear.invalidate();
                    ((QuestionViewHolder) holder).imageView2.setVisibility(View.GONE);
                }

                if (questionModel.MediaPostInfo.size() > 2) {
                    ((QuestionViewHolder) holder).textCountView.setVisibility(View.VISIBLE);
                    ((QuestionViewHolder) holder).imagesCountTextView.setVisibility(View.VISIBLE);
                    ((QuestionViewHolder) holder).imagesCountTextView.setText("+" + (questionModel.MediaPostInfo.size() - 2));
                } else {
                    ((QuestionViewHolder) holder).textCountView.setVisibility(View.GONE);
                    ((QuestionViewHolder) holder).imagesCountTextView.setVisibility(View.GONE);
                }
            } else {
                ((QuestionViewHolder) holder).constraint.setVisibility(View.GONE);
                ((QuestionViewHolder) holder).imagesLinear.setVisibility(View.GONE);
            }
        }


        if (questionModel.isLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                    ((QuestionViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    ((QuestionViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
                }
            } else {
                ((QuestionViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.appColor)));
            }
            ((QuestionViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new_filled));
        } else {
            ((QuestionViewHolder) holder).likeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
            ((QuestionViewHolder) holder).likeImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.like_new));
        }

        if (questionModel.isDisLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(context);
                    ((QuestionViewHolder) holder).dislikeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    ((QuestionViewHolder) holder).dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                }
            } else {
                ((QuestionViewHolder) holder).dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
            }
        } else {
            ((QuestionViewHolder) holder).dislikeImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.textGrey)));
        }

        ((QuestionViewHolder) holder).userImageview.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
        });

        ((QuestionViewHolder) holder).userNameTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
        });

        ((QuestionViewHolder) holder).designationTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(context, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                context.startActivity(intent);
            }
        });

        ((QuestionViewHolder) holder).itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, AnswersScreen.class);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("questionId", questionModel.id);
            ((Activity) context).startActivityForResult(intent, 112);
        });

        ((QuestionViewHolder) holder).likeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (questionModel.isLikeByYou == 1) {
                status = 1;
                answerModels.get(position).questioninfo.isLikeByYou = 0;
                answerModels.get(position).questioninfo.likeCount = answerModels.get(position).questioninfo.likeCount - 1;
            } else {
                answerModels.get(position).questioninfo.isLikeByYou = 1;
                answerModels.get(position).questioninfo.likeCount = answerModels.get(position).questioninfo.likeCount + 1;
            }

            if (questionModel.isDisLikeByYou == 1) {
                answerModels.get(position).questioninfo.dislikeCount = answerModels.get(position).questioninfo.dislikeCount - 1;
                answerModels.get(position).questioninfo.isDisLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        ((QuestionViewHolder) holder).likeCountTextView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (questionModel.isLikeByYou == 1) {
                status = 1;
                answerModels.get(position).questioninfo.isLikeByYou = 0;
                answerModels.get(position).questioninfo.likeCount = answerModels.get(position).questioninfo.likeCount - 1;
            } else {
                answerModels.get(position).questioninfo.isLikeByYou = 1;
                answerModels.get(position).questioninfo.likeCount = answerModels.get(position).questioninfo.likeCount + 1;
            }

            if (questionModel.isDisLikeByYou == 1) {
                answerModels.get(position).questioninfo.dislikeCount = answerModels.get(position).questioninfo.dislikeCount - 1;
                answerModels.get(position).questioninfo.isDisLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        ((QuestionViewHolder) holder).dislikeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 2;
            if (questionModel.isDisLikeByYou == 1) {
                status = 1;
                answerModels.get(position).questioninfo.isDisLikeByYou = 0;
                answerModels.get(position).questioninfo.dislikeCount = answerModels.get(position).questioninfo.dislikeCount - 1;
            } else {
                answerModels.get(position).questioninfo.isDisLikeByYou = 1;
                answerModels.get(position).questioninfo.dislikeCount = answerModels.get(position).questioninfo.dislikeCount + 1;
            }

            if (questionModel.isLikeByYou == 1) {
                answerModels.get(position).questioninfo.likeCount = answerModels.get(position).questioninfo.likeCount - 1;
                answerModels.get(position).questioninfo.isLikeByYou = 0;
            }

            LikeApi likeApi = (LikeApi) context;
            likeApi.likeApi(status, questionModel.id, 0);

            notifyDataSetChanged();
        });

        if (questionModel.isQuestionFlagByYou == 1) {
            ((QuestionViewHolder) holder).blockUser.setImageDrawable(context.getResources().getDrawable(R.drawable.reportred));
        } else {
            ((QuestionViewHolder) holder).blockUser.setImageDrawable(context.getResources().getDrawable(R.drawable.report));
        }

        ((QuestionViewHolder) holder).blockUser.setOnClickListener(view -> {

            if (questionModel.isQuestionFlagByYou == 0) {
                showAlert(questionModel, ((QuestionViewHolder) holder).getAbsoluteAdapterPosition());
            }
        });

        ((QuestionViewHolder) holder).shareImageView.setOnClickListener(view -> ((BaseActivity) context).createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description, questionModel.fkUserId));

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

                    FlagPostModel flagPostModel = new FlagPostModel(0, userId, questionModel.id, "0");
                    ((BaseActivity) context).flagPost(context, flagPostModel, "reportPost");
                })
                .setNegativeButton(context.getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public int getItemViewType(int position) {
        if (answerModels.get(position).feed_type != null) {
            return Integer.parseInt(answerModels.get(position).feed_type);
        } else {
            return 0;
        }

    }

    static class QuestionViewHolder extends RecyclerView.ViewHolder {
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

        QuestionViewHolder(View view) {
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

    static class ChallengeJoinedViewHolder extends RecyclerView.ViewHolder {
        private final CircleImageView userImageview, ivFive, ivFour, ivThree, ivTwo, ivOne;
        private final TextView userNameTextView, joinedPplTextView;
        private final TextView descriptionTextView;
        private final TextView timeTextView;
        private final TextView likeCountTextView;
        private final TextView commentTextView;
        private final ImageView likeImageView;
        private final ImageView commentImageView;
        private final ImageView shareImageView;
        private final RelativeLayout relativeLayout1;
        private final RelativeLayout imagesLayout;

        ChallengeJoinedViewHolder(View itemView) {
            super(itemView);
            userImageview = itemView.findViewById(R.id.userImageview);
            userNameTextView = itemView.findViewById(R.id.userNameTextView);
            descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
            timeTextView = itemView.findViewById(R.id.timeTextView);
            likeImageView = itemView.findViewById(R.id.likeImageView);
            likeCountTextView = itemView.findViewById(R.id.likeCountTextView);
            commentImageView = itemView.findViewById(R.id.commentImageView);
            commentTextView = itemView.findViewById(R.id.commentTextView);
            shareImageView = itemView.findViewById(R.id.shareImageView);
            ivFive = itemView.findViewById(R.id.ivFive);
            ivFour = itemView.findViewById(R.id.ivFour);
            ivThree = itemView.findViewById(R.id.ivThree);
            ivTwo = itemView.findViewById(R.id.ivTwo);
            ivOne = itemView.findViewById(R.id.ivOne);
            joinedPplTextView = itemView.findViewById(R.id.joinedPplTextView);
            relativeLayout1 = itemView.findViewById(R.id.relativeLayout);
            imagesLayout = itemView.findViewById(R.id.imagesLayout);
        }
    }

    static class ChallengeAddedViewHolder extends RecyclerView.ViewHolder {
        private final CircleImageView userImageview;
        private final TextView userNameTextView;
        private final TextView descriptionTextView;
        private final TextView timeTextView;
        private final TextView designationTextView;
        private final TextView gotoChallengeButton;
        private final TextView likeCountTextView;
        private final TextView commentTextView;
        private final ImageView likeImageView;
        private final ImageView commentImageView;
        private final ImageView shareImageView;

        ChallengeAddedViewHolder(View itemView) {
            super(itemView);
            userImageview = itemView.findViewById(R.id.userImageview);
            userNameTextView = itemView.findViewById(R.id.userNameTextView);
            descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
            timeTextView = itemView.findViewById(R.id.timeTextView);
            designationTextView = itemView.findViewById(R.id.designationTextView);
            gotoChallengeButton = itemView.findViewById(R.id.gotoChallengeButton);
            likeImageView = itemView.findViewById(R.id.likeImageView);
            likeCountTextView = itemView.findViewById(R.id.likeCountTextView);
            commentImageView = itemView.findViewById(R.id.commentImageView);
            commentTextView = itemView.findViewById(R.id.commentTextView);
            shareImageView = itemView.findViewById(R.id.shareImageView);
        }
    }

    static class ChallengeWinnerViewHolder extends RecyclerView.ViewHolder {
        private final CircleImageView thirdserImageView;
        private final CircleImageView oneImageView;
        private final CircleImageView secondserImageView;
        private final TextView thirdRankUserName;
        private final TextView firstRankUserName;
        private final TextView secondRankUserName;
        private final TextView titleTextView;
        private final CircleImageView userImageview;
        private final TextView userNameTextView;
        private final TextView timeTextView;
        private final TextView designationTextView;
        private final TextView likeCountTextView;
        private final TextView commentTextView;
        private final ImageView likeImageView;
        private final ImageView commentImageView;
        private final ImageView shareImageView;

        ChallengeWinnerViewHolder(View itemView) {
            super(itemView);
            thirdserImageView = itemView.findViewById(R.id.thirdserImageView);
            thirdRankUserName = itemView.findViewById(R.id.thirdRankUserName);
            oneImageView = itemView.findViewById(R.id.oneImageView);
            firstRankUserName = itemView.findViewById(R.id.firstRankUserName);
            secondserImageView = itemView.findViewById(R.id.secondserImageView);
            secondRankUserName = itemView.findViewById(R.id.secondRankUserName);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            userImageview = itemView.findViewById(R.id.userImageview);
            userNameTextView = itemView.findViewById(R.id.userNameTextView);
            timeTextView = itemView.findViewById(R.id.timeTextView);
            designationTextView = itemView.findViewById(R.id.designationTextView);
            likeImageView = itemView.findViewById(R.id.likeImageView);
            likeCountTextView = itemView.findViewById(R.id.likeCountTextView);
            commentImageView = itemView.findViewById(R.id.commentImageView);
            commentTextView = itemView.findViewById(R.id.commentTextView);
            shareImageView = itemView.findViewById(R.id.shareImageView);
        }
    }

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