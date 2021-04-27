package com.luta.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterQAndA;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AnswerModel;
import com.luta.models.LikeModel;
import com.luta.models.MuteNotificationModel;
import com.luta.models.QuestionModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.utils.Commons.getDateString;
import static com.luta.utils.Commons.showSnackbar;

public class QAndAListing extends BaseActivity implements ResponseInterface, AdapterQAndA.LikeAnswer,
        AdapterQAndA.GetAnswers {

    private TextView totalAnsText;
    private RecyclerView recyclerView;
    private AdapterQAndA adapterQAndA;
    private int answerId = 0;
    private int fkQuestionId;
    private AdapterQAndA.MyViewHolder holder;
    private QuestionModel questionModel;
    private TextView userNameText;
    private TextView dateTimeText;
    private TextView titleTextView;
    private TextView descriptionTextView;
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
        TextView editText = findViewById(R.id.editText);
        TextView replyText = findViewById(R.id.replyText);
        userImageView = findViewById(R.id.userImageView);
        totalAnsText = findViewById(R.id.totalAnsText);
        ImageView shareIcon = findViewById(R.id.shareIcon);
        recyclerView = findViewById(R.id.qAndARecyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        shareIcon.setOnClickListener(view -> createDynamicLink(questionModel.id, 0, 0, questionModel.title));

        editText.setOnClickListener(view -> {
            Intent intent = new Intent(this, AskQuestionScreen.class);
            intent.putExtra("isFromEdit", true);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("userModel", questionModel.userModel);
            startActivityForResult(intent, 112);
        });

        replyText.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, "Please login first", false);
                return;
            }

            Intent intent = new Intent(this, ReplyScreen.class);
            intent.putExtra("questionModel", questionModel);
            startActivityForResult(intent, 111);
        });

        notificatnIcon.setOnClickListener(view -> shopPopup(this));

        isDynamicLink = getIntent().getBooleanExtra("isDynamicLink", false);
        if (isDynamicLink) {
            int questionId = getIntent().getIntExtra("questionId", 0);
            getQuestionById(this, questionId, Commons.getQuestionsBYidApi);
        } else {
            questionModel = getIntent().getParcelableExtra("questionModel");
            updateData();
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (questionModel.userModel.id == userId) {
                editText.setVisibility(View.VISIBLE);
            } else {
                editText.setVisibility(View.GONE);
            }
            getAnswer(this, questionModel.id, 0, Commons.getAnswers);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(Commons.getAnswers)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);
            if (answerModels.size() == 0) {
                totalAnsText.setText("No Answer");
            } else if (answerModels.size() == 1) {
                totalAnsText.setText("Total " + answerModels.size() + " Answer");
            } else {
                totalAnsText.setText("Total " + answerModels.size() + " Answers");
            }

            adapterQAndA = new AdapterQAndA(this, answerModels, questionModel.title);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterQAndA);
        } else if (apiTag.equalsIgnoreCase(Commons.getAnswersReply)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);

            if (adapterQAndA != null) {
                adapterQAndA.setAdapter(answerModels, true, answerId, fkQuestionId, holder, questionModel.title);
            }
        } else if (apiTag.equalsIgnoreCase(Commons.getQuestionsBYidApi)) {
            ArrayList<QuestionModel> questionModels = QuestionModel.getQuestionModels(jsonElement);
            questionModel = questionModels.get(0);
            updateData();

            if (isDynamicLink) {
                getAnswer(this, questionModel.id, 0, Commons.getAnswers);
            }
        }
    }

    @Override
    public void sendId(int likeBool, int postId) {
        // 0 question 1 answer
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, "1", postId, likeBool);
        likeQuestionAnswer(this, likeModel, Commons.likeQuestionAnswers);
    }

    @Override
    public void sendId(int answerId, boolean isReply, int questionId, AdapterQAndA.MyViewHolder holder) {
        this.fkQuestionId = questionId;
        this.answerId = answerId;
        this.holder = holder;
        getAnswer(this, questionId, answerId, Commons.getAnswersReply);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 111 && resultCode == RESULT_OK) {
            getAnswer(this, questionModel.id, 0, Commons.getAnswers);
        } else if (requestCode == 112 && resultCode == RESULT_OK) {
            getQuestionById(this, questionModel.id, Commons.getQuestionsBYidApi);
        } else if (requestCode == 123 && resultCode == RESULT_OK) {
            getAnswer(this, questionModel.id, 0, Commons.getAnswers);
        }
    }

    private void updateData() {
        userNameText.setText(questionModel.userModel.username);
        titleTextView.setText(questionModel.title);
        descriptionTextView.setText(questionModel.description);
        dateTimeText.setText(getDateString(questionModel.createdtimestamp));

        if (!isDestroyed()) {
            Glide.with(this).load(questionModel.userModel.profile_image)
                    .placeholder(R.drawable.default_user).into(userImageView);
        }
    }

    public void showDialog() {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, "Please login first", false);
            return;
        }

        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_options);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView option1ImageView = dialog.findViewById(R.id.option1ImageView);
        ImageView option2ImageView = dialog.findViewById(R.id.option2ImageView);

        option1ImageView.setVisibility(View.GONE);
        option2ImageView.setVisibility(View.GONE);
        option1.setTextColor(getResources().getColor(R.color.black));
        option2.setTextColor(getResources().getColor(R.color.black));

        option1.setText("Mute Question");
        option1.setText("Mute Thread");

        option1.setOnClickListener(view -> {
            MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.id),
                    "1");
            postUserMuteNotification(this, muteNotificationModel, "searchQuestion");
            dialog.dismiss();
        });

        option2.setOnClickListener(view -> {
            MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.id),
                    "0");
            postUserMuteNotification(this, muteNotificationModel, "searchQuestion");
            dialog.dismiss();
        });

        dialog.getWindow().setLayout(WRAP_CONTENT, WRAP_CONTENT);
        dialog.show();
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

                option1.setText("Mute Question");
                option1.setText("Mute Thread");

                option1.setOnClickListener(view -> {
                    MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.id),
                            "1");
                    postUserMuteNotification(this, muteNotificationModel, "searchQuestion");
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    MuteNotificationModel muteNotificationModel = new MuteNotificationModel(0, userId, String.valueOf(questionModel.id),
                            "0");
                    postUserMuteNotification(this, muteNotificationModel, "searchQuestion");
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

    public static int dpToPx(int dp, Context context) {
        //   return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }

    public int getHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int height = displayMetrics.heightPixels;
        return -(height / 2) + 100;
    }
}