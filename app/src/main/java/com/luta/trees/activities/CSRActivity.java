package com.luta.trees.activities;

import static com.luta.trees.activities.AskQuestionScreenV2.REQUEST_VIDEO_TRIMMER;
import static com.luta.trees.utils.Commons.callGalleryPermission;
import static com.luta.trees.utils.Commons.cleanUserTag;
import static com.luta.trees.utils.Commons.extractMentionedUserIds;
import static com.luta.trees.utils.Commons.formatMentions;
import static com.luta.trees.utils.Commons.galleryPermissionCheck;
import static com.luta.trees.utils.Commons.postAnswers;
import static com.luta.trees.utils.Commons.removeAtBeforeUTag;
import static com.luta.trees.utils.Commons.showKeyboard;
import static com.luta.trees.utils.Commons.viewPdf;
import static com.luta.trees.utils.MentionParser.parseMentions;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.iceteck.silicompressorr.FileUtils;
import com.iceteck.silicompressorr.SiliCompressor;
import com.luta.trees.PDFView;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterChallengesComments;
import com.luta.trees.adapters.AdapterImages;
import com.luta.trees.adapters.SearchUserAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CSRModel;
import com.luta.trees.models.FlagPostModel;
import com.luta.trees.models.LikeModel;
import com.luta.trees.models.ListCommentModel;
import com.luta.trees.models.MediaPostModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.MentionParser;
import com.luta.trees.utils.ProgressDialog;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.YouTubePlayerUtils;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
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

import okhttp3.MultipartBody;

public class CSRActivity extends BaseActivity implements ResponseInterface, AdapterChallengesComments.LikeApiAnswer, AdapterChallengesComments.ReplyComment, AdapterChallengesComments.ReportUser, AdapterChallengesComments.DeleteAnswer, AdapterChallengesComments.OnEditAnswerListener {
    private final HashMap<Uri, String> urisVideo = new HashMap<>();
    private final HashMap<String, String> hashurls = new HashMap<>();
    private final HashMap<String, String> fullurls = new HashMap<>();
    TextWatcher textWatcher;
    boolean isUpdating = false;
    Map<String, String> mentionToEmailMap = new LinkedHashMap<>();
    Map<String, String> mentionToEmailIDMap = new LinkedHashMap<>();
    private ImageView shareIv,likeImageView, crossImageView,imageUploadImageView,sendImageView,csrImage;
    int backgroundColor = 0;
    private PDFView pdfView;

    private TextView challengesNameTv, likeCountTextView, commentTextView, textViewReply;
    private CSRModel csrModel;

    private AdapterChallengesComments adapterComments;

    private int apiCounter = 0;
    private ArrayList<Uri> uris = new ArrayList<>();
    private RecyclerView recyclerViewForComments, imagesRecyclerView;
    private ScrollView commentNestedScroll;
    private RelativeLayout lytNonScrollView,replyRelativeLayout;
    private EditText answerEditText;
    private int fk_answer_id = 0;
    private ArrayList<String> urls = new ArrayList<>();
    private ProgressDialog progressDialog;
    private final ActivityResultLauncher<PickVisualMediaRequest> pickVideoLauncher = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
        if (uri != null) {
            startTrimActivity(uri);
        }
    });
    private ArrayList<MediaPostModel> imageModels = new ArrayList<>();
    private final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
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
    private AdapterChallengesComments.MyViewHolder holder;
    private ArrayList<UserModel> sendUsersToComment = new ArrayList<>();
    private ListCommentModel answerModel;
    private ListCommentModel listCommentModel;
    private int total = 0;
    private boolean isFromChallengeFeed = false;
    private Uri cameraImageUri = null;
    private final ActivityResultLauncher<Uri> takePictureLauncher = registerForActivityResult(new ActivityResultContracts.TakePicture(), success -> {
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
    private ArrayList<UserModel> usersListModels = new ArrayList<>();
    private ListPopupWindow listPopupWindow;
    private int fkReferenceID = -1;
    private boolean isEdit;
    private boolean isReply;
    private int commentId;
    private int fkcommentId;
    private SearchUserAdapter searchAdapter;
    private PlayerView csrPlayer;
    private ProgressBar progressBar;
    private WebView webView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_csractivity);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                backgroundColor = LutaPreferences.getInstance().getAppColor(this);
            }
        }
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        shareIv = findViewById(R.id.shareIv);
        challengesNameTv = findViewById(R.id.challengesNameTv);
        View viewLine2 = findViewById(R.id.viewLine2);
        View viewLine3 = findViewById(R.id.viewLine3);
        likeCountTextView = findViewById(R.id.likeCountTextView);
        RelativeLayout commentSubView = findViewById(R.id.commentSubView);
        likeImageView = findViewById(R.id.likeImageView);
        ImageView commentImageView = findViewById(R.id.commentImageView);
        commentTextView = findViewById(R.id.commentTextView);
        ImageView shareImageView = findViewById(R.id.shareImageView);
        recyclerViewForComments = findViewById(R.id.recyclerViewForComments);
        commentNestedScroll = findViewById(R.id.commentScroll);
        lytNonScrollView = findViewById(R.id.lytNonScrollView);
        replyRelativeLayout = findViewById(R.id.replyRelativeLayout);
        textViewReply = findViewById(R.id.textViewReply);
        crossImageView = findViewById(R.id.crossImageView);
        imagesRecyclerView = findViewById(R.id.imagesRecyclerView);
        answerEditText = findViewById(R.id.answerEditText);
        imageUploadImageView = findViewById(R.id.imageUploadImageView);
        sendImageView = findViewById(R.id.sendImageView);
        csrPlayer = findViewById(R.id.csrPlayerView);
        csrImage = findViewById(R.id.csrImage);
        pdfView = findViewById(R.id.csrPdfView);
        progressBar = findViewById(R.id.csrProgressBar);
        webView = findViewById(R.id.csrWebView);

        Gson gson = new Gson();
        csrModel = gson.fromJson(getIntent().getStringExtra("csrModel"), CSRModel.class);
        isFromChallengeFeed = getIntent().getBooleanExtra("isFromCSR", false);
        if (getIntent().hasExtra("groupId")) {
            fkReferenceID = getIntent().getIntExtra("groupId", 0);
        }

        backIcon.setOnClickListener(v -> finish());

        shareIv.setOnClickListener(v -> createLinkForChallengesShare());


        shareImageView.setOnClickListener(view -> createDynamicLink(csrModel.id, 0, 0, csrModel.name, "", csrModel.fk_customer_id));

        likeImageView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (csrModel.isLikeByYou == 1) {
                status = 1;
                csrModel.isLikeByYou = 0;
                csrModel.likeCount = csrModel.likeCount - 1;
            } else {
                csrModel.isLikeByYou = 1;
                csrModel.likeCount = csrModel.likeCount + 1;
            }

            Commons.likeCount = csrModel.likeCount;
            Commons.postId = csrModel.id;
            Commons.isLikeUpdated = true;
            Commons.isLiked = csrModel.isLikeByYou;

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            LikeModel likeModel = new LikeModel(0, userId, String.valueOf(5), csrModel.id, String.valueOf(status));
            likeQuestionAnswer(this, likeModel, "");

            setLikeDislike();
        });

        likeCountTextView.setOnClickListener(view -> {
            //0 Upvote, 1 Unvote, 2 Downvote

            int status = 0;
            if (csrModel.isLikeByYou == 1) {
                status = 1;
                csrModel.isLikeByYou = 0;
                csrModel.likeCount = csrModel.likeCount - 1;
            } else {
                csrModel.isLikeByYou = 1;
                csrModel.likeCount = csrModel.likeCount + 1;
            }

            Commons.likeCount = csrModel.likeCount;
            Commons.postId = csrModel.id;
            Commons.isLikeUpdated = true;
            Commons.isLiked = csrModel.isLikeByYou;

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            LikeModel likeModel = new LikeModel(0, userId, String.valueOf(4), csrModel.id, String.valueOf(status));
            likeQuestionAnswer(this, likeModel, "");

            setLikeDislike();
        });

        imageUploadImageView.setOnClickListener(view -> showMediaDialog());

        crossImageView.setOnClickListener(v -> {
            fk_answer_id = 0;
            replyRelativeLayout.setVisibility(View.GONE);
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
            answerModel = new ListCommentModel();
            answerModel.comment = formattedAnswer;
            answerModel.fk_post_id = csrModel.id;
            answerModel.comment_type = "18";
            if (sb.toString().isEmpty()) {
                answerModel.listuserid = userIds;
            } else {
                answerModel.listuserid = sb.toString();
            }
            if (uris.size() == 0) {
                answerModel.MediaPostInfo = new ArrayList<>();

                answerEditText.setText("");
                answerEditText.clearFocus();
                if (isEdit) {
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    listCommentModel = new ListCommentModel();
                    listCommentModel.comment = formattedAnswer;
                    listCommentModel.fkUserId = userId;
                    listCommentModel.fk_post_id = answerModel.fk_post_id;
                    listCommentModel.comment_type = "18";
                    listCommentModel.listuserid = userIds;
                    if (isReply) {
                        listCommentModel.fk_comment_id = fkcommentId;
                        updateCommentReply(this, String.valueOf(commentId), listCommentModel, postAnswers);
                    } else {
                        updateComment(this, String.valueOf(commentId), listCommentModel, postAnswers);
                    }
                } else {
                    if (replyRelativeLayout.getVisibility() == View.VISIBLE) {
                        answerModel.fk_comment_id = fk_answer_id;
                        postReplayComments(this, answerModel, "postanswer");
                    } else {
                        postComments(this, answerModel, "postanswer");
                    }
                }
            } else {
                uploadImags();
            }
        });
        if (isFromChallengeFeed) {
            getListComments(this, String.valueOf(csrModel.id), "18", Commons.getListComments);
        } else {
            viewLine3.setVisibility(View.INVISIBLE);
            viewLine2.setVisibility(View.INVISIBLE);
            likeImageView.setVisibility(View.GONE);
            likeCountTextView.setVisibility(View.GONE);
            commentImageView.setVisibility(View.GONE);
            commentTextView.setVisibility(View.GONE);
            shareImageView.setVisibility(View.GONE);
            recyclerViewForComments.setVisibility(View.GONE);
            commentSubView.setVisibility(View.GONE);
        }
        searchUserComment();

        popupWindowInitialize();
        setUI();
    }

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
                        searchUser(CSRActivity.this, query, "searchuser");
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
            pickImageLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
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

    private void pickFromGallery() {
        if (galleryPermissionCheck(this)) {
            callGalleryPermission(this);
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pickVideoLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.VideoOnly.INSTANCE).build());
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
    private void setUI() {
        challengesNameTv.setText(csrModel.name);
        String urlStr = csrModel.url;
        int urlStatus = csrModel.status;  // CSR file type: 0=video,1=audio,2=docs,3=image
        if (urlStatus == 0) {
            lytNonScrollView.setVisibility(View.VISIBLE);
            pdfView.setVisibility(View.GONE);
            csrImage.setVisibility(View.GONE);
            webView.setVisibility(View.VISIBLE);
            if (urlStr.contains("youtube.com") || urlStr.contains("youtu.be")) {
                csrPlayer.setVisibility(View.GONE);
                String videoId = extractVideoId(urlStr);
                YouTubePlayerView youTubePlayerView = findViewById(R.id.youtube_player_view);
                youTubePlayerView.setVisibility(View.VISIBLE);

                // Add lifecycle observer
                getLifecycle().addObserver(youTubePlayerView);

                // Set player listener
                youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
                    @Override
                    public void onReady(YouTubePlayer youTubePlayer) {
                        youTubePlayer.loadVideo(videoId, 0);
                    }
                });
            } else {
                csrPlayer.setVisibility(View.VISIBLE);
                ExoPlayer player = new ExoPlayer.Builder(this).build();
                csrPlayer.setPlayer(player);

                MediaItem mediaItem = MediaItem.fromUri(csrModel.url);
                player.setMediaItem(mediaItem);

                player.prepare();
                player.play();
            }

        }
        else if (urlStatus == 2) {
            lytNonScrollView.setVisibility(View.VISIBLE);
            csrPlayer.setVisibility(View.GONE);
            webView.setVisibility(View.GONE);
            pdfView.setVisibility(View.VISIBLE);
            csrImage.setVisibility(View.VISIBLE);
            loadPdfPreview(urlStr.trim());
        }
        else if (urlStatus == 3) {
            lytNonScrollView.setVisibility(View.VISIBLE);
            pdfView.setVisibility(View.GONE);
            webView.setVisibility(View.GONE);
            csrPlayer.setVisibility(View.GONE);
            csrImage.setVisibility(View.VISIBLE);
            // progressBar.setVisibility(View.VISIBLE);
            Glide.with(this)
                    .load(csrModel.url)
                    .listener(new RequestListener<Drawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, Object model,
                                                    Target<Drawable> target, boolean isFirstResource) {
                            // Hide progress bar on fail
                            //  progressBar.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "Image load failed", Toast.LENGTH_SHORT).show();
                            return false; // Glide will handle error placeholder if set
                        }

                        @Override
                        public boolean onResourceReady(Drawable resource, Object model,
                                                       Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                            // Hide progress bar when image is ready
                            //progressBar.setVisibility(View.GONE);
                            return false; // Glide will set the image to ImageView
                        }
                    })
                    .into(csrImage);
        }
        else if (urlStatus == 4) {
            lytNonScrollView.setVisibility(View.VISIBLE);
            csrPlayer.setVisibility(View.GONE);
            pdfView.setVisibility(View.GONE);
            csrImage.setVisibility(View.VISIBLE);
            webView.setVisibility(View.VISIBLE);

            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setBuiltInZoomControls(true);
            webView.getSettings().setDisplayZoomControls(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.getSettings().setSupportZoom(false);
            webView.setOnTouchListener((v, event) -> {
                return event.getAction() == MotionEvent.ACTION_MOVE;
            });
            csrImage.setOnClickListener(v -> {
                Intent intent1 = new Intent(this, PdfViewScreen.class);
                intent1.putExtra("uri", csrModel.url);
                intent1.putExtra("report", "4");
                startActivityForResult(intent1, 108);
            });
            webView.setWebViewClient(new WebViewClient());

            webView.loadUrl(csrModel.url);
        }
        else if (urlStatus == 5) {
            lytNonScrollView.setVisibility(View.GONE);
        }

        likeCountTextView.setText(String.valueOf(csrModel.likeCount));
        commentTextView.setText(String.valueOf(csrModel.commentCount));
        pdfView.setOnClickListener(view -> {
            viewPdf(csrModel.url, this);

        });
        setLikeDislike();
    }
    private String extractVideoId(String url) {
        Uri uri = Uri.parse(url);
        String v = uri.getQueryParameter("v");
        if (v != null) return v;

        List<String> segments = uri.getPathSegments();
        return segments.get(segments.size() - 1);
    }

    private void setLikeDislike() {
        if (csrModel.isLikeByYou == 1) {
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

        likeCountTextView.setText(String.valueOf(csrModel.likeCount));
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
       if (apiTag.equalsIgnoreCase(Commons.getListComments)) {
            ArrayList<ListCommentModel> answerModels = ListCommentModel.listCommentModels(jsonElement);

            if (fk_answer_id != 0) {
                crossImageView.performClick();
            }

            adapterComments = new AdapterChallengesComments(this, answerModels, fkReferenceID);
            recyclerViewForComments.setLayoutManager(new LinearLayoutManager(this));
            recyclerViewForComments.setAdapter(adapterComments);

            recyclerViewForComments.post(() -> {

                List<ListCommentModel> comments = adapterComments.getCommentList();
                boolean isFound = false;
                int foundAt = 0;
                for (int i = 0; i < comments.size(); i++) {
                    if (isFound) {
                        continue;
                    }
                    if (comments.get(i).id == fkReferenceID) {
                        isFound = true;
                        foundAt = i;
                        break;
                    }
                }
                if (isFound) {
                    int notificationAt;
                    int heightOfViewBeforeRecyclerView = lytNonScrollView.getHeight();

// Get the ViewHolder for the item at the given position
                    RecyclerView.ViewHolder viewHolder = recyclerViewForComments.findViewHolderForAdapterPosition(foundAt);

                    if (viewHolder != null) {
                        View viewToHighlight = viewHolder.itemView;

                        // Get the top position of the view relative to the RecyclerView
                        int topOffset = viewToHighlight.getTop();

                        // Total scroll offset = fixed views + offset inside RecyclerView
                        notificationAt = heightOfViewBeforeRecyclerView + topOffset;

                        commentNestedScroll.smoothScrollTo(0, notificationAt);
                    } else {
                        // View is not laid out yet (not visible); optionally scroll to position first
                        recyclerViewForComments.scrollToPosition(foundAt);

                        // Post scroll action after layout
                        int finalFoundAt = foundAt;
                        recyclerViewForComments.post(() -> {
                            RecyclerView.ViewHolder vh = recyclerViewForComments.findViewHolderForAdapterPosition(finalFoundAt);
                            if (vh != null) {
                                int topOffset = vh.itemView.getTop();
                                int scrollY = lytNonScrollView.getHeight() + topOffset;
                                commentNestedScroll.smoothScrollTo(0, scrollY);
                            }
                        });
                    }

                }
            });
            csrModel.commentCount = answerModels.size();
            commentTextView.setText(String.valueOf(csrModel.commentCount));
            Commons.commentCount = csrModel.commentCount;
            Commons.postId = csrModel.id;
            Commons.isCommentUpdated = true;
        }
       else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            getListComments(this, String.valueOf(csrModel.id), "18", Commons.getListComments);
        }
       else if (apiTag.equalsIgnoreCase(Commons.getAnswersChild)) {
            ArrayList<ListCommentModel> answerModels = ListCommentModel.listCommentModels(jsonElement);
            if (fk_answer_id != 0) {
                if (adapterComments != null) {
                    adapterComments.setAdapter(answerModels, fk_answer_id, csrModel.id, holder);
                }
                crossImageView.performClick();
            }
        }
       else if (apiTag.equalsIgnoreCase("postanswer")) {
            removeImage();
            getListComments(this, String.valueOf(csrModel.id), "18", Commons.getListComments);
        }
       else if (apiTag.startsWith("imageuploadNew")) {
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
        }
       else if (apiTag.startsWith("iimageuploadNew")) {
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
        }
       else if (apiTag.startsWith("searchuser")) {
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

        }
       else if (apiTag.equalsIgnoreCase(Commons.postAnswers)) {
            getListComments(this, String.valueOf(csrModel.id), "18", Commons.getListComments);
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

            if (replyRelativeLayout.getVisibility() == View.VISIBLE) {
                answerModel.fk_comment_id = fk_answer_id;
                postReplayComments(this, answerModel, "postanswer");
            } else {
                postComments(this, answerModel, "postanswer");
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

    private void startTrimActivity(@NonNull Uri uri) {
        progressDialog = ProgressDialog.show(this);
        finalVideoCompression(FileUtils.getPath(this, uri), FileUtils.getPath(this, uri), CSRActivity.this);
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

    public void dismissProgressDialog() {
        if (!isDestroyed() && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }

    @Override
    public void deleteAnswe(int id, boolean isReplay) {
        if (isReplay) {
            deleteCommentReplay(this, String.valueOf(id), Commons.deleteAnswers);
        } else {
            deleteComment(this, String.valueOf(id), Commons.deleteAnswers);
        }

    }

    @Override
    public void report(int userId, int post_id) {
        FlagPostModel reportUserModel = new FlagPostModel(0, userId, post_id, "1");
        flagPost(this, reportUserModel, "");
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void commentReply(int id, String username, int position, UserModel user, TextView textView, AdapterChallengesComments.MyViewHolder holder, boolean isReply) {
        this.fk_answer_id = id;
        this.holder = holder;
        isEdit = false;
        if (isReply) {
            sendUsersToComment.add(user);
            textViewReply.setText("Replying to " + username);
            replyRelativeLayout.setVisibility(View.VISIBLE);

            answerEditText.requestFocus();
            if (!mentionToEmailIDMap.containsKey(username)) {
                mentionToEmailIDMap.put(username, String.valueOf(user.id));
            }
            mentionToEmailIDMap.clear();
            mentionToEmailMap.clear();
            if (!mentionToEmailMap.containsKey(username)) {
                mentionToEmailMap.put(username, String.valueOf(user.id));
                if (!mentionToEmailIDMap.containsKey(username)) {
                    mentionToEmailIDMap.put(username, String.valueOf(user.id));
                }
            }
            if (user.full_name == null) {
                username = "Deleted User";
                answerEditText.setText("@" + username + " ");
            } else {
                answerEditText.setText("@" + username + " ");
                answerEditText.getEditableText().setSpan(new ForegroundColorSpan((ContextCompat.getColor(this, R.color.black))), 0, username.length() + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            int pos = answerEditText.getText().length();
            answerEditText.setSelection(pos);
            showKeyboard(this);
        } else {
            getListCommentsReplay(this, String.valueOf(fk_answer_id), Commons.getAnswersChild);
        }
    }

    @Override
    public void onEditAnswer(ListCommentModel model, boolean isEdit1, boolean isReply1, int fkParentAnswerId) {
        isEdit = isEdit1;
        isReply = isReply1;
        fk_answer_id = fkParentAnswerId;
        commentId = model.id;
        fkcommentId = model.fk_comment_id;
        List<MentionParser.Mention> mentions = parseMentions(model.comment);
        SpannableStringBuilder builder = new SpannableStringBuilder();
        if (!mentions.isEmpty()) {

            int lastEnd = 0;

            for (MentionParser.Mention m : mentions) {
                // Add text before current <u> (unformatted)
                int mentionStart = model.comment.indexOf("<u " + m.attributeName + "=\"" + m.attributeValue + "\">" + m.innerText + "</u>", lastEnd);
                if (mentionStart > lastEnd) {
                    String before = model.comment.substring(lastEnd, mentionStart);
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

            if (lastEnd < model.comment.length()) {
                String tail = model.comment.substring(lastEnd);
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
            answerEditText.setText(model.comment);
        }

        answerEditText.setSelection(answerEditText.getText().length());
    }


    private void popupWindowInitialize() {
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

    private void loadPdfPreview(String url) {
        // runOnUiThread(() -> progressBar.setVisibility(View.VISIBLE));

        new Thread(() -> {
            try {
                File pdfFile = downloadPdf(url);

                // SAFETY CHECK: File must exist and not be empty
                if (pdfFile == null || !pdfFile.exists() || pdfFile.length() == 0) {
                    //  progressBar.setVisibility(View.GONE);
                    showError("PDF download failed!");
                    return;
                }

                // SAFETY: Check Android version
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                    // progressBar.setVisibility(View.GONE);
                    showError("PDF preview not supported on this device!");
                    return;
                }

                Bitmap bitmap = convertPdfToBitmap(pdfFile);
                if (bitmap == null) {
                    runOnUiThread(() -> {
                        //progressBar.setVisibility(View.GONE);
                        showError("Cannot show PDF preview!");
                    });
                    return;
                }

                // Set bitmap on ImageView and hide progress
                runOnUiThread(() -> {
                    // progressBar.setVisibility(View.GONE);
                    csrImage.setImageBitmap(bitmap);
                });


            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    // progressBar.setVisibility(View.GONE);
                    showError("Something went wrong. Please try again.");
                });
            }
        }).start();
    }

    // Show UI error safely
    private void showError(String msg) {
        runOnUiThread(() -> Toast.makeText(CSRActivity.this, msg, Toast.LENGTH_LONG).show());
    }

    // Download PDF file safely
    private File downloadPdf(String urlStr) {
        try {
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.connect();

            File file = new File(getCacheDir(), "preview_pdf.pdf");
            FileOutputStream fos = new FileOutputStream(file);
            InputStream is = conn.getInputStream();

            byte[] buffer = new byte[1024];
            int len;

            while ((len = is.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }

            fos.close();
            is.close();
            conn.disconnect();

            return file;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // SAFE PDF to Bitmap conversion
    private Bitmap convertPdfToBitmap(File pdfFile) {

        try {
            ParcelFileDescriptor fd =
                    ParcelFileDescriptor.open(pdfFile, ParcelFileDescriptor.MODE_READ_ONLY);

            PdfRenderer renderer = new PdfRenderer(fd);
            PdfRenderer.Page page = renderer.openPage(0);

            Bitmap bitmap = Bitmap.createBitmap(
                    page.getWidth(),
                    page.getHeight(),
                    Bitmap.Config.ARGB_8888
            );

            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);

            page.close();
            renderer.close();
            fd.close();

            return bitmap;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}