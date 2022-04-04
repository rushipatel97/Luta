package com.luta.carbon.calculator.activities;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.carbon.calculator.utils.Commons.addQuestions;
import static com.luta.carbon.calculator.utils.Commons.callGalleryPermission;
import static com.luta.carbon.calculator.utils.Commons.galleryPermissionCheck;
import static com.luta.carbon.calculator.utils.Commons.updateQuestions;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.iceteck.silicompressorr.FileUtils;
import com.iceteck.silicompressorr.SiliCompressor;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterMedia;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.MediaPostModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.models.UserCategoryInfoModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.luta.carbon.calculator.utils.NDSpinner;
import com.luta.carbon.calculator.utils.ProgressDialog;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitivty_ask_que);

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

        categories.add(getString(R.string.heating_cooling_add));
        categories.add(getString(R.string.sustainable_fashion));
        categories.add(getString(R.string.single_use_items));
        categories.add(getString(R.string.food_emissions));
        categories.add(getString(R.string.renewable_energy));
        categories.add(getString(R.string.travel));
        categories.add(getString(R.string.water));
        categories.add(getString(R.string.greenTips));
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
                selectedCategory = Commons.categoryIndex(i);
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

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            deleteIcon.setVisibility(View.VISIBLE);

            selectTitleEditText.setText(editQuestionModel.title);
            descriptionEditText.setText(editQuestionModel.description);
            isFirst = false;

            categorySpinner.setSelection(Commons.categoryIndexRevert(Integer.parseInt(editQuestionModel.category)));

            mediaPostModels.addAll(0, editQuestionModel.MediaPostInfo);
            adapterMedia.notifyDataSetChanged();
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
                    if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase(String.valueOf(selectedCategory))) {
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

            UserCategoryInfoModel userCategoryInfoModel = new UserCategoryInfoModel(0, userId, String.valueOf(selectedCategory));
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
                editQuestionModel.category = String.valueOf(selectedCategory);
                editQuestionModel.title = title;
                editQuestionModel.description = description;
                updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);
            } else {
                QuestionModel questionModel = new QuestionModel();
                questionModel.category = String.valueOf(selectedCategory);
                questionModel.title = title;
                questionModel.description = description;
                questionModel.fkUserId = userId;
                addQuestionV1(this, questionModel, addQuestions);
            }
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getResources().getString(R.string.alert_delete))
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);

                    deleteQuestion(this, deleteId, Commons.deleteQuestions);
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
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
                    showMessage("Cannot retrieve selected video");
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

            if (isFromEdit) {
                editQuestionModel.MediaPostInfo.addAll(mediaPostModels);
                editQuestionModel.category = String.valueOf(selectedCategory);
                editQuestionModel.title = title;
                editQuestionModel.description = description;
                editQuestionModel.fkUserId = userId;
                updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);

            } else {
                QuestionModel questionModel = new QuestionModel();
                questionModel.category = String.valueOf(selectedCategory);
                questionModel.title = title;
                questionModel.description = description;
                questionModel.fkUserId = userId;
                questionModel.MediaPostInfo = mediaPostModels;
                addQuestionV1(this, questionModel, addQuestions);
            }
        }
    }

    private void pickFromGallery() {
        if (galleryPermissionCheck(this)) {
            callGalleryPermission(this);
        } else {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(intent, "Select Video"), REQUEST_VIDEO_TRIMMER);
        }
    }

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
            ImagePicker.Companion.with(this).crop().compress(1024).maxResultSize(1080, 1080).start();
        });

        videoTextView.setOnClickListener(view -> {
            dialog.dismiss();
            showVideoDialog();
        });

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }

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

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }

    public void removeImage(int position) {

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
}