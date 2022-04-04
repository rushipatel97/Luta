package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.addQuestions;
import static com.luta.carbon.calculator.utils.Commons.updateQuestions;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterMedia;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.MediaPostModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.luta.carbon.calculator.utils.ProgressDialog;

import java.util.ArrayList;

import okhttp3.MultipartBody;

public class AskQuestionScreenV1 extends BaseActivity implements ResponseInterface, AdapterMedia.StartImagePicker {

    private boolean isFromEdit;
    private QuestionModel editQuestionModel;
    private String title = "";
    private String description = "";
    private ArrayList<Uri> uris = new ArrayList<>();
    private ArrayList<MediaPostModel> mediaPostModels = new ArrayList<>();
    private AdapterMedia adapterMedia;
    private int apiCounter = 0;
    private int total = 0;
    private ArrayList<String> urls = new ArrayList<>();
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitivty_ask_que_v1);

        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView submitButton = findViewById(R.id.submitButton);
        EditText selectTitleEditText = findViewById(R.id.selectTitleEditText);
        EditText descriptionEditText = findViewById(R.id.descriptionEditText);
        RecyclerView mediaRecyclerView = findViewById(R.id.mediaRecyclerView);

        isFromEdit = getIntent().getBooleanExtra("isFromEdit", false);

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            selectTitleEditText.setText(editQuestionModel.title);
            descriptionEditText.setText(editQuestionModel.description);
        }

        MediaPostModel mediaPostModel = new MediaPostModel();
        mediaPostModels.add(mediaPostModel);

        adapterMedia = new AdapterMedia(this, mediaPostModels);
        mediaRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mediaRecyclerView.setAdapter(adapterMedia);

        submitButton.setOnClickListener(view -> {
            title = selectTitleEditText.getText().toString().trim();
            description = descriptionEditText.getText().toString().trim();

            if (title.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_title_text));
                return;
            }

            if (description.equalsIgnoreCase("")) {
                showMessage("Please enter description");
                return;
            }

            callApi();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addQuestions)) {
            showMessage(getString(R.string.posted_text));
            Intent intent = new Intent();
            setResult(RESULT_OK, intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(updateQuestions)) {
            showMessage(getString(R.string.updaated_text));

            Intent intent = new Intent();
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
        } else if (apiTag.equalsIgnoreCase("imageuploadNew")) {
            String fullImageUrl = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            urls.add(fullImageUrl);
            setCounter();
        }
    }

    private void callApi() {
        if (isFromEdit) {
            editQuestionModel.category = "";
            editQuestionModel.title = title;
            editQuestionModel.description = description;
            updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);
        } else {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            if (uris.size() > 0) {
                uploadImags();
            } else {
                QuestionModel questionModel = new QuestionModel();
                questionModel.category = "1";
                questionModel.title = title;
                questionModel.description = description;
                questionModel.fkUserId = userId;
                addQuestionV1(this, questionModel, addQuestions);
            }
        }
    }

    @Override
    public void start() {
        ImagePicker.Companion.with(this).crop().compress(1024)
                .maxResultSize(1080, 1080).start();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                Uri fileUri = data.getData();
                uris.add(fileUri);

                MediaPostModel mediaPostModel = new MediaPostModel();
                mediaPostModel.media_thumb_url = fileUri.getPath();
                mediaPostModels.add(0, mediaPostModel);

                if (adapterMedia != null) {
                    adapterMedia.notifyDataSetChanged();
                }
            }
        }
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
                mediaPostModels.add(new MediaPostModel("0", urls.get(i), urls.get(i), "0"));
            }

            QuestionModel questionModel = new QuestionModel();
            questionModel.category = "1";
            questionModel.title = title;
            questionModel.description = description;
            questionModel.fkUserId = userId;
            questionModel.MediaPostInfo = mediaPostModels;
            addQuestionV1(this, questionModel, addQuestions);
        }
    }
}