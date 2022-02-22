package com.luta.activities;

import static com.luta.utils.Commons.addQuestions;
import static com.luta.utils.Commons.updateQuestions;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterMedia;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.MediaPostModel;
import com.luta.models.QuestionModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class AskQuestionScreenV1 extends BaseActivity implements ResponseInterface, AdapterMedia.StartImagePicker {

    private boolean isFromEdit;
    private QuestionModel editQuestionModel;
    private String title = "";
    private String description = "";
    private ArrayList<Uri> uris = new ArrayList<>();
    private ArrayList<MediaPostModel> mediaPostModels = new ArrayList<>();
    private AdapterMedia adapterMedia;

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
        TextView keepText2 = findViewById(R.id.keepText2);
        ImageView deleteIcon = findViewById(R.id.deleteIcon);
        RecyclerView mediaRecyclerView = findViewById(R.id.mediaRecyclerView);

        keepText2.setOnClickListener(view -> {
            Intent intent = new Intent();
            intent.putExtra("isImage", true);
            setResult(RESULT_OK, intent);
            finish();
        });

        deleteIcon.setOnClickListener(view -> {
            showAlert(editQuestionModel.id);
        });

        isFromEdit = getIntent().getBooleanExtra("isFromEdit", false);

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            deleteIcon.setVisibility(View.VISIBLE);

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

            QuestionModel questionModel = new QuestionModel();
            questionModel.category = "";
            questionModel.title = title;
            questionModel.description = description;
            questionModel.fkUserId = userId;
            addQuestionV1(this, questionModel, addQuestions);
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Are you sure you want to delete this question? It is not reversible.")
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
                mediaPostModels.add(mediaPostModel);

                if (adapterMedia != null) {
                    adapterMedia.notifyDataSetChanged();
                }
            }
        }
    }
}