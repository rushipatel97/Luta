package com.luta.trees.activities;

import static com.luta.trees.activities.AskQuestionScreenV2.REQUEST_VIDEO_TRIMMER;
import static com.luta.trees.utils.Commons.callGalleryPermission;
import static com.luta.trees.utils.Commons.cleanUserTag;
import static com.luta.trees.utils.Commons.dpToPx;
import static com.luta.trees.utils.Commons.extractMentionedUserIds;
import static com.luta.trees.utils.Commons.formatMentions;
import static com.luta.trees.utils.Commons.galleryPermissionCheck;
import static com.luta.trees.utils.Commons.getLevel;
import static com.luta.trees.utils.Commons.postAnswers;
import static com.luta.trees.utils.Commons.removeAtBeforeUTag;
import static com.luta.trees.utils.Commons.showKeyboard;
import static com.luta.trees.utils.MentionParser.parseMentions;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.format.DateUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.iceteck.silicompressorr.FileUtils;
import com.iceteck.silicompressorr.SiliCompressor;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterComments;
import com.luta.trees.adapters.AdapterImages;
import com.luta.trees.adapters.SearchUserAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.MediaPostModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.MentionParser;
import com.luta.trees.utils.ProgressDialog;
import com.luta.trees.weisetechsocialtextview.WeisetechSocialTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tylersuehr.socialtextview.SocialTextView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MultipartBody;

public class AnswersScreen extends BaseActivity implements ResponseInterface, AdapterComments.LikeApiAnswer, AdapterComments.ReplyComment,
        AdapterComments.ReportUser, AdapterComments.DeleteAnswer, AdapterComments.OnEditAnswerListener {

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
    private TextView editTextView;
    private QuestionModel questionModel;
    private int whichSelected = 0;
    private int fk_answer_id = 0;
    private ArrayList<UserModel> sendUsersToComment = new ArrayList<>();
    private AdapterComments adapterComments;
    private RecyclerView imagesRecyclerView;
    private ScrollView scrollView;
    private ImageView imageUploadImageView;
    private ImageView sendImageView;
    private AdapterComments.MyViewHolder holder;
    private ArrayList<MediaPostModel> imageModels = new ArrayList<>();
    private ArrayList<Uri> uris = new ArrayList<>();
    private AnswerModel answerModel;
    private int apiCounter = 0;
    private int total = 0;
    private ArrayList<String> urls = new ArrayList<>();
    private ProgressDialog progressDialog;
    private TextView userNameTextView;
    private TextView questionTextView;
    private TextView designationTextView;
    private TextView timeTextView;
    private WeisetechSocialTextView descriptionTextView;
    private TextView commentTextView;
    private RoundedImageView imageView1;
    private RoundedImageView imageView2;
    private ImageView playImageView1;
    private ImageView playImageView2;
    private LinearLayout imagesLinear;
    private ConstraintLayout constraint;
    private TextView imagesCountTextView;
    private CircleImageView userImageview;
    private RoundedImageView textCountView;
    private final HashMap<Uri, String> urisVideo = new HashMap<>();
    private final HashMap<String, String> hashurls = new HashMap<>();
    private final HashMap<String, String> fullurls = new HashMap<>();
    private View metaDataView;
    private RoundedImageView metaImageView;
    private TextView metaTitleTextView;
    private TextView metaDescriptionTextView;
    private TextView metaUrlTextView;
    private Uri cameraImageUri = null;
    private ListPopupWindow listPopupWindow;
    private ArrayList<UserModel> usersListModels = new ArrayList<>();
    private RelativeLayout lytNonScrollView;
    private int fkReferenceID = -1;
    TextWatcher textWatcher;
    boolean isUpdating = false;
    Map<String, String> mentionToEmailMap = new LinkedHashMap<>();
    Map<String, String> mentionToEmailIDMap = new LinkedHashMap<>();
    private final ActivityResultLauncher<PickVisualMediaRequest> pickVideoLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    startTrimActivity(uri);
                }
            });
    private boolean isEdit;
    private int questionId = -1;
    private int answerId;
    private SearchUserAdapter searchAdapter;
    private int backgroundColor = 0;

    private void searchUserComment() {
        listPopupWindow = new ListPopupWindow(this);
        listPopupWindow.setOnItemClickListener((parent, view, position, id) -> {
            String displayName = usersListModels.get(position).full_name;
            String userID = String.valueOf(usersListModels.get(position).id);
            String mentionText = "@" + displayName;

            if (!mentionToEmailMap.containsKey(mentionText)) {
                mentionToEmailMap.put(mentionText, userID);
                if (!mentionToEmailIDMap.containsKey(mentionText)) {
                    mentionToEmailIDMap.put(mentionText, userID);
                }
                Log.d("MentionDebug", "Added: " + mentionText + " => " + userID);

                int cursorPos = answerEditText.getSelectionStart();
                Editable editable = answerEditText.getText();

                // 1. Find last `@` before cursor
                int atIndex = editable.toString().lastIndexOf('@', cursorPos - 1);
                if (atIndex != -1) {
                    // 2. Check if it's a valid start (start of line or after space)
                    if (atIndex == 0 || Character.isWhitespace(editable.charAt(atIndex - 1))) {
                        // 3. Remove partial mention
                        editable.delete(atIndex, cursorPos);
                        cursorPos = atIndex; // update cursor after delete
                    }
                }
                // 4. Insert the selected mention
                editable.insert(cursorPos, mentionText + " ");
                answerEditText.setSelection(cursorPos + mentionText.length() + 1);

            }
            listPopupWindow.dismiss();
        });
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                backgroundColor = LutaPreferences.getInstance().getAppColor(this);
            }
        }
        // TextWatcher to detect manual mention removals
        textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdating) return;  // ignore programmatic changes

                int cursorPos = answerEditText.getSelectionStart();
                String textUpToCursor = s.subSequence(0, cursorPos).toString();

                int atIndex = textUpToCursor.lastIndexOf('@');
                if (atIndex != -1 && (atIndex == 0 || Character.isWhitespace(textUpToCursor.charAt(atIndex - 1)))) {
                    String query = textUpToCursor.substring(atIndex + 1);
                    if (!query.contains(" ") && query.length() >= 2) {
                        // Call your search method here
                        searchUser(AnswersScreen.this, query, "searchuser");
                    }
                }
            }


            @Override
            public void afterTextChanged(Editable editable) {
                String text = editable.toString().trim();

                if (!text.isEmpty()) {
                    if (Commons.isLutaDemoEnable()) {
                        if (LutaPreferences.getInstance().hasCustomAppColor()) {
                            sendImageView.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                        }
                    } else {
                        sendImageView.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    }
                    sendImageView.setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
                } else {
                    sendImageView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EFEFEF")));
                    sendImageView.setColorFilter(null);  // remove icon color filter (back to original)
                }
                if (isUpdating) return;

                String currentText = editable.toString();

                // Match mentions with optional spaces, dots, @, etc.
                Set<String> mentionsInText = new HashSet<>();
                Matcher matcher = Pattern.compile("@[\\w@. ]+").matcher(currentText);
                while (matcher.find()) {
                    mentionsInText.add(matcher.group().trim());
                }

                // Remove any no-longer-visible mentions
                Iterator<Map.Entry<String, String>> iterator = mentionToEmailMap.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<String, String> entry = iterator.next();
                    if (!mentionsInText.contains(entry.getKey())) {
                        iterator.remove();
                        Log.d("MentionDebug", "Removed: " + entry.getKey());
                    }
                }
            }
        };
        answerEditText.addTextChangedListener(textWatcher);

    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            answerEditText.requestFocus();
            answerEditText.post(() -> {
                InputMethodManager imm = (InputMethodManager)
                        getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(answerEditText, InputMethodManager.SHOW_IMPLICIT);
            });
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_answer_new);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        //questionModel = getIntent().getParcelableExtra("questionModel");
        if (getIntent().hasExtra("fkReferenceID")) {
            fkReferenceID = getIntent().getIntExtra("fkReferenceID",0);
        }
        scrollView = findViewById(R.id.scrollView);
        constraint = findViewById(R.id.constraint);
        imagesRecyclerView = findViewById(R.id.imagesRecyclerView);
        answerEditText = findViewById(R.id.answerEditText);
        sendImageView = findViewById(R.id.sendImageView);
        imageUploadImageView = findViewById(R.id.imageUploadImageView);
        ImageView shareImageView = findViewById(R.id.shareImageView);
        recyclerView = findViewById(R.id.recyclerView);
        userImageview = findViewById(R.id.userImageview);
        sortedTextView = findViewById(R.id.sortedTextView);
        userNameTextView = findViewById(R.id.userNameTextView);
        questionTextView = findViewById(R.id.questionTextView);
        designationTextView = findViewById(R.id.designationTextView);
        timeTextView = findViewById(R.id.timeTextView);
        descriptionTextView = findViewById(R.id.descriptionTextView);
        commentTextView = findViewById(R.id.commentTextView);
        imageView1 = findViewById(R.id.imageView1);
        imageView2 = findViewById(R.id.imageView2);
        playImageView1 = findViewById(R.id.playImageView1);
        playImageView2 = findViewById(R.id.playImageView2);
        imagesLinear = findViewById(R.id.imagesLinear);
        imagesCountTextView = findViewById(R.id.imagesCountTextView);
        likeCountTextView = findViewById(R.id.likeCountTextView);
        dislikeCountTextView = findViewById(R.id.dislikeCountTextView);
        textCountView = findViewById(R.id.textCountView);
        dislikeImageView = findViewById(R.id.dislikeImageView);
        likeImageView = findViewById(R.id.likeImageView);
        crossImageView = findViewById(R.id.crossImageView);
        textViewReply = findViewById(R.id.textViewReply);
        replyRelativeLayout = findViewById(R.id.replyRelativeLayout);
        editTextView = findViewById(R.id.editTextView);
        ImageView dialog1 = findViewById(R.id.dialog1);
        lytNonScrollView = findViewById(R.id.lytNonScrollView);

        metaDataView = findViewById(R.id.metaDataView);
        metaImageView = metaDataView.findViewById(R.id.metaImageView);
        metaTitleTextView = metaDataView.findViewById(R.id.metaTitleTextView);
        metaDescriptionTextView = metaDataView.findViewById(R.id.metaDescriptionTextView);
        metaUrlTextView = metaDataView.findViewById(R.id.metaUrlTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                // descriptionTextView.setLinkTextColor(ColorStateList.valueOf(backgroundColor));
            }
        }
        editTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, AskQuestionScreenV2.class);
            intent.putExtra("isFromEdit", true);
            intent.putExtra("questionModel", questionModel);
            intent.putExtra("userModel", questionModel.userModel);
            startActivityForResult(intent, 121);
        });

        crossImageView.setOnClickListener(v -> {
            fk_answer_id = 0;
            replyRelativeLayout.setVisibility(View.GONE);
        });

        dialog1.setOnClickListener(view -> showEngagerDialog2());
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

            Commons.likeCount = questionModel.likeCount;
            Commons.postId = questionModel.id;
            Commons.isLikeUpdated = true;
            Commons.isLiked = questionModel.isLikeByYou;

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            LikeModel likeModel = new LikeModel(0, userId, String.valueOf(0), questionModel.id, String.valueOf(status));
            likeQuestionAnswer(this, likeModel, "");

            setLikeDislike();
        });

        likeCountTextView.setOnClickListener(view -> {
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

        shareImageView.setOnClickListener(view -> createDynamicLink(questionModel.id, 0, 0, questionModel.title, questionModel.description, questionModel.fkUserId));

        userImageview.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(this, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                startActivity(intent);
            }
        });

        userNameTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(this, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                startActivity(intent);
            }
        });

        designationTextView.setOnClickListener(view -> {
            if (questionModel.userModel.isUserBlockByYou != 1) {
                Intent intent = new Intent(this, OtherUserProfileScreen.class);
                intent.putExtra("userId", questionModel.userModel.id);
                startActivity(intent);
            }
        });

        sendImageView.setOnClickListener(view -> {

            String answerStr = answerEditText.getText().toString().trim();

            if (answerStr.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.str_please_enter_answer), false);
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
                        if (sendUsersToComment.get(k).full_name.equalsIgnoreCase(sendUsersToComment.get(j).full_name)) {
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
                    if (commentText.contains(sendUsersToComment.get(i).full_name)) {
                        commentText = commentText.replaceAll("@\\b" + sendUsersToComment.get(i).full_name.trim() + "\\b", "<u username=\"" + sendUsersToComment.get(i).full_name + "\">" + "@" + sendUsersToComment.get(i).full_name + "</u>");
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
            String removeUsertag;
            if (commentText.contains("<u username=")) {
                String removeUsertag1 = cleanUserTag(commentText);
                removeUsertag = removeAtBeforeUTag(removeUsertag1);
            } else {
                removeUsertag = commentText;
            }
            String userIds = extractMentionedUserIds(removeUsertag, mentionToEmailIDMap);
            System.out.println("Mentioned User IDs: " + userIds);
            String formattedAnswer = formatMentions(removeUsertag, mentionToEmailIDMap);
            answerModel = new AnswerModel();
            answerModel.answer = formattedAnswer;
            answerModel.fkQuestionId = questionModel.id;
            answerModel.fkParentAnswerId = fk_answer_id > 0 ? fk_answer_id : 0;
            if (sb.toString().isEmpty()){
                answerModel.listuserid = userIds;
            }else {
                answerModel.listuserid = sb.toString();
            }
            if (uris.size() == 0) {
                answerModel.MediaPostInfo = new ArrayList<>();

                answerEditText.setText("");
                answerEditText.clearFocus();
                if (isEdit) {
                    AnswerModel answerModel1 = new AnswerModel();
                    answerModel1.answer = formattedAnswer;
                    answerModel1.fkQuestionId = answerModel.fkQuestionId;
                    answerModel1.fkParentAnswerId = fk_answer_id;
                    answerModel1.listuserid =  userIds;
                    updateAnswer(this, answerId, answerModel1, postAnswers);
                } else {
                    postAnswerV1(this, answerModel, "postanswer");
                }

            } else {
                uploadImags();
            }
        });

        textCountView.setOnClickListener(view -> {
            Intent intent = new Intent(this, ImagesScreen.class);
            intent.putExtra("questionModel", questionModel);
            startActivity(intent);
        });

        imageUploadImageView.setOnClickListener(view -> showMediaDialog());

        sortedTextView.setOnClickListener(view -> shopPopup(this, sortedTextView));

        questionId = getIntent().getIntExtra("questionId", 0);
        getQuestionById(this, questionId, Commons.getQuestionsBYidApi);
        searchUserComment();

        popupWindowInitialize();
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.getQuestionsBYidApi)) {

            questionModel = QuestionModel.questionModel(jsonElement);

            Glide.with(this).load(questionModel.userModel.profile_image).placeholder(R.drawable.default_user).into(userImageview);
            userImageview.setOnClickListener(view -> Commons.displayImage(this, questionModel.userModel.profile_image));
            questionTextView.setText(questionModel.title);
            userNameTextView.setText(questionModel.userModel.full_name);
            designationTextView.setText(getLevel(questionModel.userModel.emulative_score, this));

            CharSequence dateStr = DateUtils.getRelativeTimeSpanString(questionModel.createdtimestamp * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
            timeTextView.setText(dateStr);

            String text = questionModel.description;
           descriptionTextView.setLinkText(text.trim());

           descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
                if (linkType == 16) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
                    startActivity(browserIntent);
                } else if (linkType == 1) {
                    Intent intent = new Intent(this, TrendingHashTagQuestions.class);
                    intent.putExtra("hashtag", matchedText);
                    startActivity(intent);
                }
            });

            if (!questionModel.metaUrl.equalsIgnoreCase("") &&
                    !questionModel.metaTitle.equalsIgnoreCase("") &&
                    !questionModel.metaDescription.equalsIgnoreCase("") &&
                    !questionModel.metaImage.equalsIgnoreCase("")) {
                metaTitleTextView.setText(questionModel.metaTitle);
                metaDescriptionTextView.setText(questionModel.metaDescription);
                metaUrlTextView.setText(questionModel.metaUrl);
                Glide.with(this).load(questionModel.metaImage).into(metaImageView);

                metaDataView.setVisibility(View.VISIBLE);
            } else {
                metaDataView.setVisibility(View.GONE);
            }

            likeCountTextView.setText(String.valueOf(questionModel.likeCount));
            dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
            commentTextView.setText(String.valueOf(questionModel.replyCount));

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (questionModel.fkUserId == userId) {
                editTextView.setVisibility(View.VISIBLE);
            } else {
                editTextView.setVisibility(View.GONE);
            }

            setLikeDislike();

            if (questionModel.MediaPostInfo.size() > 0) {
                constraint.setVisibility(View.VISIBLE);
                imagesLinear.setVisibility(View.VISIBLE);
                Glide.with(this).load(questionModel.MediaPostInfo.get(0).media_url).into(imageView1);

                if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")) {
                    playImageView1.setVisibility(View.VISIBLE);
                } else {
                    playImageView1.setVisibility(View.GONE);
                }
                imageView1.setOnClickListener(view -> {
                    if (questionModel.MediaPostInfo.get(0).media_type.equalsIgnoreCase("1")) {
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("url", questionModel.MediaPostInfo.get(0).media_url);
                        startActivity(intent);
                    } else {
                        Commons.displayImage(this, questionModel.MediaPostInfo.get(0).media_url);
                    }
                });

                if (questionModel.MediaPostInfo.size() > 1) {
                    Glide.with(this).load(questionModel.MediaPostInfo.get(1).media_url).into(imageView2);

                    if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")) {
                        playImageView2.setVisibility(View.VISIBLE);
                    } else {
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
                        if (questionModel.MediaPostInfo.get(1).media_type.equalsIgnoreCase("1")) {
                            Intent intent = new Intent(this, VideoScreen.class);
                            intent.putExtra("url", questionModel.MediaPostInfo.get(1).media_url);
                            startActivity(intent);
                        } else {
                            Commons.displayImage(this, questionModel.MediaPostInfo.get(1).media_url);
                        }
                    });
                }
            } else {
                imagesLinear.setVisibility(View.GONE);
                constraint.setVisibility(View.GONE);
            }

            if (scrollView.getVisibility() == View.GONE) {
                scrollView.setVisibility(View.VISIBLE);
            }

            getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
        } else if (apiTag.equalsIgnoreCase(Commons.getAnswers)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);

            if (fk_answer_id != 0) {
                crossImageView.performClick();
            }

            adapterComments = new AdapterComments(this, answerModels,fkReferenceID);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterComments);
            recyclerView.post(() -> {
                List<AnswerModel> comments =adapterComments.getCommentList();
                boolean isFound = false;
                int foundAt  = 0;
                for (int i = 0; i < comments.size(); i++) {
                    if(isFound){
                        continue;
                    }
                    if (comments.get(i).id == fkReferenceID) {
                        isFound = true;
                        foundAt = i;
                        break;
                    }
                }
                if(isFound) {
                    int notificationAt;
                    int heightOfViewBeforeRecyclerView = lytNonScrollView.getHeight();

                    RecyclerView.ViewHolder viewHolder = recyclerView.findViewHolderForAdapterPosition(foundAt);

                    if (viewHolder != null) {
                        View viewToHighlight = viewHolder.itemView;

                        // Get the top position of the view relative to the RecyclerView
                        int topOffset = viewToHighlight.getTop();

                        // Total scroll offset = fixed views + offset inside RecyclerView
                        notificationAt = heightOfViewBeforeRecyclerView + topOffset;

                        scrollView.smoothScrollTo(0, notificationAt);
                    } else {
                        // View is not laid out yet (not visible); optionally scroll to position first
                        recyclerView.scrollToPosition(foundAt);

                        // Post scroll action after layout
                        int finalFoundAt = foundAt;
                        recyclerView.post(() -> {
                            RecyclerView.ViewHolder vh = recyclerView.findViewHolderForAdapterPosition(finalFoundAt);
                            if (vh != null) {
                                int topOffset = vh.itemView.getTop();
                                int scrollY = lytNonScrollView.getHeight() + topOffset;
                                scrollView.smoothScrollTo(0, scrollY);
                            }
                        });
                    }

                }
            });

            questionModel.replyCount = answerModels.size();
            commentTextView.setText(String.valueOf(questionModel.replyCount));
            Commons.commentCount = questionModel.replyCount;
            Commons.postId = questionModel.id;
            Commons.isCommentUpdated = true;

        } else if (apiTag.equalsIgnoreCase(Commons.getAnswersChild)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);
            if (fk_answer_id != 0) {
                if (adapterComments != null) {
                    adapterComments.setAdapter(answerModels, fk_answer_id, questionModel.id, holder);
                }
                crossImageView.performClick();
            }
        } else if (apiTag.equalsIgnoreCase("postanswer")) {
            removeImage();
            getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
        } else if (apiTag.startsWith("imageuploadNew")) {
            String fullImageUrl = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            urls.add(fullImageUrl);
            String[] apiTags = apiTag.split(":");
            if (apiTags.length > 1) {
                String uri = apiTags[1];
                for (int i = 0; i < uris.size(); i++) {
                    if (uris.get(i).getPath().equalsIgnoreCase(uri)) {
                        fullurls.put(uri, fullImageUrl);
                        break;
                    }
                }
            }
            setCounter();
        } else if (apiTag.startsWith("iimageuploadNew")) {
            String[] apiTags = apiTag.split(":");
            if (apiTags.length > 2) {
                String uri = apiTags[2];
                for (int i = 0; i < uris.size(); i++) {
                    if (uris.get(i).getPath().equalsIgnoreCase(uri)) {
                        String fullImageUrl = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
                        hashurls.put(uri, fullImageUrl);
                        break;
                    }
                }
            }
            setCounter();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            getAnswerV1(this, questionModel.id, 0, whichSelected, Commons.getAnswers);
        }else if (apiTag.startsWith("searchuser")) {
            Gson gson = new Gson();
            String jsonString = gson.toJson(jsonElement);
            Log.d("searchUser==>", jsonString);
            usersListModels.clear();
            usersListModels = UserModel.getUserModelList(jsonElement);

            searchAdapter.clear();
            searchAdapter.addAll(usersListModels);
            searchAdapter.notifyDataSetChanged();

            if (!usersListModels.isEmpty() && answerEditText.isFocused()) {
                listPopupWindow.show();
            } else {
                listPopupWindow.dismiss();
            }

        } else if (apiTag.equalsIgnoreCase(postAnswers)) {
            removeImage();
            getQuestionById(this, questionId, Commons.getQuestionsBYidApi);
        }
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

                option1ImageView.setVisibility(View.INVISIBLE);
                option2ImageView.setVisibility(View.INVISIBLE);
                option3ImageView.setVisibility(View.INVISIBLE);
                option1.setTextColor(ContextCompat.getColor(context, R.color.black));
                option2.setTextColor(ContextCompat.getColor(context, R.color.black));
                option3.setTextColor(ContextCompat.getColor(context, R.color.black));

                if (whichSelected == 0) {
                    option1ImageView.setVisibility(View.VISIBLE);
                    option1.setTextColor(ContextCompat.getColor(context, R.color.appColor));
                } else if (whichSelected == 1) {
                    option2ImageView.setVisibility(View.VISIBLE);
                    option2.setTextColor(ContextCompat.getColor(context, R.color.appColor));
                } else if (whichSelected == 2) {
                    option3ImageView.setVisibility(View.VISIBLE);
                    option3.setTextColor(ContextCompat.getColor(context, R.color.appColor));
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

                popup.setWidth(dpToPx(180, this));
                popup.setHeight(LinearLayout.LayoutParams.WRAP_CONTENT);
                popup.setFocusable(true);

                if (!popup.isShowing()) {
                    popup.showAsDropDown(sortedTextView);
                }

                View container = popup.getContentView().getRootView();
                if (container != null) {
                    WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
                    WindowManager.LayoutParams p = (WindowManager.LayoutParams) container.getLayoutParams();
                    p.flags = WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                    p.dimAmount = 0.3f;
                    if (wm != null) {
                        wm.updateViewLayout(container, p);
                    }
                }
            }
        }
    }

    private void setLikeDislike() {
        if (questionModel.isLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    likeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.appColor)));
                }
            } else {
                likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.appColor)));
            }
            likeImageView.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.like_new_filled));
        } else {
            likeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.textGrey)));
            likeImageView.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.like_new));
        }

        if (questionModel.isDisLikeByYou == 1) {
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    dislikeImageView.setImageTintList(ColorStateList.valueOf(backgroundColor));
                } else {
                    dislikeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.appColor)));
                }
            } else {
                dislikeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.appColor)));
            }

        } else {
            dislikeImageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.textGrey)));
        }

        likeCountTextView.setText(String.valueOf(questionModel.likeCount));
        dislikeCountTextView.setText(String.valueOf(questionModel.dislikeCount));
    }

    @Override
    public void report(int userId, int post_id) {
        FlagPostModel reportUserModel = new FlagPostModel(0, userId, post_id, "1");
        flagPost(this, reportUserModel, "");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && requestCode == 121) {
            setResult(RESULT_OK);
            finish();
        } else if (resultCode == RESULT_OK && requestCode == 222) {
            if (data != null) {
                Uri vid = data.getData();
                startTrimActivity(vid);
            }

        } else if (requestCode == REQUEST_VIDEO_TRIMMER && resultCode == RESULT_OK) {
            if (data != null) {
                final Uri selectedUri = data.getData();
                if (selectedUri != null) {
                    startTrimActivity(selectedUri);
                }
            } else {
                if (!isDestroyed()) {
                    showMessage(getString(R.string.str_cannot_retrieve_selected_video));
                }
            }
        } else if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                Uri fileUri = data.getData();
                uris.add(fileUri);

                imageModels = new ArrayList<>();
                MediaPostModel mediaPostModel = new MediaPostModel(fileUri.getPath());
                mediaPostModel.media_type = "0";
                imageModels.add(mediaPostModel);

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
        urls = new ArrayList<>();

        imagesRecyclerView.setVisibility(View.GONE);
        imageUploadImageView.setVisibility(View.VISIBLE);
    }

    private void uploadImags() {
        total = uris.size();
        progressDialog = ProgressDialog.show(this);

        for (int i = 0; i < uris.size(); i++) {
            if (uris.get(i).getPath().contains(".mp4") || uris.get(i).getPath().contains(".MOV") || uris.get(i).getPath().contains(".mov") || uris.get(i).getPath().contains(".mkv")) {
                total = total + 1;
            }
        }

        for (int i = 0; i < uris.size(); i++) {
            MultipartBody.Part part;
            if (uris.get(i).getPath().contains(".mp4") || uris.get(i).getPath().contains(".MOV") || uris.get(i).getPath().contains(".mov") || uris.get(i).getPath().contains(".mkv")) {
                part = prepareFilePart(uris.get(i).getPath());

                String path = urisVideo.get(uris.get(i));
                MultipartBody.Part thumbImage = prepareFilePart(path);
                uploadImage(this, "iimageuploadNew" + ":" + path + ":" + uris.get(i).getPath(), thumbImage);
            } else {
                String filePath = SiliCompressor.with(this).compress(uris.get(i).getPath(), Commons.createImageFile(this));
                part = prepareFilePart(filePath);

            }
            uploadImage(this, "imageuploadNew" + ":" + uris.get(i).getPath(), part);
        }
    }

    private void setCounter() {
        apiCounter = apiCounter + 1;
        if (apiCounter == total) {

            if (!isDestroyed() && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }

            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < urls.size(); i++) {
                if (urls.size() == (i + 1)) {
                    stringBuilder.append(urls.get(i));
                } else {
                    stringBuilder.append(urls.get(i)).append(",");
                }
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            ArrayList<MediaPostModel> mediaPostModels = new ArrayList<>();

            for (int i = 0; i < urls.size(); i++) {
                if (urls.get(i).contains(".mp4") || urls.get(i).contains(".MOV") || urls.get(i).contains(".mov") || urls.get(i).contains(".mkv")) {
                    for (Map.Entry<String, String> e : fullurls.entrySet()) {
                        String key = e.getKey();
                        String value = e.getValue();

                        if (value.equalsIgnoreCase(urls.get(i))) {
                            String finalThumbUrl = hashurls.get(key);
                            mediaPostModels.add(new MediaPostModel("0", urls.get(i), finalThumbUrl, "1"));
                            break;
                        }
                    }
                } else {
                    mediaPostModels.add(new MediaPostModel("0", urls.get(i), urls.get(i), "0"));
                }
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

    private void pickFromGallery() {
        if (galleryPermissionCheck(this)) {
            callGalleryPermission(this);
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pickVideoLauncher.launch(new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.VideoOnly.INSTANCE)
                        .build());
            } else {
                Intent intent = new Intent();
                intent.setType("video/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                startActivityForResult(Intent.createChooser(intent, "Select Video"), REQUEST_VIDEO_TRIMMER);
            }

        }
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void commentReply(int id, String username, int position, UserModel user, TextView textView, AdapterComments.MyViewHolder holder,
                             boolean isReply) {
        this.fk_answer_id = id;
        this.holder = holder;
        isEdit = false;
        if (isReply) {
            sendUsersToComment.add(user);
            textViewReply.setText("Replying to " + username);
            replyRelativeLayout.setVisibility(View.VISIBLE);

            answerEditText.requestFocus();

            mentionToEmailIDMap.clear();
            mentionToEmailMap.clear();
            if (!mentionToEmailMap.containsKey(username)) {
                mentionToEmailMap.put(username, String.valueOf(user.id));
                if (!mentionToEmailIDMap.containsKey(username)) {
                    mentionToEmailIDMap.put(username, String.valueOf(user.id));
                }
            }
            answerEditText.setText("@" + username + " ");
            answerEditText.getEditableText().setSpan(new ForegroundColorSpan((getResources().getColor(R.color.black))), 0, username.length() + 1,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

            int pos = answerEditText.getText().length();
            answerEditText.setSelection(pos);

            showKeyboard(this);
        } else {
            getAnswerV1(this, questionModel.id, fk_answer_id, whichSelected, Commons.getAnswersChild);
        }
    }

    private void startTrimActivity(@NonNull Uri uri) {
        progressDialog = ProgressDialog.show(this);
        finalVideoCompression(FileUtils.getPath(this, uri), FileUtils.getPath(this, uri), AnswersScreen.this);
    }

    private void showMediaDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_media);

        TextView imageTextView = dialog.findViewById(R.id.imageTextView);
        TextView videoTextView = dialog.findViewById(R.id.videoTextView);

        imageTextView.setOnClickListener(view -> {
            dialog.dismiss();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                showImageDialog();
            } else {
                ImagePicker.Companion.with(this).crop().compress(1024).maxResultSize(1080, 1080).start();
            }

        });

        videoTextView.setOnClickListener(view -> {
            dialog.dismiss();
            showVideoDialog();
        });

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        dialog.show();
    }

    private void showImageDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_media);

        TextView imageTextView = dialog.findViewById(R.id.imageTextView);
        TextView videoTextView = dialog.findViewById(R.id.videoTextView);
        TextView infoText = dialog.findViewById(R.id.infoText);

        infoText.setText(getResources().getString(R.string.str_image));
        imageTextView.setText(getResources().getString(R.string.str_capture));
        videoTextView.setText(getResources().getString(R.string.str_gallery));

        imageTextView.setOnClickListener(view -> {
            dialog.dismiss();

            if (galleryPermissionCheck(this)) {
                callGalleryPermission(this);
            } else {
                openCamera();
            }
        });

        videoTextView.setOnClickListener(view -> {
            dialog.dismiss();
            pickImageLauncher.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        dialog.show();
    }

    private void openCamera() {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, "image_" + System.currentTimeMillis() + ".jpg");
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");

        // Insert an empty image into the MediaStore
        Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if (uri != null) {
            cameraImageUri = uri;
            takePictureLauncher.launch(uri);
        }
    }

    private final ActivityResultLauncher<Uri> takePictureLauncher =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), success -> {
                if (success) {
                    if (cameraImageUri != null) {
                        String realPath = Commons.getRealPathFromUri(this, cameraImageUri);

                        if (realPath != null && !realPath.isEmpty()) {
                            Uri fileUri = Uri.parse(realPath);
                            uris.add(fileUri);

                            imageModels = new ArrayList<>();
                            MediaPostModel mediaPostModel = new MediaPostModel(fileUri.getPath());
                            mediaPostModel.media_type = "0";
                            imageModels.add(mediaPostModel);

                            AdapterImages commentsImageAdapter = new AdapterImages(this, imageModels, true);
                            LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
                            imagesRecyclerView.setLayoutManager(linearLayout);
                            imagesRecyclerView.setAdapter(commentsImageAdapter);

                            imagesRecyclerView.setVisibility(View.VISIBLE);
                            imageUploadImageView.setVisibility(View.GONE);
                        }

                    }
                }
            });

    private final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    String realPath = Commons.getRealPathFromUri(this, uri);

                    if (realPath != null && !realPath.isEmpty()) {
                        Uri fileUri = Uri.parse(realPath);
                        uris.add(fileUri);

                        imageModels = new ArrayList<>();
                        MediaPostModel mediaPostModel = new MediaPostModel(fileUri.getPath());
                        mediaPostModel.media_type = "0";
                        imageModels.add(mediaPostModel);

                        AdapterImages commentsImageAdapter = new AdapterImages(this, imageModels, true);
                        LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
                        imagesRecyclerView.setLayoutManager(linearLayout);
                        imagesRecyclerView.setAdapter(commentsImageAdapter);

                        imagesRecyclerView.setVisibility(View.VISIBLE);
                        imageUploadImageView.setVisibility(View.GONE);
                    }

                }
            });

    @SuppressLint("SetTextI18n")
    private void showVideoDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_media);

        TextView imageTextView = dialog.findViewById(R.id.imageTextView);
        TextView videoTextView = dialog.findViewById(R.id.videoTextView);
        TextView infoText = dialog.findViewById(R.id.infoText);

        infoText.setText("Video");
        imageTextView.setText("Capture");
        videoTextView.setText("Gallery");

        imageTextView.setOnClickListener(view -> {
            dialog.dismiss();

            if (galleryPermissionCheck(this)) {
                callGalleryPermission(this);
            } else {
                Intent takeVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
                takeVideoIntent.putExtra(MediaStore.EXTRA_OUTPUT, Environment.getExternalStorageDirectory().getPath() + "." + Calendar.getInstance().getTimeInMillis() + "captured.mp4");
                startActivityForResult(takeVideoIntent, 222);
            }
        });

        videoTextView.setOnClickListener(view -> {
            dialog.dismiss();
            pickFromGallery();
        });

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        dialog.show();
    }

    public void dismissProgressDialog() {
        if (!isDestroyed() && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    public void videoSet(String videoImage, String videoPath) {
        uris.add(Uri.parse(videoPath));
        urisVideo.put(Uri.parse(videoPath), videoImage);

        dismissProgressDialog();

        uris.add(Uri.parse(videoPath));

        imageModels = new ArrayList<>();
        MediaPostModel mediaPostModel = new MediaPostModel(videoPath);
        mediaPostModel.media_type = "1";
        imageModels.add(mediaPostModel);

        AdapterImages commentsImageAdapter = new AdapterImages(this, imageModels, true);
        LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        imagesRecyclerView.setLayoutManager(linearLayout);
        imagesRecyclerView.setAdapter(commentsImageAdapter);

        imagesRecyclerView.setVisibility(View.VISIBLE);
        imageUploadImageView.setVisibility(View.GONE);
    }
    private void showEngagerDialog2() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_engager_2);

        TextView okText = dialog.findViewById(R.id.okText);

        okText.setOnClickListener(view -> dialog.dismiss());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        dialog.show();
    }
    @Override
    public void onEditAnswer(AnswerModel model, boolean isEdit1, boolean isReply, int fkParentAnswerId) {
        isEdit = isEdit1;
        fk_answer_id = fkParentAnswerId;
        answerId = model.id;
        List<MentionParser.Mention> mentions = parseMentions(model.answer);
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
                if (!m.attributeValue.isEmpty()) {
                    if (!mentionToEmailMap.containsKey(m.innerText)) {
                        mentionToEmailMap.put(m.innerText, String.valueOf(m.attributeValue));
                        if (!mentionToEmailIDMap.containsKey(m.innerText)) {
                            mentionToEmailIDMap.put(m.innerText, String.valueOf(m.attributeValue));
                        }
                    }
                }
                // Add the mention with color span
                int start = builder.length();
                builder.append(m.innerText).append(" ");
                int end = builder.length();
                builder.setSpan(
                        new ForegroundColorSpan(getResources().getColor(R.color.black)),
                        start, end,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );

                // Update lastEnd after this mention
                lastEnd = mentionStart + ("<u " + m.attributeName + "=\"" + m.attributeValue + "\">" + m.innerText + "</u>").length();
            }

            if (lastEnd < model.answer.length()) {
                String tail = model.answer.substring(lastEnd);
                builder.append(tail).append(" ");
            }
            answerEditText.setText(builder);
            int textLength = answerEditText.getText().length();  // no need to convert to string
            if (textLength > 0) {
                answerEditText.getEditableText().setSpan(
                        new ForegroundColorSpan(getResources().getColor(R.color.black)),
                        0,
                        textLength,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }
        } else {
            answerEditText.setText(model.answer);
        }

        answerEditText.setSelection(answerEditText.getText().length());
    }

    private void popupWindowInitialize(){
        /*List Popup Window code*/
        searchAdapter = new SearchUserAdapter(this, usersListModels);
        listPopupWindow.setAdapter(searchAdapter);
        listPopupWindow.setAnchorView(answerEditText);
        listPopupWindow.setModal(false);
        listPopupWindow.setSoftInputMode(ListPopupWindow.INPUT_METHOD_NEEDED);
        // Set height in dp
        int popupHeightDp = 220;
        float density = getResources().getDisplayMetrics().density;
        int popupHeightPx = (int) (popupHeightDp * density + 0.5f);

        // Set height and offset to show above
        listPopupWindow.setHeight(popupHeightPx);
        listPopupWindow.setVerticalOffset(-popupHeightPx);

        answerEditText.getViewTreeObserver().addOnGlobalLayoutListener(() -> {
            int[] location = new int[2];
            answerEditText.getLocationOnScreen(location);
            int anchorY = location[1];

            Rect r = new Rect();
            answerEditText.getWindowVisibleDisplayFrame(r);
            int availableHeightAbove = anchorY - r.top;

            int popupHeight = Math.min(availableHeightAbove - 20, popupHeightPx); // Leave 20px margin
            listPopupWindow.setHeight(popupHeight);
            listPopupWindow.setAnchorView(answerEditText);
            listPopupWindow.setVerticalOffset(-(answerEditText.getHeight() + popupHeight));
        });
    }
}