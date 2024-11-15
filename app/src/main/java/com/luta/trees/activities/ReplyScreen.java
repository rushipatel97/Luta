package com.luta.trees.activities;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.utils.Commons;

import static com.luta.trees.utils.Commons.hideKeyboard;
import static com.luta.trees.utils.Commons.postAnswers;

public class ReplyScreen extends BaseActivity implements ResponseInterface {

    private QuestionModel questionModel = null;
    private boolean isEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reply);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView deleteIcon = findViewById(R.id.deleteIcon);
        TextView doneButton = findViewById(R.id.doneButton);
        RelativeLayout mainLayout = findViewById(R.id.mainLayout);
        backIcon.setOnClickListener(view -> finish());

        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        EditText emailEditText = findViewById(R.id.emailEditText);
        mainLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                Rect rect = new Rect();
                mainLayout.getWindowVisibleDisplayFrame(rect);

                int screenHeight = mainLayout.getRootView().getHeight();
                int keypadHeight = screenHeight - rect.bottom;

                if (keypadHeight > screenHeight * 0.15) { // Keyboard is open
                    doneButton.setVisibility(View.VISIBLE);

                    // Calculate the X and Y coordinates for the button
                    float buttonX = mainLayout.getWidth() - doneButton.getWidth() - 20; // Right side with 20px margin
                    float buttonY = rect.bottom - doneButton.getHeight() - 60; // 20px above keyboard

                    doneButton.setX(buttonX);
                    doneButton.setY(buttonY);
                } else { // Keyboard is closed
                    doneButton.setVisibility(View.GONE);
                }
            }
        });
        doneButton.setOnClickListener(v -> {
            doneButton.setVisibility(View.GONE);
            hideKeyboard(this);
        });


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
            showMessage(getString(R.string.str_reply_deleted));
            finish();
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.sure_text))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);

                    deleteAnswer(this, deleteId, Commons.deleteAnswers);
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}