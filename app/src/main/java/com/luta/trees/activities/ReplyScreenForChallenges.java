package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.postAnswers;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ListCommentModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class ReplyScreenForChallenges extends BaseActivity implements ResponseInterface {

    private boolean isEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reply);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView deleteIcon = findViewById(R.id.deleteIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        EditText emailEditText = findViewById(R.id.emailEditText);

        ListCommentModel answerModel = getIntent().getParcelableExtra("answerModel");

        boolean isReply = getIntent().getBooleanExtra("isReply", false);
        isEdit = getIntent().getBooleanExtra("isEdit", false);
        if (isEdit) {
            deleteIcon.setVisibility(View.VISIBLE);
            String commentText = answerModel.comment.trim().replaceAll("<u username=\"[^\"]*\">", "");

            // Remove the closing </u> tag
            commentText = commentText.replaceAll("</u>", "");

            emailEditText.setText(commentText);

            deleteIcon.setOnClickListener(view -> {
                showAlert(answerModel.id, isReply);
            });

        } else {
            if (isReply) {
                emailEditText.setText("@" + answerModel.userModel.full_name + " ");
                emailEditText.setSelection(emailEditText.getText().toString().length());
            }
        }

        signUpButtonButton.setOnClickListener(view -> {

            String emailEditTextStr = emailEditText.getText().toString().trim();
            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_ans_t));
                return;
            }
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            ListCommentModel listCommentModel = new ListCommentModel();
            listCommentModel.comment = emailEditTextStr;
            listCommentModel.fkUserId = userId;
            listCommentModel.fk_post_id = answerModel.fk_post_id;
            listCommentModel.comment_type = "1";

            if (isEdit) {
                if (answerModel != null) {

                    if (isReply) {
                        listCommentModel.fk_comment_id = answerModel.fk_comment_id;
                        updateCommentReply(this, String.valueOf(answerModel.id), listCommentModel, postAnswers);
                    } else {
                        updateComment(this, String.valueOf(answerModel.id), listCommentModel, postAnswers);
                    }

                }
            }

        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(postAnswers)) {
            showMessage(getString(R.string.ans_posted_text));
            setResult(RESULT_OK);
            finish();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            setResult(RESULT_OK);
            showMessage(getString(R.string.str_reply_deleted));
            finish();
        }
    }

    private void showAlert(int deleteId, boolean isReply) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.sure_text))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);
                    if (isReply) {
                        deleteCommentReplay(this, String.valueOf(deleteId), Commons.deleteAnswers);
                    } else {
                        deleteComment(this, String.valueOf(deleteId), Commons.deleteAnswers);
                    }

                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}