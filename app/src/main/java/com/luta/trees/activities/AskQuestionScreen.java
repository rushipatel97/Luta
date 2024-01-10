package com.luta.trees.activities;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserCategoryInfoModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.trees.utils.Commons.addQuestions;
import static com.luta.trees.utils.Commons.updateQuestions;

public class AskQuestionScreen extends BaseActivity implements ResponseInterface {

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
        categories.add(getString(R.string.daily_transportation));
        categories.add(getString(R.string.sustainable_fashion));
        categories.add(getString(R.string.single_use_items));
        categories.add(getString(R.string.food_emissions));
        categories.add(getString(R.string.renewable_energy));
        categories.add(getString(R.string.edi_sustainability));
        categories.add(getString(R.string.travel));
        categories.add(getString(R.string.water));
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

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            deleteIcon.setVisibility(View.VISIBLE);

            selectTitleEditText.setText(editQuestionModel.title);
            descriptionEditText.setText(editQuestionModel.description);
            isFirst = false;

            categorySpinner.setSelection(Commons.categoryIndexRevert(Integer.parseInt(editQuestionModel.category)));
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
        }else if (apiTag.equalsIgnoreCase(Commons.deleteQuestions)) {
            Intent intent = new Intent();
            intent.putExtra("isDeleted", true);
            setResult(RESULT_OK, intent);
            showMessage(getString(R.string.que_deleted_text));
            finish();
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
        if (isFromEdit) {
            editQuestionModel.category = String.valueOf(selectedCategory);
            editQuestionModel.title = title;
            editQuestionModel.description = description;
            updateQuestion(this, editQuestionModel.id, editQuestionModel, updateQuestions);
        } else {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            QuestionModel questionModel = new QuestionModel();
            questionModel.category = String.valueOf(selectedCategory);
            questionModel.title = title;
            questionModel.description = description;
            questionModel.fkUserId = userId;
            addQuestion(this, questionModel, addQuestions);
        }
    }

    private void showAlert(int deleteId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getResources().getString(R.string.str_are_you_sure_you_want_to_delete_this_question_it_is_not_reversible))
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
}