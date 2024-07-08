package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterSurveyHeatCool;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.RecommendationAnswerModel;
import com.luta.trees.models.SurveyAnswerModel;
import com.luta.trees.models.SurveyHeatCoolModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class SurveyHeatCoolActivity1 extends BaseActivity implements ResponseInterface, AdapterSurveyHeatCool.OnItemSelectedListener {

    private RecyclerView surveyRv;
    private TextView nextButton;
    private TextView noDataFoundTv;
    private TextView titleTv;
    private ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelMainArrayList = new ArrayList<>();
    private ArrayList<SurveyAnswerModel> answerModelList = new ArrayList<>();
    private int currentStep = 1;
    private int currentQuestion = 0;
    private int fromWhichScreen = 0;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    private boolean isFromSurvey = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_heat_cool1);
        init();
        // getSurveyQuestions(this, "getSurveyQuestions");
        getSurveyQuestionsByType(this, String.valueOf(fromWhichScreen), "getSurveyQuestions");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        surveyRv = findViewById(R.id.surveyRv);
        nextButton = findViewById(R.id.nextButton);
        titleTv = findViewById(R.id.titleTv);
        noDataFoundTv = findViewById(R.id.noDataFoundTv);
        TextView headerTv = findViewById(R.id.headerTv);
        backIcon.setOnClickListener(v -> {
            finish();
        });
        isFromSurvey = getIntent().getBooleanExtra("isFromSurvey", true);

        nextButton.setOnClickListener(v -> {
            ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelList = new ArrayList<>();
            if (isFromSurvey) {
                currentStep = currentStep + 1;


                for (SurveyHeatCoolModel item : surveyHeatCoolModelMainArrayList) {
                    if (item.step.equals(String.valueOf(currentStep))) {
                        surveyHeatCoolModelList.add(item);
                    }
                }
                if (!surveyHeatCoolModelList.isEmpty()) {
                    AdapterSurveyHeatCool adapterSurveyHeatCool = new AdapterSurveyHeatCool(this, surveyHeatCoolModelList, this);
                    LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                    surveyRv.setLayoutManager(linearLayout);
                    surveyRv.setAdapter(adapterSurveyHeatCool);
                } else {
                    if (!answerModelList.isEmpty()) {
                        surveyAnswerSubmission(this, answerModelList, "surveyAnswerSubmit");
                    } else {
                        showMessage(getResources().getString(R.string.str_select_your_answer));
                    }

                }
            } else {
                if (!answerModelList.isEmpty()) {
                    currentQuestion = currentQuestion + 1;
                    String optionTextValue = "";

                    if (surveyHeatCoolModelMainArrayList.size() > currentQuestion) {
                        String submittedAnswer = answerModelList.get(answerModelList.size() - 1).user_submitted_answer;
                        int questionId = answerModelList.get(answerModelList.size() - 1).fk_survey_question_id;

                        for (SurveyHeatCoolModel survey : surveyHeatCoolModelMainArrayList) {

                            if (questionId == survey.id) {
                                if (survey.option_type.equals("0")) {
                                    if (submittedAnswer.equals(survey.option_1)) {
                                        optionTextValue = survey.option_text_1;
                                        break;
                                    } else if (submittedAnswer.equals(survey.option_2)) {
                                        optionTextValue = survey.option_text_2;
                                        break;
                                    } else if (submittedAnswer.equals(survey.option_3)) {
                                        optionTextValue = survey.option_text_3;
                                        break;
                                    } else if (submittedAnswer.equals(survey.option_4)) {
                                        optionTextValue = survey.option_text_4;
                                        break;
                                    }
                                } else if (survey.option_type.equals("1")) {
                                    ArrayList<String> spinnerArrayList = new ArrayList<>(Arrays.asList(survey.option_1.split(",")));

                                    for (int i = 0; i < spinnerArrayList.size(); i++) {

                                        if (spinnerArrayList.get(i).equals(submittedAnswer)) {
                                            if (i == 0) {
                                                optionTextValue = survey.option_text_1;
                                                break;
                                            } else if (i == 1) {
                                                optionTextValue = survey.option_text_2;
                                                break;
                                            } else if (i == 2) {
                                                optionTextValue = survey.option_text_3;
                                                break;
                                            } else if (i == 3) {
                                                optionTextValue = survey.option_text_4;
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                }
                            }


                        }

                        if (!optionTextValue.isEmpty()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                            builder.setMessage(optionTextValue)
                                    .setCancelable(false)
                                    .setPositiveButton(getResources().getString(R.string.ok), (dialog, id) -> {
                                        dialog.dismiss();
                                        finish();
                                    });
                            AlertDialog alert = builder.create();
                            alert.show();
                        } else {
                            if (surveyHeatCoolModelMainArrayList.size() > currentQuestion) {
                                surveyHeatCoolModelList.add(surveyHeatCoolModelMainArrayList.get(currentQuestion));

                                AdapterSurveyHeatCool adapterSurveyHeatCool = new AdapterSurveyHeatCool(this, surveyHeatCoolModelList, this);
                                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                                surveyRv.setLayoutManager(linearLayout);
                                surveyRv.setAdapter(adapterSurveyHeatCool);
                            }
                        }
                    } else {
                        String submittedAnswer = answerModelList.get(answerModelList.size() - 1).user_submitted_answer;
                        if (submittedAnswer.isEmpty()) {
                            showMessage("Enter data");
                            return;
                        }

                        RecommendationAnswerModel recommendationAnswerModel = new RecommendationAnswerModel();
                        for (int i = 0; i < answerModelList.size(); i++) {
                            if (i == 0) {
                                recommendationAnswerModel.house_type = answerModelList.get(i).user_submitted_answer;
                            } else if (i == 1) {
                                recommendationAnswerModel.cool_option_type = answerModelList.get(i).user_submitted_answer;
                            } else if (i == 2) {
                                recommendationAnswerModel.heat_option_type = answerModelList.get(i).user_submitted_answer;
                            } else if (i == 3) {
                                recommendationAnswerModel.approximate_floor_area = answerModelList.get(i).user_submitted_answer;
                            }
                        }

                        recommendationAnswerSubmission(this, recommendationAnswerModel, "recommendationAnswerSubmission");
                        Log.e("lastQuestionSubmit", "init: " + recommendationAnswerModel);
                    }

                }


            }

        });
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
        }

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getSurveyQuestions")) {
            surveyHeatCoolModelMainArrayList = SurveyHeatCoolModel.surveyHeatCoolModelList(jsonElement);
            if (isFromSurvey) {
                Iterator<SurveyHeatCoolModel> iterator = surveyHeatCoolModelMainArrayList.iterator();
                while (iterator.hasNext()) {
                    SurveyHeatCoolModel item = iterator.next();
                    if (item.is_for_recommendation.equals("1")) {
                        iterator.remove();
                    }
                }
            } else {
                Iterator<SurveyHeatCoolModel> iterator = surveyHeatCoolModelMainArrayList.iterator();
                while (iterator.hasNext()) {
                    SurveyHeatCoolModel item = iterator.next();
                    if (item.is_for_recommendation.equals("0")) {
                        iterator.remove();
                    }
                }
            }

            ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelList = new ArrayList<>();

            if (isFromSurvey) {
                for (SurveyHeatCoolModel item : surveyHeatCoolModelMainArrayList) {
                    if (item.step.equals(String.valueOf(currentStep))) {
                        surveyHeatCoolModelList.add(item);
                    }
                }
            } else {
                if (surveyHeatCoolModelMainArrayList.size() > currentQuestion) {
                    surveyHeatCoolModelList.add(surveyHeatCoolModelMainArrayList.get(currentQuestion));
                }
            }

            if (!surveyHeatCoolModelList.isEmpty()) {
                titleTv.setVisibility(View.VISIBLE);
                nextButton.setVisibility(View.VISIBLE);
                surveyRv.setVisibility(View.VISIBLE);
                noDataFoundTv.setVisibility(View.GONE);

                if (!isFromSurvey) {
                    titleTv.setText(getResources().getString(R.string.str_create_view_recom));
                }

                AdapterSurveyHeatCool adapterSurveyHeatCool = new AdapterSurveyHeatCool(this, surveyHeatCoolModelList, this);
                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                surveyRv.setLayoutManager(linearLayout);
                surveyRv.setAdapter(adapterSurveyHeatCool);
            } else {
                titleTv.setVisibility(View.GONE);
                nextButton.setVisibility(View.GONE);
                surveyRv.setVisibility(View.GONE);
                noDataFoundTv.setVisibility(View.VISIBLE);

                if (isFromSurvey) {
                    noDataFoundTv.setText(getResources().getString(R.string.str_survey_not_found));
                }
            }
        } else if (apiTag.equalsIgnoreCase("surveyAnswerSubmit")) {
            showMessage("Survey Completed");
            finish();
        } else if (apiTag.equalsIgnoreCase("recommendationAnswerSubmission")) {
            String jsonString = jsonElement.toString();

            Intent intent = new Intent(this, RecommendadtionListActivity.class);
            intent.putExtra("jsonString", jsonString);
            startActivity(intent);
            finish();

            Log.e("checkJson", "success: " + jsonElement);
        }
    }

    @Override
    public void onItemSelected(int id, String selectedAnswerNumber) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        boolean isUpdate = false;
        if (answerModelList.size() > 0) {
            for (SurveyAnswerModel item : answerModelList) {
                if (item.fk_survey_question_id == id) {
                    isUpdate = true;
                    item.user_submitted_answer = selectedAnswerNumber;
                    break;
                }
            }
            if (!isUpdate) {
                SurveyAnswerModel surveyAnswerModel = new SurveyAnswerModel(userId, id, selectedAnswerNumber);
                answerModelList.add(surveyAnswerModel);
            }
        } else {
            SurveyAnswerModel surveyAnswerModel = new SurveyAnswerModel(userId, id, selectedAnswerNumber);
            answerModelList.add(surveyAnswerModel);
        }
        Log.e("checkAnswerModel", ": " + answerModelList);

    }
}