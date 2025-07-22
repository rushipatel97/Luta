package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.formatMentions;
import static com.luta.trees.utils.Commons.getMultipleTags;
import static com.luta.trees.utils.Commons.getMultipleTagsName;
import static com.luta.trees.utils.Commons.getMultipleUserID;
import static com.luta.trees.utils.Commons.getMultipleUsername;
import static com.luta.trees.utils.Commons.postAnswers;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.SearchUserAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AnswerModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ReplyScreen extends BaseActivity implements ResponseInterface {

    private QuestionModel questionModel = null;
    private boolean isEdit;
    private static final String TAG = "MENTION_DEBUG";
    public static boolean isChangeComment = false;
    TextWatcher textWatcher;
    boolean isUpdating = false;
    Map<String, String> mentionToEmailMap = new LinkedHashMap<>();
    Map<String, String> mentionToEmailIDMap = new LinkedHashMap<>();
    String previousEmail = "";
    private ListPopupWindow listPopupWindow;
    private ArrayList<UserModel> usersListModels = new ArrayList<>();
    private EditText emailEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reply);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView deleteIcon = findViewById(R.id.deleteIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        emailEditText = findViewById(R.id.emailEditText);

        AnswerModel answerModel = getIntent().getParcelableExtra("answerModel");
        if (answerModel == null) {
            questionModel = getIntent().getParcelableExtra("questionModel");
        } else {
            boolean isReply = getIntent().getBooleanExtra("isReply", false);
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            if (isEdit) {
                deleteIcon.setVisibility(View.VISIBLE);
                List<String> ss = getMultipleUserID(answerModel.answer);
                List<String> ss1 = new ArrayList<>();
                for (int i = 0; i < ss.size(); i++) {
                    ss1.add(getMultipleTags(ss.get(i), answerModel.answer));
                }
                if (ss.size() != 0 && ss1.size() != 0) {
                    String comment = answerModel.answer;

                    for (int i = 0; i < ss1.size(); i++) {
                        comment = comment.replace("<u userId=\"" + ss.get(i) + "\">" + ss1.get(i) + "</u>", ss1.get(i));
                    }
                    emailEditText.setText(comment);
                } else {
                    List<String> userNameStr = getMultipleUsername(answerModel.answer);
                    List<String> userNameStr1 = new ArrayList<>();
                    for (int i = 0; i < userNameStr.size(); i++) {
                        userNameStr1.add(getMultipleTagsName(userNameStr.get(i), answerModel.answer));
                    }
                    String comment = answerModel.answer;

                    for (int i = 0; i < userNameStr1.size(); i++) {
                        comment = comment.replace("<u username=\"" + userNameStr.get(i) + "\">" + userNameStr1.get(i) + "</u>", userNameStr1.get(i));
                    }
                    emailEditText.setText(comment);
                }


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

        String currentEmail = emailEditText.getText().toString().trim();

        if (!currentEmail.equals(previousEmail)) {
            previousEmail = currentEmail;
        } else {
            Log.d("EMAIL_CHECK", "Email not changed, skipping API call.");
        }
        signUpButtonButton.setOnClickListener(view -> {

            String emailEditTextStr = emailEditText.getText().toString().trim();
            if (emailEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_ans_t));
                return;
            }

            if (!emailEditTextStr.equals(previousEmail)) {
                String formattedAnswer = formatMentions(emailEditTextStr, mentionToEmailIDMap);
                AnswerModel answerModel1 = new AnswerModel();
                answerModel1.answer = formattedAnswer;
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
                // Save the new email
                previousEmail = emailEditTextStr;
            } else {
                // No need to call the API
                isChangeComment = false;
                finish();

            }


        });
        searchUserComment();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(postAnswers)) {
            isChangeComment = true;
            showMessage(getString(R.string.ans_posted_text));
            setResult(RESULT_OK);
            finish();
        } else if (apiTag.equalsIgnoreCase(Commons.deleteAnswers)) {
            isChangeComment = true;
            setResult(RESULT_OK);
            showMessage(getString(R.string.str_reply_deleted));
            finish();
        } else if (apiTag.startsWith("searchuser")) {
            Gson gson = new Gson();
            String jsonString = gson.toJson(jsonElement);
            Log.d("searchUser==>", jsonString);
            usersListModels.clear();
            usersListModels = UserModel.getUserModelList(jsonElement);
            listPopupWindow.setAnchorView(emailEditText);
            listPopupWindow.setAdapter(new SearchUserAdapter(this, usersListModels));
            listPopupWindow.setAnchorView(emailEditText);
            listPopupWindow.setModal(true);
            listPopupWindow.show();
            // Set height in dp
            int popupHeightDp = 200;
            float density = getResources().getDisplayMetrics().density;
            int popupHeightPx = (int) (popupHeightDp * density + 0.5f);

            // Set height and offset to show above
            listPopupWindow.setHeight(popupHeightPx);
            listPopupWindow.setVerticalOffset(-popupHeightPx);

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
                int cursorPos = emailEditText.getSelectionStart();
                Editable editable = emailEditText.getText();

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
                emailEditText.setSelection(cursorPos + mentionText.length() + 1);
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

                int cursorPos = emailEditText.getSelectionStart();
                String textUpToCursor = s.subSequence(0, cursorPos).toString();

                int atIndex = textUpToCursor.lastIndexOf('@');
                if (atIndex != -1 && (atIndex == 0 || Character.isWhitespace(textUpToCursor.charAt(atIndex - 1)))) {
                    String query = textUpToCursor.substring(atIndex + 1);
                    if (!query.contains(" ") && query.length() >= 2) {
                        // Call your search method here
                        searchUser(ReplyScreen.this, query, "searchuser");
                    }
                }
            }


            @Override
            public void afterTextChanged(Editable editable) {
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
                        Log.d(TAG, "Removed mention: " + entry.getKey());
                        iterator.remove();
                    }
                }

                Log.d(TAG, "After removal -> mentions: " + mentionToEmailMap.keySet());
            }
        };


        emailEditText.addTextChangedListener(textWatcher);

     /*   emailEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
                // No implementation needed
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int after) {
                int cursorPos = emailEditText.getSelectionStart();
                String textUpToCursor = charSequence.subSequence(0, cursorPos).toString();
                int atIndex = textUpToCursor.lastIndexOf('@');

                if (atIndex != -1 && (atIndex == 0 || Character.isWhitespace(textUpToCursor.charAt(atIndex - 1)))) {
                    String query = textUpToCursor.substring(atIndex + 1);
                    if (!query.contains(" ") && query.length() >= 2) {
                        searchUser(ReplyScreenForChallenges.this, query, "searchuser");
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                // No implementation needed
            }
        });*/

    }
}