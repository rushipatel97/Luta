package com.luta.carbon.calculator.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterQAndA;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AnswerModel;
import com.luta.carbon.calculator.models.LikeModel;
import com.luta.carbon.calculator.models.MuteNotificationModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.util.ArrayList;
import java.util.Collections;

import de.hdodenhof.circleimageview.CircleImageView;

import static com.luta.carbon.calculator.utils.Commons.dpToPx;
import static com.luta.carbon.calculator.utils.Commons.getDateString;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;

public class QAndAListing extends BaseActivity implements ResponseInterface, AdapterQAndA.LikeAnswer,
        AdapterQAndA.GetAnswers, AdapterQAndA.FollowUnfollow {

    private TextView totalAnsText;
    private TextView followUnfollow;
    private RecyclerView recyclerView;
    private ImageView upicon;
    private TextView replyCountText;
    private AdapterQAndA adapterQAndA;
    private int answerId = 0;
    private int fkQuestionId;
    private AdapterQAndA.MyViewHolder holder;
    private boolean onlyOpen;
    private QuestionModel questionModel;
    private TextView userNameText;
    private TextView dateTimeText;
    private TextView titleTextView;
    private TextView descriptionTextView;
    private TextView editText;
    private CircleImageView userImageView;
    private boolean isDynamicLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q_a);

        ImageView notificatnIcon = findViewById(R.id.notificatnIcon);
        userNameText = findViewById(R.id.userNameText);
        titleTextView = findViewById(R.id.userNameText1);
        dateTimeText = findViewById(R.id.dateTimeText);
        descriptionTextView = findViewById(R.id.dateTimeText1);
        editText = findViewById(R.id.editText);
        TextView replyText = findViewById(R.id.replyText);
        followUnfollow = findViewById(R.id.followUnfollow);
        userImageView = findViewById(R.id.userImageView);
        totalAnsText = findViewById(R.id.totalAnsText);
        ImageView shareIcon = findViewById(R.id.shareIcon);
        recyclerView = findViewById(R.id.qAndARecyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);
        upicon = findViewById(R.id.upicon);
        replyCountText = findViewById(R.id.replyCountText);
        RelativeLayout upvoteRelative = findViewById(R.id.upvoteRelative);

        backIcon.setOnClickListener(view -> finish());

        shareIcon.setOnClickListener(view -> createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description, questionModel.fkUserId));

        editText.setOnClickListener(view -> {
            Intent intent = new Intent(this, AskQuestionScreen.class);
            intent.putExtra("isFromEdit", true);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("userModel", questionModel.userModel);
            startActivityForResult(intent, 112);
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        upvoteRelative.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_first_te), false);
                return;
            }
            if (questionModel.isLikeByYou == 1) {
                questionModel.isLikeByYou = 0;
                questionModel.likeCount = questionModel.likeCount - 1;
                upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9E9E9E")));
            } else {
                questionModel.isLikeByYou = 1;
                questionModel.likeCount = questionModel.likeCount + 1;
                upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
            }

            replyCountText.setText(String.valueOf(questionModel.likeCount));
            sendId(questionModel.isLikeByYou, questionModel.id, "0");
        });

        followUnfollow.setOnClickListener(view -> {

            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_first_te), false);
                return;
            }

            boolean isFollow = false;
            if (questionModel.userModel.isFollowingByYou == 0) {
                questionModel.userModel.isFollowingByYou = 1;
                isFollow = true;
            } else {
                questionModel.userModel.isFollowingByYou = 0;
            }
            setResult(RESULT_OK);

            setFollowUnfollow();
            updateAllUsers(isFollow, questionModel.userModel.id);
            if (isFollow) {
                followUser(this, questionModel.userModel.id, "searchQuestion");
            } else {
                deleteFollowing(this, questionModel.userModel.id, "searchQuestion");
            }
        });

        replyText.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_first_te), false);
                return;
            }

            Intent intent = new Intent(this, ReplyScreen.class);
            intent.putExtra("questionModel", questionModel);
            startActivityForResult(intent, 111);
        });

        notificatnIcon.setOnClickListener(view -> {
            if (userId == 0) {
                showSnackbar(this, getString(R.string.login_first_te), false);
                return;
            }
            shopPopup(this);
        });

        isDynamicLink = getIntent().getBooleanExtra("isDynamicLink", false);
        if (isDynamicLink) {
            int questionId = getIntent().getIntExtra("questionId", 0);
            getQuestionById(this, questionId, Commons.getQuestionsBYidApi);
        } else {
            questionModel = getIntent().getParcelableExtra("questionModel");
            updateData();
            getAnswer(this, questionModel.id, 0, Commons.getAnswers);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(Commons.getAnswers)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);
            if (answerModels.size() == 0) {
                totalAnsText.setText(getString(R.string.no_ans_text));
            } else if (answerModels.size() == 1) {
                totalAnsText.setText(getString(R.string.total_space) + answerModels.size() + getString(R.string.answer_space));
            } else {
                totalAnsText.setText(getString(R.string.total_space) + answerModels.size() + getString(R.string.answers_space));
            }

            adapterQAndA = new AdapterQAndA(this, answerModels, questionModel.title);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterQAndA);
        } else if (apiTag.equalsIgnoreCase(Commons.getAnswersReply)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);

            Collections.reverse(answerModels);
            if (adapterQAndA != null) {
                adapterQAndA.setAdapter(answerModels, true, answerId, fkQuestionId, holder, questionModel.title);
            }
        } else if (apiTag.equalsIgnoreCase(Commons.getQuestionsBYidApi)) {
            ArrayList<QuestionModel> questionModels = QuestionModel.getQuestionModels(jsonElement);
            if (questionModels.size() > 0) {
                questionModel = questionModels.get(0);
                updateData();

                if (isDynamicLink) {
                    getAnswer(this, questionModel.id, 0, Commons.getAnswers);
                }
            } else {
                showMessage(getString(R.string.que_deleted_t));
                finish();
            }
        } else if (apiTag.equalsIgnoreCase(Commons.deleteQuestions)) {
            finish();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            if (onlyOpen) {
                onlyOpen = false;
                getAnswer(this, fkQuestionId, answerId, Commons.getAnswersReply);
            } else {
                getAnswer(this, questionModel.id, 0, Commons.getAnswers);
            }
        }
    }

    @Override
    public void sendId(int likeBool, int postId, String like_type) {
        // 0 question 1 answer
        setResult(RESULT_OK);
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (likeBool == 1) {
            likeBool = 0;
        } else {
            likeBool = 1;
        }
        LikeModel likeModel = new LikeModel(0, userId, like_type, postId, String.valueOf(likeBool));
        likeQuestionAnswer(this, likeModel, Commons.likeQuestionAnswers);
    }

    @Override
    public void sendId(int answerId, boolean isReply, int questionId, AdapterQAndA.MyViewHolder holder, boolean onlyOpen) {
        this.fkQuestionId = questionId;
        this.answerId = answerId;
        this.holder = holder;
        this.onlyOpen = onlyOpen;
        if (!onlyOpen) {
            getAnswer(this, questionId, answerId, Commons.getAnswersReply);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 111 && resultCode == RESULT_OK) {
            getAnswer(this, questionModel.id, 0, Commons.getAnswers);
        } else if (requestCode == 112 && resultCode == RESULT_OK) {
            if (data != null && data.getBooleanExtra("isDeleted", false)) {
                setResult(RESULT_OK);
                finish();
            } else {
                getQuestionById(this, questionModel.id, Commons.getQuestionsBYidApi);
            }
        } else if (requestCode == 123 && resultCode == RESULT_OK) {
            if (onlyOpen) {
                onlyOpen = false;
                getAnswer(this, fkQuestionId, answerId, Commons.getAnswersReply);
            } else {
                getAnswer(this, questionModel.id, 0, Commons.getAnswers);
            }
        }
    }

    private void updateData() {
        userNameText.setText(questionModel.userModel.full_name);
        titleTextView.setText(questionModel.title);
        descriptionTextView.setText(questionModel.description);
        dateTimeText.setText(getDateString(questionModel.createdtimestamp));

        replyCountText.setText(String.valueOf(questionModel.likeCount));

        if (questionModel.isLikeByYou == 1) {
            upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else {
            upicon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9E9E9E")));
        }

        if (!isDestroyed()) {
            Glide.with(this).load(questionModel.userModel.profile_image)
                    .placeholder(R.drawable.default_user).into(userImageView);
        }

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        if (questionModel.userModel.id == userId) {
            editText.setVisibility(View.VISIBLE);
        } else {
            editText.setVisibility(View.GONE);
        }

        if (userId == questionModel.userModel.id) {
            followUnfollow.setVisibility(View.GONE);
        } else {
            followUnfollow.setVisibility(View.VISIBLE);
        }

        setFollowUnfollow();
    }

    private void shopPopup(final Activity context) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);
                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);

                option1ImageView.setVisibility(View.GONE);
                option2ImageView.setVisibility(View.GONE);
                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));

                setText(option1, option2);

                if (userId == questionModel.userModel.id) {
                    option1.setVisibility(View.GONE);
                    option1ImageView.setVisibility(View.GONE);
                }

                option1.setOnClickListener(view -> {
                    String muteUnmute = "0";
                    if (questionModel.userModel.isUserMuteByYou == 0) {
                        muteUnmute = "1";
                    }
                    questionModel.userModel.isUserMuteByYou = Integer.parseInt(muteUnmute);
                    setText(option1, option2);

                    setResult(RESULT_OK);
                    MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.userModel.id),
                            "0", muteUnmute);
                    postUserMuteNotification(this, muteNotificationModel, "muteUser");
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    String muteUnmute = "0";
                    if (questionModel.isQuestionMuteByYou == 0) {
                        muteUnmute = "1";
                    }
                    questionModel.isQuestionMuteByYou = Integer.parseInt(muteUnmute);
                    setText(option1, option2);

                    setResult(RESULT_OK);
                    MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.id),
                            "1", muteUnmute);
                    postUserMuteNotification(this, muteNotificationModel, "muteThread");
                    popup.dismiss();
                });

                popup.setWidth(dpToPx(160, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);
                //popup.setBackgroundDrawable(null);

                if (popup != null && !popup.isShowing()) {
                    //dimBehind(popup);
                    popup.showAtLocation(layout, Gravity.END, 35, getHeight());
                }
            }
        }
    }

    public int getHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int height = displayMetrics.heightPixels;
        return -(height / 2) + 100;
    }

    private void setText(TextView option1, TextView option2) {
        if (questionModel.isQuestionMuteByYou == 0) {
            option2.setText(getString(R.string.mute));
        } else {
            option2.setText(getString(R.string.unmute));
        }

        if (questionModel.userModel.isUserMuteByYou == 0) {
            option1.setText(getString(R.string.mute_user));
        } else {
            option1.setText(getString(R.string.unmute_user));
        }
    }

    @Override
    public void sendFollow(int userId, boolean isFollow, boolean isReply, AdapterQAndA adapterQAndA) {
        setResult(RESULT_OK);
        if (isFollow) {
            followUser(this, userId, "searchQuestion");
        } else {
            deleteFollowing(this, userId, "searchQuestion");
        }

        updateAllUsers(isFollow, userId);

        if (userId == questionModel.userModel.id) {
            if (questionModel.userModel.isFollowingByYou == 0) {
                questionModel.userModel.isFollowingByYou = 1;
            } else {
                questionModel.userModel.isFollowingByYou = 0;
            }
            setFollowUnfollow();
        }
    }

    private void showAlert(String message, int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Are you sure you want to delete this " + message + "?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);

                    if (message.equalsIgnoreCase("answer")) {
                        deleteAnswer(this, deleteId, Commons.deleteAnswers);
                    } else {
                        deleteQuestion(this, deleteId, Commons.deleteQuestions);
                    }
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void setFollowUnfollow() {
        if (questionModel.userModel.isFollowingByYou == 1) {
            followUnfollow.setBackground(getResources().getDrawable(R.drawable.edittext_background_selected));
            followUnfollow.setTextColor(getResources().getColor(R.color.white));
            followUnfollow.setText(getString(R.string.following));
        } else {
            followUnfollow.setBackground(getResources().getDrawable(R.drawable.edittext_background));
            followUnfollow.setTextColor(getResources().getColor(R.color.black));
            followUnfollow.setText(getString(R.string.follow));
        }
    }

    private void updateAllUsers(boolean isFollow, int userId){
        if (adapterQAndA != null) {
            for (int i = 0; i < adapterQAndA.answerModels.size(); i++) {
                if (adapterQAndA.answerModels.get(i).userModel.id == userId) {
                    if (isFollow) {
                        adapterQAndA.answerModels.get(i).userModel.isFollowingByYou = 1;
                    } else {
                        adapterQAndA.answerModels.get(i).userModel.isFollowingByYou = 0;
                    }
                }
            }

            adapterQAndA.followingUserId = userId;
            adapterQAndA.isFollow = isFollow;
            adapterQAndA.notifyDataSetChanged();
        }
    }
}