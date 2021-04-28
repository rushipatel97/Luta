package com.luta.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AnswerModel;
import com.luta.models.QuestionModel;

import static com.luta.utils.Commons.postAnswers;

public class ReplyScreen extends BaseActivity implements ResponseInterface {

    private QuestionModel questionModel = null;
    private boolean isEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reply);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        EditText emailEditText = findViewById(R.id.emailEditText);

        AnswerModel answerModel = getIntent().getParcelableExtra("answerModel");
        if (answerModel == null) {
            questionModel = getIntent().getParcelableExtra("questionModel");
        } else {
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            if (isEdit) {
                emailEditText.setText(answerModel.answer);
            }
        }

        signUpButtonButton.setOnClickListener(view -> {

            String emailEditTextStr = emailEditText.getText().toString().trim();
            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter answer");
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
            showMessage("Answer Posted");
            setResult(RESULT_OK);
            finish();
        }
    }
}