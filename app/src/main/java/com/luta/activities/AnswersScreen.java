package com.luta.activities;

import static com.luta.activities.QAndAListing.dpToPx;
import static com.luta.utils.Commons.getLevel;
import static com.luta.utils.Commons.showKeyboard;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.format.DateUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterComments;
import com.luta.adapters.AdapterImages;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AnswerModel;
import com.luta.models.LikeModel;
import com.luta.models.MediaPostModel;
import com.luta.models.QuestionModel;
import com.luta.models.ReportUserModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.luta.utils.ProgressDialog;
import com.makeramen.roundedimageview.RoundedImageView;
import com.volokh.danylo.hashtaghelper.HashTagHelper;

import java.util.ArrayList;
import java.util.Calendar;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MultipartBody;

public class AnswersScreen extends BaseActivity implements ResponseInterface, AdapterComments.LikeApiAnswer, AdapterComments.ReplyComment,
        AdapterComments.ReportUser, AdapterComments.DeleteAnswer {

    private RecyclerView recyclerView;
    private TextView sortedTextView;
    private ImageView dislikeImageView;
    private ImageView likeImageView;
    private ImageView crossImageView;
    private TextView likeCountTextView;
    private TextView dislikeCountTextView;
    private TextView textViewReply;
    private EditText answerEditText;
    private RelativeLayout replyRelativeLayout;
    private QuestionModel questionModel;
    private int whichSelected = 0;
    private int fk_answer_id = 0;
    private ArrayList<UserModel> sendUsersToComment = new ArrayList<>();
    private AdapterComments adapterComments;
    private RecyclerView imagesRecyclerView;
    private ImageView imageUploadImageView;
    private AdapterComments.MyViewHolder holder;
    private ArrayList<MediaPostModel> imageModels = new ArrayList<>();
    private ArrayList<Uri> uris = new ArrayList<>();
    private AnswerModel answerModel;
    private int apiCounter = 0;
    private int total = 0;
    private ArrayList<String> urls = new ArrayList<>();
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_answer_new);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        questionModel = getIntent().getParcelableExtra("questionModel");

        imagesRecyclerView = findViewById(R.id.imagesRecyclerView);
        answerEditText = findViewById(R.id.answerEditText);
        ImageView sendImageView = findViewById(R.id.sendImageView);
        imageUploadImageView = findViewById(R.id.imageUploadImageView);
        ImageView shareImageView = findViewById(R.id.shareImageView);
        recyclerView = findViewById(R.id.recyclerView);
        CircleImageView userImageview = findViewById(R.id.userImageview);
        sortedTextView = findViewById(R.id.sortedTextView);
        TextView questionTextView = findViewById(R.id.questionTextView);
        TextView userNameTextView = findViewById(R.id.userNameTextView);
        TextView designationTextView = findViewById(R.id.designationTextView);
        TextView timeTextView = findViewById(R.id.timeTextView);
        TextView descriptionTextView = findViewById(R.id.descriptionTextView);
        likeCountTextView = findViewById(R.id.likeCountTextView);
        dislikeCountTextView = findViewById(R.id.dislikeCountTextView);
        TextView commentTextView = findViewById(R.id.commentTextView);
        RoundedImageView imageView1 = findViewById(R.id.imageView1);
        RoundedImageView imageView2 = findViewById(R.id.imageView2);
        ImageView playImageView1 = findViewById(R.id.playImageView1);
        ImageView playImageView2 = findViewById(R.id.playImageView2);
        LinearLayout imagesLinear = findViewById(R.id.imagesLinear);
        RoundedImageView textCountView = findViewById(R.id.textCountView);
        TextView imagesCountTextView = findViewById(R.id.imagesCountTextView);
        dislikeImageView = findViewById(R.id.dislikeImageView);
        likeImageView = findViewById(R.id.likeImageView);
        crossImageView = findViewById(R.id.crossImageView);
        textViewReply = findViewById(R.id.textViewReply);
        replyRelativeLayout = findViewById(R.id.replyRelativeLayout);

        Glide.with(this).load(questionModel.userModel.profile_image).placeholder(R.drawable.default_user).into(userImageview);
        userImageview.setOnClickListener(view -> Commons.displayImage(this, userImageview));
        questionTextView.setText(questionModel.title);
        userNameTextView.setText(questionModel.userModel.full_name);
        designationTextView.setText(getLevel(questionModel.userModel.emulative_score));

        CharSequence dateStr = DateUtils.getRelativeTimeSpanString(questionModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
        timeTextView.setText(dateStr);

        HashTagHelper mTextHashTagHelper = HashTagHelper.Creator.create(getResources().getColor(R.color.appGreen), hashTag -> {
            Intent intent = new Intent(this, TrendingHashTagQuestions.class);
            intent.putExtra("hashtag", "#" + hashTag);
            startActivity(intent);
        });

        mTextHashTagHelper.handle(descriptionTextView);

        descriptionTextView.setText(questionModel.description);

        likeCountTextView.setText(String.valueOf(questionModel.likeCount));
        dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
        commentTextView.setText(String.valueOf(questionModel.replyCount));

        setLikeDislike();

        crossImageView.setOnClickListener(v -> {
            fk_answer_id = 0;
            replyRelativeLayout.setVisibility(View.GONE);
        });

        likeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (questionModel.isLikeByYou == 1) {
                status = 1;
                questionModel.isLikeByYou = 0;
                questionModel.likeCount = questionModel.likeCount - 1;
            } else {
                questionModel.isLikeByYou = 1;
                questionModel.likeCount = questionModel.likeCount + 1;
            }

            if (questionModel.isDisLikeByYou == 1) {
                questionModel.dislikeCount = questionModel.dislikeCount - 1;
                questionModel.isDisLikeByYou = 0;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            LikeModel likeModel = new LikeModel(0, userId, String.valueOf(0), questionModel.id, String.valueOf(status));
            likeQuestionAnswer(this, likeModel, "");

            setLikeDislike();
        });

        dislikeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 2;
            if (questionModel.isDisLikeByYou == 1) {
                status = 1;
                questionModel.isDisLikeByYou = 0;
                questionModel.dislikeCount = questionModel.dislikeCount - 1;
            } else {
                questionModel.isDisLikeByYou = 1;
                questionModel.dislikeCount = questionModel.dislikeCount + 1;
            }

            if (questionModel.isLikeByYou == 1) {
                questionModel.likeCount = questionModel.likeCount - 1;
                questionModel.isLikeByYou = 0;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            LikeModel likeModel = new LikeModel(0, userId, String.valueOf(0), questionModel.id, String.valueOf(status));
            likeQuestionAnswer(this, likeModel, "");

            setLikeDislike();
        });

        shareImageView.setOnClickListener(view -> createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description));

        userImageview.setOnClickListener(view -> {
            Intent intent = new Intent(this, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            startActivity(intent);
        });

        userNameTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            startActivity(intent);
        });

        designationTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, OtherUserProfileScreen.class);
            intent.putExtra("userId", questionModel.userModel.id);
            startActivity(intent);
        });

        if (questionModel.MediaPostInfo.size() > 0) {
            imagesLinear.setVisibility(View.VISIBLE);
            Glide.with(this).load(questionModel.MediaPostInfo.get(0).media_url).into(imageView1);

            if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")){
                playImageView1.setVisibility(View.VISIBLE);
            }else{
                playImageView1.setVisibility(View.GONE);
            }
            imageView1.setOnClickListener(view -> {
                if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")){
                    Intent intent = new Intent(this, VideoScreen.class);
                    intent.putExtra("url", questionModel.MediaPostInfo.get(0).media_url);
                    startActivity(intent);
                }else {
                    Commons.displayImage(this, imageView1);
                }
            });

            if (questionModel.MediaPostInfo.size() > 1) {
                Glide.with(this).load(questionModel.MediaPostInfo.get(1).media_url).into(imageView2);

                if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")){
                    playImageView2.setVisibility(View.VISIBLE);
                }else{
                    playImageView2.setVisibility(View.GONE);
                }
            } else {
                imagesLinear.setWeightSum(1);
                imagesLinear.invalidate();
                imageView2.setVisibility(View.GONE);
            }

            if (questionModel.MediaPostInfo.size() > 2) {
                textCountView.setVisibility(View.VISIBLE);
                imagesCountTextView.setVisibility(View.VISIBLE);
                imagesCountTextView.setText("+" + (questionModel.MediaPostInfo.size() - 2));
            } else {
                textCountView.setVisibility(View.GONE);
                imagesCountTextView.setVisibility(View.GONE);
                imageView2.setOnClickListener(view -> {
                    if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")){
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("url", questionModel.MediaPostInfo.get(1).media_url);
                        startActivity(intent);
                    }else {
                        Commons.displayImage(this, imageView2);
                    }
                });
            }
        } else {
            imagesLinear.setVisibility(View.GONE);
        }

        answerEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 0) {
                    sendImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                    sendImageView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
                } else {
                    sendImageView.setImageTintList(null);
                    sendImageView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EFEFEF")));
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        sendImageView.setOnClickListener(view -> {

            String answerStr = answerEditText.getText().toString().trim();

            if (answerStr.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, "Please enter answer", false);
                return;
            }

            String commentText;
            StringBuilder sb = new StringBuilder();
            if (sendUsersToComment.size() > 0) {
                ArrayList<UserModel> users;
                users = sendUsersToComment;
                for (int j = 0; j < sendUsersToComment.size(); j++) {
                    boolean truefalse = false;
                    for (int k = 0; k < sendUsersToComment.size(); k++) {
                        if (sendUsersToComment.get(k).username.equalsIgnoreCase(sendUsersToComment.get(j).username)) {
                            if (truefalse) {
                                users.remove(sendUsersToComment.get(k));
                            }
                            truefalse = true;
                        }
                    }
                }
                sendUsersToComment = users;

                commentText = answerEditText.getText().toString().trim();
                for (int i = 0; i < sendUsersToComment.size(); i++) {
                    if (commentText.contains(sendUsersToComment.get(i).username)) {
                        commentText = commentText.replaceAll("@\\b" + sendUsersToComment.get(i).username.trim() + "\\b", "<u username=\"" + sendUsersToComment.get(i).username + "\">" + "@" + sendUsersToComment.get(i).username + "</u>");
                        if ((i + 1) == sendUsersToComment.size()) {
                            sb.append(sendUsersToComment.get(i).id);
                        } else {
                            sb.append(sendUsersToComment.get(i).id).append(",");
                        }
                    }
                }
            } else {
                commentText = answerEditText.getText().toString().trim();
            }

            answerModel = new AnswerModel();
            answerModel.answer = commentText;
            answerModel.fkQuestionId = questionModel.id;
            answerModel.fkParentAnswerId = fk_answer_id > 0 ? fk_answer_id : 0;
            answerModel.listuserid = sb.toString();

            if (uris.size() == 0) {
                answerModel.MediaPostInfo = new ArrayList<>();

                answerEditText.setText("");
                answerEditText.clearFocus();

                postAnswerV1(this, answerModel, "postanswer");
            } else {
                uploadImags();
            }
        });

        textCountView.setOnClickListener(view -> {
            Intent intent = new Intent(this, ImagesScreen.class);
            intent.putExtra("questionModel", questionModel);
            startActivity(intent);
        });

        imageUploadImageView.setOnClickListener(view -> {
            ImagePicker.Companion.with(this).crop().compress(1024)
                    .maxResultSize(1080, 1080).start();
        });

        sortedTextView.setOnClickListener(view -> shopPopup(this, sortedTextView));

        getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.getAnswers)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);

            if (fk_answer_id != 0) {
                if (adapterComments != null) {
                    adapterComments.setAdapter(answerModels, fk_answer_id, questionModel.id, holder);
                }
                crossImageView.performClick();
            } else {
                adapterComments = new AdapterComments(this, answerModels);
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterComments);
            }
        } else if (apiTag.equalsIgnoreCase("postanswer")) {
            getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
        } else if (apiTag.equalsIgnoreCase("imageuploadNew")) {
            String fullImageUrl = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            urls.add(fullImageUrl);
            setCounter();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
        }
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }

    private void shopPopup(final Activity context, TextView sortedTextView) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (layoutInflater != null) {
            View layout = layoutInflater.inflate(R.layout.popup_options_answers_v1, null);
            if (layout != null) {
                PopupWindow popup = new PopupWindow(context);
                popup.setContentView(layout);
                popup.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                TextView option1 = layout.findViewById(R.id.option1);
                TextView option2 = layout.findViewById(R.id.option2);
                TextView option3 = layout.findViewById(R.id.option3);
                ImageView option1ImageView = layout.findViewById(R.id.option1ImageView);
                ImageView option2ImageView = layout.findViewById(R.id.option2ImageView);
                ImageView option3ImageView = layout.findViewById(R.id.option3ImageView);

                option1ImageView.setVisibility(View.GONE);
                option2ImageView.setVisibility(View.GONE);
                option3ImageView.setVisibility(View.GONE);
                option1.setTextColor(getResources().getColor(R.color.black));
                option2.setTextColor(getResources().getColor(R.color.black));
                option3.setTextColor(getResources().getColor(R.color.black));

                if (whichSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(getResources().getColor(R.color.appGreen));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(getResources().getColor(R.color.appGreen));
                } else if (whichSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(getResources().getColor(R.color.appGreen));
                }

                option1.setOnClickListener(view -> {
                    whichSelected = 0;
                    sortedTextView.setText(option1.getText().toString().trim());
                    getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
                    popup.dismiss();
                });

                option2.setOnClickListener(view -> {
                    whichSelected = 1;
                    sortedTextView.setText(option2.getText().toString().trim());
                    getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
                    popup.dismiss();
                });

                option3.setOnClickListener(view -> {
                    whichSelected = 2;
                    sortedTextView.setText(option3.getText().toString().trim());
                    getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
                    popup.dismiss();
                });

                popup.setWidth(dpToPx(160, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);

                if (!popup.isShowing()) {
                    popup.showAtLocation(sortedTextView, Gravity.END, 35, sortedTextView.getHeight());
                }
            }
        }
    }

    private void setLikeDislike() {
        if (questionModel.isLikeByYou == 1) {
            likeImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
        } else {
            likeImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.textGrey)));
        }

        if (questionModel.isDisLikeByYou == 1) {
            dislikeImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.appGreen)));
        } else {
            dislikeImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.textGrey)));
        }

        likeCountTextView.setText(String.valueOf(questionModel.likeCount));
        dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
    }

    @Override
    public void commentReply(int id, String username, int position, UserModel user, TextView textView, AdapterComments.MyViewHolder holder,
                             boolean isReply) {
        this.fk_answer_id = id;
        this.holder = holder;
        if (isReply) {
            sendUsersToComment.add(user);
            textViewReply.setText("Replying to " + username);
            replyRelativeLayout.setVisibility(View.VISIBLE);

            answerEditText.requestFocus();

            answerEditText.setText("@" + username + " ");
            answerEditText.getEditableText().setSpan(new ForegroundColorSpan((getResources().getColor(R.color.appGreen))), 0, username.length() + 1,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

            int pos = answerEditText.getText().length();
            answerEditText.setSelection(pos);

            showKeyboard(this);
        } else {
            answerEditText.requestFocus();
            showKeyboard(this);
            getAnswerV1(this, questionModel.id, fk_answer_id, whichSelected, Commons.getAnswers);
        }
    }

    @Override
    public void report(int userId, int post_id) {
        ReportUserModel reportUserModel = new ReportUserModel(0, "1", post_id, userId, userId);
        reportpost(this, reportUserModel, "");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                Uri fileUri = data.getData();
                uris.add(fileUri);

                imageModels = new ArrayList<>();
                imageModels.add(new MediaPostModel(fileUri.getPath()));

                AdapterImages commentsImageAdapter = new AdapterImages(this, imageModels, true);
                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
                imagesRecyclerView.setLayoutManager(linearLayout);
                imagesRecyclerView.setAdapter(commentsImageAdapter);

                imagesRecyclerView.setVisibility(View.VISIBLE);
                imageUploadImageView.setVisibility(View.GONE);
            }
        }
    }

    public void removeImage() {
        imageModels = new ArrayList<>();
        uris = new ArrayList<>();

        imagesRecyclerView.setVisibility(View.GONE);
        imageUploadImageView.setVisibility(View.VISIBLE);
    }

    private void uploadImags() {
        total = uris.size();
        progressDialog = ProgressDialog.show(this);

        for (int i = 0; i < uris.size(); i++) {
            MultipartBody.Part part = prepareFilePart(uris.get(i).getPath());
            uploadImage(this, "imageuploadNew", part);
        }
    }

    private void setCounter() {
        apiCounter = apiCounter + 1;
        if (apiCounter == total) {

            if (!isDestroyed() && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }

            removeImage();

            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < urls.size(); i++) {
                if (urls.size() == (i + 1)) {
                    stringBuilder.append(urls.get(i));
                } else {
                    stringBuilder.append(urls.get(i)).append(",");
                }
            }

            ArrayList<MediaPostModel> mediaPostModels = new ArrayList<>();

            for (int i = 0; i < urls.size(); i++) {
                mediaPostModels.add(new MediaPostModel("1", urls.get(i), urls.get(i), "0"));
            }

            answerModel.MediaPostInfo = mediaPostModels;

            answerEditText.setText("");
            answerEditText.clearFocus();

            postAnswerV1(this, answerModel, "postanswer");
        }
    }

    @Override
    public void deleteAnswe(int id) {
        deleteAnswer(this, id, Commons.deleteAnswers);
    }
}