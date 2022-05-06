package com.luta.carbon.calculator.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AnswerModel;
import com.luta.carbon.calculator.models.QuestionModel;
import com.luta.carbon.calculator.utils.Commons;

import static com.luta.carbon.calculator.utils.Commons.postAnswers;

public class ReplyScreen extends BaseActivity implements ResponseInterface {

    private QuestionModel questionModel = null;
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

        AnswerModel answerModel = getIntent().getParcelableExtra("answerModel");
        if (answerModel == null) {
            questionModel = getIntent().getParcelableExtra("questionModel");
        } else {
            boolean isReply = getIntent().getBooleanExtra("isReply", false);
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            if (isEdit) {
                deleteIcon.setVisibility(View.VISIBLE);
                emailEditText.setText(answerModel.answer);

                deleteIcon.setOnClickListener(view -> {
                    showAlert(answerModel.id);
                });
            } else {
                if (isReply) {
                    emailEditText.setText("@" + answerModel.userModel.full_name + " ");
                    emailEditText.setSelection(emailEditText.getText().toString().length());
                }
            }
        }

        signUpButtonButton.setOnClickListener(view -> {

            String emailEditTextStr = emailEditText.getText().toString().trim();
            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_ans_t));
                return;
            }

            AnswerModel answerModel1 = new AnswerModel();
            answerModel1.answer = emailEditTextStr;
            if (answerModel == null) {
                answerModel1.fkQuestionId = questionModel.id;
                answerModel1.fkParentAnswerId = 0;
            } else {
                int fkParentAnswerId = getIntent().getIntExtra("fkParentAnswerId", 0);
                answerModel1.fkQuestionId = answerModel.fkQuestionId;
                answerModel1.fkParentAnswerId = fkParentAnswerId;
            }

            if (isEdit) {
                if (answerModel != null) {
                    updateAnswer(this, answerModel.id, answerModel1, postAnswers);
                }
            } else {
                postAnswer(this, answerModel1, postAnswers);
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
            showMessage("Reply deleted");
            finish();
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.sure_text))
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);

                    deleteAnswer(this, deleteId, Commons.deleteAnswers);
                })
                .setNegativeButton("No", (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}