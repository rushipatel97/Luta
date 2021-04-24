package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.QuestionModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.luta.utils.NDSpinner;

import java.util.ArrayList;

import static com.luta.utils.Commons.addQuestions;
import static com.luta.utils.Commons.getInt;
import static com.luta.utils.Commons.updateQuestions;

public class AskQuestionScreen extends BaseActivity implements ResponseInterface {

    private NDSpinner categorySpinner;
    private boolean isFirst = true;
    private final ArrayList<String> categories = new ArrayList<>();
    private boolean isFromEdit;
    private QuestionModel editQuestionModel;
    private UserModel userModel;
    private int selectedCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitivty_ask_que);

        setIds();
    }

    private void setIds() {
        TextView submitButton = findViewById(R.id.submitButton);
        TextView selectCategoryEditText = findViewById(R.id.selectCategoryEditText);
        EditText selectTitleEditText = findViewById(R.id.selectTitleEditText);
        EditText descriptionEditText = findViewById(R.id.descriptionEditText);
        categorySpinner = findViewById(R.id.categorySpinner);

        categories.add("Heating & Cooling");
        categories.add("Dailty Transportation");
        categories.add("Sustainable Fashion");
        categories.add("Single-Use Plastic");
        categories.add("Food Emissions");
        categories.add("Travel");
        categories.add("Water");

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

        if (isFromEdit) {
            editQuestionModel = getIntent().getParcelableExtra("questionModel");

            selectTitleEditText.setText(editQuestionModel.title);
            descriptionEditText.setText(editQuestionModel.description);
            categorySpinner.setSelection(Integer.parseInt(editQuestionModel.category));
        }

        submitButton.setOnClickListener(view -> {
            String title = selectTitleEditText.getText().toString().trim();
            String description = descriptionEditText.getText().toString().trim();
            if (title.equalsIgnoreCase("")) {
                showMessage("Please enter title");
                return;
            }

            if (description.equalsIgnoreCase("")) {
                showMessage("Please enter description");
                return;
            }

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
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addQuestions)) {
            showMessage("Question added");
        } else if (apiTag.equalsIgnoreCase(updateQuestions)) {
            showMessage("Question updated");
        }
    }
}