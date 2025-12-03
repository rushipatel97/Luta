package com.luta.trees.activities;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.trees.utils.Commons.UserAgent;
import static com.luta.trees.utils.Commons.addQuestions;
import static com.luta.trees.utils.Commons.callGalleryPermission;
import static com.luta.trees.utils.Commons.extractLinks;
import static com.luta.trees.utils.Commons.galleryPermissionCheck;
import static com.luta.trees.utils.Commons.updateQuestions;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.iceteck.silicompressorr.FileUtils;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterMedia;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.MediaPostModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserCategoryInfoModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;
import com.luta.trees.utils.ProgressDialog;
import com.makeramen.roundedimageview.RoundedImageView;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import okhttp3.MultipartBody;

public class AskQuestionScreenV2 extends BaseActivity implements ResponseInterface, AdapterMedia.StartImagePicker {

    private NDSpinner categorySpinner;
    private boolean isFirst = true;
    private final ArrayList<String> categories = new ArrayList<>();
    private boolean isFromEdit;
    private QuestionModel editQuestionModel;
    private UserModel userModel;
    private boolean updateProfile;
    private int selectedCategory = -1;
    private String title = "";
    private String description = "";
    private ArrayList<Uri> uris = new ArrayList<>();
    private HashMap<Uri, String> urisVideo = new HashMap<>();
    private ArrayList<MediaPostModel> mediaPostModels = new ArrayList<>();
    private AdapterMedia adapterMedia;
    private int apiCounter = 0;
    private int total = 0;
    private ArrayList<String> urls = new ArrayList<>();
    private HashMap<String, String> hashurls = new HashMap<>();
    private HashMap<String, String> fullurls = new HashMap<>();
    private ProgressDialog progressDialog;
    public static final int REQUEST_VIDEO_TRIMMER = 0x01;
    private View metaDataView;
    private RoundedImageView metaImageView;
    private TextView metaTitleTextView;
    private TextView metaDescriptionTextView;
    private TextView metaUrlTextView;
    private String detectedurl = "";
    private String imageUrl = "";
    private Uri cameraImageUri = null;
    int backgroundColor = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitivty_ask_que);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                backgroundColor = LutaPreferences.getInstance().getAppColor(this);
            }
        }
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView submitButton = findViewById(R.id.submitButton);
        TextView selectCategoryEditText = findViewById(R.id.selectCategoryEditText);
        EditText selectTitleEditText = findViewById(R.id.selectTitleEditText);
        EditText descriptionEditText = findViewById(R.id.descriptionEditText);
        categorySpinner = findViewById(R.id.categorySpinner);
        TextView keepText2 = findViewById(R.id.keepText2);
        ImageView deleteIcon = findViewById(R.id.deleteIcon);
        RecyclerView mediaRecyclerView = findViewById(R.id.mediaRecyclerView);

        metaDataView = findViewById(R.id.metaDataView);
        metaImageView = metaDataView.findViewById(R.id.metaImageView);
        metaTitleTextView = metaDataView.findViewById(R.id.metaTitleTextView);
        metaDescriptionTextView = metaDataView.findViewById(R.id.metaDescriptionTextView);
        metaUrlTextView = metaDataView.findViewById(R.id.metaUrlTextView);
        Drawable background = submitButton.getBackground().mutate();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(backgroundColor);
            ((GradientDrawable) background).setStroke(3, backgroundColor);
        } else {
            background.setTint(backgroundColor);
        }
        loadFFmpeg();

        keepText2.setOnClickListener(view -> {
            Intent intent = new Intent();
            intent.putExtra("isImage", true);
            setResult(RESULT_OK, intent);
            finish();
        });

        deleteIcon.setOnClickListener(view -> {
            showAlert(editQuestionModel.id);
        });

  /*      categories.add(getString(R.string.heating_cooling_add));
        categories.add(getString(R.string.sustainable_fashion));
        categories.add(getString(R.string.single_use_items));
        categories.add(getString(R.string.food_emissions));
        categories.add(getString(R.string.renewable_energy));
        categories.add(getString(R.string.travel));
        categories.add(getString(R.string.water));
        categories.add(getString(R.string.greenTips));*/

        categories.add(getString(R.string.sustainability));
        categories.add(getString(R.string.corporate_giving));
        categories.add(getString(R.string.volunteering));
        categories.add(getString(R.string.other));

        selectCategoryEditText.setOnClickListener(view -> categorySpinner.performClick());

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, categories);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        categorySpinner.setAdapter(spinnerAdapter);

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                selectedCategory = i;
                selectCategoryEditText.setText(categories.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        isFromEdit = getIntent().getBooleanExtra("isFromEdit", false);

        userModel = getIntent().getParcelableExtra("userModel");

        MediaPostModel mediaPostModel = new MediaPostModel();
        mediaPostModels.add(mediaPostModel);

        adapterMedia = new AdapterMedia(this, mediaPostModels);
        mediaRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mediaRecyclerView.setAdapter(adapterMedia);

        descriptionEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (charSequence.length() > 0) {
                    String url = extractLinks(charSequence.toString());
                    if (!url.equalsIgnoreCase("")) {
                        if (url.equalsIgnoreCase(detectedurl)) {
                            return;
                        }
                        new displayMetaData(url).execute();
                    } else {
                        detectedurl = "";
                        metaDataView.setVisibility(View.GONE);
                    }
                } else {
                    detectedurl = "";
                    metaDataView.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            deleteIcon.setVisibility(View.VISIBLE);

            selectTitleEditText.setText(editQuestionModel.title);
            descriptionEditText.setText(editQuestionModel.description);
            isFirst = false;
            if (editQuestionModel.category.equals("13")) {
                editQuestionModel.category = "1";

            } else if (editQuestionModel.category.equals("14")) {
                editQuestionModel.category = "2";

            } else if (editQuestionModel.category.equals("15")) {
                editQuestionModel.category = "3";

            } else if (editQuestionModel.category.equals("7")) {
                editQuestionModel.category = "4";
            }
            categorySpinner.setSelection(Commons.categoryIndexRevert(Integer.parseInt(editQuestionModel.category)));

            mediaPostModels.addAll(0, editQuestionModel.MediaPostInfo);
            adapterMedia.notifyDataSetChanged();
        }

        boolean isShare = getIntent().getBooleanExtra("isShare", false);

        if (isShare) {
            String shareText = getIntent().getStringExtra("shareText");
            descriptionEditText.setText(shareText);
        }

        submitButton.setOnClickListener(view -> {
            title = selectTitleEditText.getText().toString().trim();
            description = descriptionEditText.getText().toString().trim();

            if (selectedCategory == -1) {
                showMessage(getString(R.string.select_cat_string));
                return;
            }

            if (title.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_title_text));
                return;
            }

            /*if (description.equalsIgnoreCase("")) {
                showMessage("Please enter description");
                return;
            }*/

            if (userModel.userCategoryInfo != null) {

                boolean notInList = true;
                for (int i = 0; i < userModel.userCategoryInfo.size(); i++) {
                    if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase(String.valueOf(Commons.categoryIndex(selectedCategory)))) {
                        notInList = false;
                        break;
                    }
                }
                if (notInList) {
                    showInterestsDialog();
                    return;
                }
            }

            callApi();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addQuestions)) {
            showMessage(getString(R.string.posted_text));
            Intent intent = new Intent();
            intent.putExtra("updateProfile", updateProfile);
            setResult(RESULT_OK, intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(updateQuestions)) {
            showMessage(getString(R.string.updaated_text));

            Intent intent = new Intent();
            intent.putExtra("updateProfile", updateProfile);
            setResult(RESULT_OK, intent);
            finish();
        } else if (apiTag.equalsIgnoreCase("updateProfile")) {
            callApi();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteQuestions)) {
            Intent intent = new Intent();
            intent.putExtra("isDeleted", true);
            setResult(RESULT_OK, intent);
            showMessage(getString(R.string.que_deleted_text));
            finish();
        } else if (apiTag.startsWith("imageuploadNew")) {

            String msg = Commons.getJsonString(jsonElement.getAsJsonObject(), "msg");
            if (!msg.equalsIgnoreCase("")) {
                LayoutInflater inflater = getLayoutInflater();

                View layout = inflater.inflate(R.layout.toast_message, (ViewGroup) findViewById(R.id.custom_toast_layout_id));
                TextView text = (TextView) layout.findViewById(R.id.text);
                text.setText(msg);

                Toast toast = Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_LONG);
                toast.setView(layout);
                toast.show();

                //showMessage(msg);
                if (!isDestroyed() && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                return;
            }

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
        }
    }

    private void showInterestsDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_outside_your_intrest);

        TextView infoText = dialog.findViewById(R.id.infoText);
        TextView okText = dialog.findViewById(R.id.okText);
        TextView notAtMoment = dialog.findViewById(R.id.notAtMoment);

        infoText.setText(getString(R.string.the_cate) + categories.get(selectedCategory)
                + getString(R.string.is_outside) + categories.get(selectedCategory)
                + getString(R.string.to_your_interest));

        notAtMoment.setOnClickListener(view -> {
            dialog.dismiss();
            callApi();
        });

        okText.setOnClickListener(view -> {
            dialog.dismiss();

            updateProfile = true;

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            UserCategoryInfoModel userCategoryInfoModel = new UserCategoryInfoModel(0, userId, String.valueOf(Commons.categoryIndex(selectedCategory)));
            userModel.userCategoryInfo.add(userCategoryInfoModel);
            updateUser(this, userModel, "updateProfile");
        });

        dialog.getWindow().setLayout(WRAP_CONTENT, WRAP_CONTENT);
        dialog.show();
    }

    private void callApi() {

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        if (uris.size() > 0) {
            uploadImags();
        } else {
            if (isFromEdit) {
                if (selectedCategory == 0) {
                    selectedCategory = 13;

                } else if (selectedCategory == 1) {
                    selectedCategory = 14;

                } else if (selectedCategory == 2) {
                    selectedCategory = 15;

                } else if (selectedCategory == 3) {
                    selectedCategory = 7;
                }
                editQuestionModel.category = String.valueOf(Commons.categoryIndex(selectedCategory));
                editQuestionModel.title = title;
                editQuestionModel.description = description;
                if (!detectedurl.equalsIgnoreCase("")) {
                    editQuestionModel.metaUrl = detectedurl;
                    editQuestionModel.metaDescription = metaDescriptionTextView.getText().toString().trim();
                    editQuestionModel.metaTitle = metaTitleTextView.getText().toString().trim();
                    editQuestionModel.metaImage = imageUrl;
                }
                updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);
            } else {
                if (selectedCategory == 0) {
                    selectedCategory = 13;

                } else if (selectedCategory == 1) {
                    selectedCategory = 14;

                } else if (selectedCategory == 2) {
                    selectedCategory = 15;

                } else if (selectedCategory == 3) {
                    selectedCategory = 7;
                }
                QuestionModel questionModel = new QuestionModel();
                questionModel.category = String.valueOf(Commons.categoryIndex(selectedCategory));
                questionModel.title = title;
                questionModel.description = description;
                questionModel.fkUserId = userId;
                if (!detectedurl.equalsIgnoreCase("")) {
                    questionModel.metaUrl = detectedurl;
                    questionModel.metaDescription = metaDescriptionTextView.getText().toString().trim();
                    questionModel.metaTitle = metaTitleTextView.getText().toString().trim();
                    questionModel.metaImage = imageUrl;
                }
                addQuestionV1(this, questionModel, addQuestions);
            }
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getResources().getString(R.string.alert_delete))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);

                    deleteQuestion(this, deleteId, Commons.deleteQuestions);
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public void start() {
        showMediaDialog();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && requestCode == 222) {
            if (data != null) {
                Uri vid = data.getData();
                startTrimActivity(vid);
            }

        } else if (requestCode == REQUEST_VIDEO_TRIMMER && resultCode == RESULT_OK) {
            final Uri selectedUri = data.getData();
            if (selectedUri != null) {
                startTrimActivity(selectedUri);
            } else {
                if (!isDestroyed()) {
                    showMessage(getResources().getString(R.string.str_cannot_retrieve_selected_video));
                }
            }
        } else if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                Uri fileUri = data.getData();
                uris.add(fileUri);

                MediaPostModel mediaPostModel = new MediaPostModel();
                mediaPostModel.media_thumb_url = fileUri.getPath();
                mediaPostModel.media_type = "0";
                mediaPostModels.add(0, mediaPostModel);

                if (adapterMedia != null) {
                    adapterMedia.notifyDataSetChanged();
                }
            }
        }/* else if (requestCode == 121 && resultCode == RESULT_OK) {
            ArrayList<MiMedia> selectedMedia = (ArrayList<MiMedia>) data.getSerializableExtra(KeyUtils.SELECTED_MEDIA);
            Toast.makeText(this, "Got it", Toast.LENGTH_SHORT).show();
        }*/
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
                //String filePath = SiliCompressor.with(this).compress(uris.get(i).getPath(), Commons.createImageFile(this));
                part = prepareFilePart(uris.get(i).getPath());

            }
            uploadImage(this, "imageuploadNew" + ":" + uris.get(i).getPath(), part);
        }
    }

    private void setCounter() {
        apiCounter = apiCounter + 1;

        if (uris.size() != urls.size()) {
            return;
        }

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

            if (isFromEdit) {
                editQuestionModel.MediaPostInfo.addAll(mediaPostModels);
                editQuestionModel.category = String.valueOf(Commons.categoryIndex(selectedCategory));
                editQuestionModel.title = title;
                editQuestionModel.description = description;
                editQuestionModel.fkUserId = userId;
                if (!detectedurl.equalsIgnoreCase("")) {
                    editQuestionModel.metaUrl = detectedurl;
                    editQuestionModel.metaDescription = metaDescriptionTextView.getText().toString().trim();
                    editQuestionModel.metaTitle = metaTitleTextView.getText().toString().trim();
                    editQuestionModel.metaImage = imageUrl;
                }
                updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);

            } else {
                QuestionModel questionModel = new QuestionModel();
                questionModel.category = String.valueOf(Commons.categoryIndex(selectedCategory));
                questionModel.title = title;
                questionModel.description = description;
                questionModel.fkUserId = userId;
                questionModel.MediaPostInfo = mediaPostModels;
                if (!detectedurl.equalsIgnoreCase("")) {
                    questionModel.metaUrl = detectedurl;
                    questionModel.metaDescription = metaDescriptionTextView.getText().toString().trim();
                    questionModel.metaTitle = metaTitleTextView.getText().toString().trim();
                    questionModel.metaImage = imageUrl;
                }
                addQuestionV1(this, questionModel, addQuestions);
            }
        }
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

    private final ActivityResultLauncher<PickVisualMediaRequest> pickVideoLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    if (uri != null) {
                        startTrimActivity(uri);
                    }
                }
            });

    private void startTrimActivity(@NonNull Uri uri) {
        progressDialog = ProgressDialog.show(this);
        finalVideoCompression(FileUtils.getPath(this, uri), FileUtils.getPath(this, uri), AskQuestionScreenV2.this);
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

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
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

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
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

                            MediaPostModel mediaPostModel = new MediaPostModel();
                            mediaPostModel.media_thumb_url = fileUri.getPath();
                            mediaPostModel.media_type = "0";
                            mediaPostModels.add(0, mediaPostModel);

                            if (adapterMedia != null) {
                                adapterMedia.notifyDataSetChanged();
                            }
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

                        MediaPostModel mediaPostModel = new MediaPostModel();
                        mediaPostModel.media_thumb_url = fileUri.getPath();
                        mediaPostModel.media_type = "0";
                        mediaPostModels.add(0, mediaPostModel);

                        if (adapterMedia != null) {
                            adapterMedia.notifyDataSetChanged();
                        }
                    }

                }
            });

    private void showVideoDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_media);

        TextView imageTextView = dialog.findViewById(R.id.imageTextView);
        TextView videoTextView = dialog.findViewById(R.id.videoTextView);
        TextView infoText = dialog.findViewById(R.id.infoText);

        infoText.setText(getResources().getString(R.string.str_video));
        imageTextView.setText(getResources().getString(R.string.str_capture));
        videoTextView.setText(getResources().getString(R.string.str_gallery));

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

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }

    public void removeImage(int position) {

        if (mediaPostModels.get(position).id > 0) {
            if (isFromEdit) {
                for (int i = 0; i < editQuestionModel.MediaPostInfo.size(); i++) {
                    if (editQuestionModel.MediaPostInfo.get(i).id == mediaPostModels.get(position).id) {
                        editQuestionModel.MediaPostInfo.remove(i);
                        break;
                    }
                }
            }
        }
        mediaPostModels.remove(position);

        if (adapterMedia != null) {
            adapterMedia.notifyDataSetChanged();
        }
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

        MediaPostModel mediaPostModel = new MediaPostModel();
        mediaPostModel.media_thumb_url = videoImage;
        mediaPostModel.media_url = videoPath;
        mediaPostModel.media_type = "1";
        mediaPostModels.add(0, mediaPostModel);

        if (adapterMedia != null) {
            adapterMedia.notifyDataSetChanged();
        }
    }

    class displayMetaData extends AsyncTask<Void, Void, Void> {

        private String url = "";
        private String title = "";
        private String descriptionStr = "";

        public displayMetaData(String url) {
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
            metaDataView.setVisibility(View.VISIBLE);
            metaDataView.setOnClickListener(view -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(browserIntent);
            });

            detectedurl = url;

            if (title == null) {
                title = "";
            }
            if (descriptionStr == null) {
                descriptionStr = "";
            }
            if (imageUrl == null) {
                imageUrl = "";
            }

            metaTitleTextView.setText(title);
            metaDescriptionTextView.setText(descriptionStr);
            metaUrlTextView.setText(url);
            Glide.with(AskQuestionScreenV2.this).load(imageUrl).into(metaImageView);
        }
    }
}