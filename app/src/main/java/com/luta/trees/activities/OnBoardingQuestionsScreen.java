package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.showSnackbar;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.OnBoardingPostModel;
import com.luta.trees.models.OnBoardingQuestionModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

public class OnBoardingQuestionsScreen extends BaseActivity implements ResponseInterface {
    private TextView questionTextView;
    private TextView answer1TextView;
    private TextView answer2TextView;
    private TextView answer3TextView;
    private TextView answer4TextView;
    private TextView answer11TextView;
    private TextView answer22TextView;
    private TextView answer33TextView;
    private TextView answer44TextView;
    private TextView timerTextView;
    private TextView questionCountTv;
    private RelativeLayout mainRelativeLayout;
    private RelativeLayout subHeaderLayout;
    private AppCompatButton nextButton;
    private CardView correctAnswerLayout;
    private int index = 0;
    private String selectedAnswer = "";
    private String correctAnsString = "";
    private int selectedView = -1;
    private boolean isCorrectAns = false;

    private CountDownTimer countDownTimer;
    private ArrayList<OnBoardingQuestionModel> notAnswered = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_on_boarding_questions_screen);
        setIds();
    }

    private void setIds() {

        questionTextView = findViewById(R.id.questionTextView);
        answer1TextView = findViewById(R.id.answer1TextView);
        answer2TextView = findViewById(R.id.answer2TextView);
        answer3TextView = findViewById(R.id.answer3TextView);
        answer4TextView = findViewById(R.id.answer4TextView);
        answer11TextView = findViewById(R.id.answer11TextView);
        answer22TextView = findViewById(R.id.answer22TextView);
        answer33TextView = findViewById(R.id.answer33TextView);
        answer44TextView = findViewById(R.id.answer44TextView);
        questionCountTv = findViewById(R.id.questionCountTv);
        timerTextView = findViewById(R.id.timerTextView);
        subHeaderLayout = findViewById(R.id.subHeaderLayout);
        nextButton = findViewById(R.id.nextButton);
        mainRelativeLayout = findViewById(R.id.mainRelativeLayout);
        correctAnswerLayout = findViewById(R.id.correctAnswerLayout);

        if (Commons.isEcoShiftEnable()) {
            subHeaderLayout.setVisibility(View.VISIBLE);
        }

        nextButton.setOnClickListener(v -> {
            int fkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (selectedAnswer.isEmpty() || selectedAnswer.equalsIgnoreCase("-1")) {
                showSnackbar(this, getResources().getString(R.string.str_no_answer_select), false);
                return;
            }
            isCorrectAns = selectedAnswer.equalsIgnoreCase(notAnswered.get(index).correct_answer);

            if (!Commons.isRogersEnable()) {
                showAnswerUI();
            }

            String correctAns = "0";
            if (isCorrectAns) {
                correctAns = "1";
                if (Commons.isEcoShiftEnable()) {
                    correctAnswerLayout.setVisibility(View.VISIBLE);
                }
            }

            if (Commons.isEcoShiftEnable()) {
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
            }

            OnBoardingPostModel postModel = new OnBoardingPostModel(fkUserId, notAnswered.get(index).id, notAnswered.get(index).fk_onboarding_question_group, Integer.parseInt(selectedAnswer), correctAns);
            postBoardingAnswer(this, postModel, "postBoardingAnswer");
        });
        getOnBoardingQuestion(this, 1, "getOnBoardingQuestion");

    }

    private void showAnswerUI() {
        if (!selectedAnswer.equalsIgnoreCase("5")) {
            if (isCorrectAns) {
                showMessage(getString(R.string.str_correct_answer));
            } else {
                showMessage(getString(R.string.str_wrong_answer));
            }
        }
        if (selectedView == 1) {
            answer1TextView.setTextColor(Color.parseColor("#FFFFFF"));
            answer11TextView.setTextColor(Color.parseColor("#FFFFFF"));
            if (isCorrectAns) {
                answer1TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.rightKnowledgeTestAnswerColor)));
            } else {
                answer1TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.red)));
            }
        } else if (selectedView == 2) {
            answer2TextView.setTextColor(Color.parseColor("#FFFFFF"));
            answer22TextView.setTextColor(Color.parseColor("#FFFFFF"));
            if (isCorrectAns) {
                answer2TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.rightKnowledgeTestAnswerColor)));
            } else {
                answer2TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.red)));
            }
        } else if (selectedView == 3) {
            answer3TextView.setTextColor(Color.parseColor("#FFFFFF"));
            answer33TextView.setTextColor(Color.parseColor("#FFFFFF"));
            if (isCorrectAns) {
                answer3TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.rightKnowledgeTestAnswerColor)));
            } else {
                answer3TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.red)));
            }
        } else if (selectedView == 4) {
            answer4TextView.setTextColor(Color.parseColor("#FFFFFF"));
            answer44TextView.setTextColor(Color.parseColor("#FFFFFF"));
            if (isCorrectAns) {
                answer4TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.rightKnowledgeTestAnswerColor)));
            } else {
                answer4TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.red)));
            }
        }
        correctAnsString = "";
        if (notAnswered.get(index).correct_answer.equalsIgnoreCase("1")) {
            correctAnsString = notAnswered.get(index).answer_option_1;
        } else if (notAnswered.get(index).correct_answer.equalsIgnoreCase("2")) {
            correctAnsString = notAnswered.get(index).answer_option_2;
        } else if (notAnswered.get(index).correct_answer.equalsIgnoreCase("3")) {
            correctAnsString = notAnswered.get(index).answer_option_3;
        } else if (notAnswered.get(index).correct_answer.equalsIgnoreCase("4")) {
            correctAnsString = notAnswered.get(index).answer_option_4;
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getOnBoardingQuestion")) {
            notAnswered = OnBoardingQuestionModel.getQuestions(jsonElement);
            if (notAnswered.size() > 0) {
                index = 0;
                nextQuestionSet();
                mainRelativeLayout.setVisibility(View.VISIBLE);
            }
        } else if (apiTag.equalsIgnoreCase("postBoardingAnswer")) {
            new Handler().postDelayed(() -> {
                if (Commons.isRogersEnable()) {
                    try {
                        JSONObject jsonObject = new JSONObject(jsonElement.toString());

                        String isCorrectAnswer = jsonObject.getString("is_answer_correct");

                        if (isCorrectAnswer != null && !isCorrectAnswer.isEmpty()) {
                            if (isCorrectAnswer.equalsIgnoreCase("1")) {
                                isCorrectAns = true;
                            } else {
                                isCorrectAns = false;
                            }
                        }

                        showAnswerUI();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                index = index + 1;
                if (notAnswered.size() > index) {
                    if (!selectedAnswer.equalsIgnoreCase("5")) {
                        if (!isCorrectAns) {

                            OnBoardingQuestionModel onBoardingQuestionModel = notAnswered.get(index - 1);

                            String answer = "";
                            if (selectedAnswer.equalsIgnoreCase("1")) {
                                answer = onBoardingQuestionModel.answer_option_1;
                            } else if (selectedAnswer.equalsIgnoreCase("2")) {
                                answer = onBoardingQuestionModel.answer_option_2;
                            } else if (selectedAnswer.equalsIgnoreCase("3")) {
                                answer = onBoardingQuestionModel.answer_option_3;
                            } else {
                                answer = onBoardingQuestionModel.answer_option_4;
                            }
                            showAlert(answer, false);
                            return;
                        }
                    }

                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        answerSelect(-1);
                        nextQuestionSet();
                    }, 2500);
                } else {
                    if (!selectedAnswer.equalsIgnoreCase("5")) {
                        if (!isCorrectAns) {

                            OnBoardingQuestionModel onBoardingQuestionModel = notAnswered.get(index - 1);

                            String answer = "";
                            if (selectedAnswer.equalsIgnoreCase("1")) {
                                answer = onBoardingQuestionModel.answer_option_1;
                            } else if (selectedAnswer.equalsIgnoreCase("2")) {
                                answer = onBoardingQuestionModel.answer_option_2;
                            } else if (selectedAnswer.equalsIgnoreCase("3")) {
                                answer = onBoardingQuestionModel.answer_option_3;
                            } else {
                                answer = onBoardingQuestionModel.answer_option_4;
                            }
                            showAlert(answer, true);
                            return;
                        }
                    }

                    LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingQuestionComplete, true).apply();

                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        Intent intent = new Intent(OnBoardingQuestionsScreen.this, RBCHomeScreen.class);
                        startActivity(intent);
                        finish();
                    }, 2500);
                }
            }, 1000);

        }
    }

    private void nextQuestionSet() {
        if (Commons.isEcoShiftEnable()) {
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }

            countDownTimer = new CountDownTimer(60000, 1000) {
                public void onTick(long millisUntilFinished) {
                    // Used for formatting digit to be in 2 digits only
                    NumberFormat f = new DecimalFormat("00");
                    long min = (millisUntilFinished / 60000) % 60;
                    long sec = (millisUntilFinished / 1000) % 60;
                    timerTextView.setText(f.format(min) + ":" + f.format(sec));
                }

                // When the task is over it will print 00:00:00 there
                public void onFinish() {
                    timerTextView.setText("00:00");
                    selectedAnswer = "5";
                    answerSelect(5);

                    nextButton.performClick();
                }
            }.start();

            int currentQuestionCount = index + 1;

            questionCountTv.setText(getResources().getString(R.string.str_questions) + " " + currentQuestionCount);

            correctAnswerLayout.setVisibility(View.GONE);
        }


        OnBoardingQuestionModel contestQuestionModel = notAnswered.get(index);

        questionTextView.setText(contestQuestionModel.question_text);
        answer1TextView.setText(contestQuestionModel.answer_option_1);
        answer2TextView.setText(contestQuestionModel.answer_option_2);
        answer3TextView.setText(contestQuestionModel.answer_option_3);
        answer4TextView.setText(contestQuestionModel.answer_option_4);

        ArrayList<Integer> positions = new ArrayList<>();
        positions.add(1);
        positions.add(2);
        positions.add(3);
        positions.add(4);

        if (contestQuestionModel.answer_option_1.equalsIgnoreCase("")) {
            positions.remove((Integer) 1);
        }
        if (contestQuestionModel.answer_option_2.equalsIgnoreCase("")) {
            positions.remove((Integer) 2);
        }
        if (contestQuestionModel.answer_option_3.equalsIgnoreCase("")) {
            positions.remove((Integer) 3);
        }
        if (contestQuestionModel.answer_option_4.equalsIgnoreCase("")) {
            positions.remove((Integer) 4);
        }
        answer3TextView.setVisibility(View.VISIBLE);
        answer33TextView.setVisibility(View.VISIBLE);
        answer44TextView.setVisibility(View.VISIBLE);
        answer4TextView.setVisibility(View.VISIBLE);
        if (positions.size() != 4) {
            if (positions.size() == 2) {
                answer3TextView.setVisibility(View.GONE);
                answer33TextView.setVisibility(View.GONE);
                answer44TextView.setVisibility(View.GONE);
                answer4TextView.setVisibility(View.GONE);
            } else if (positions.size() == 3) {
                answer44TextView.setVisibility(View.GONE);
                answer4TextView.setVisibility(View.GONE);
            }
        }

        answer1TextView.setOnClickListener(v -> answerSelect(1));
        answer2TextView.setOnClickListener(v -> answerSelect(2));
        answer3TextView.setOnClickListener(v -> answerSelect(3));
        answer4TextView.setOnClickListener(v -> answerSelect(4));
    }

    private void answerSelect(int whichAns) {
        answer1TextView.setBackgroundTintList(null);
        answer2TextView.setBackgroundTintList(null);
        answer3TextView.setBackgroundTintList(null);
        answer4TextView.setBackgroundTintList(null);

        answer1TextView.setTextColor(Color.parseColor("#353635"));
        answer2TextView.setTextColor(Color.parseColor("#353635"));
        answer3TextView.setTextColor(Color.parseColor("#353635"));
        answer4TextView.setTextColor(Color.parseColor("#353635"));

        answer11TextView.setTextColor(Color.parseColor("#353635"));
        answer22TextView.setTextColor(Color.parseColor("#353635"));
        answer33TextView.setTextColor(Color.parseColor("#353635"));
        answer44TextView.setTextColor(Color.parseColor("#353635"));

        selectedView = whichAns;
        selectedAnswer = String.valueOf(whichAns);
        if (whichAns == 1) {
            answer1TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.light_gray)));
        } else if (whichAns == 2) {
            answer2TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.light_gray)));
        } else if (whichAns == 3) {
            answer3TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.light_gray)));
        } else if (whichAns == 4) {
            answer4TextView.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.light_gray)));
        }
    }

    private void showAlert(String answer, boolean isLast) {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.popup_contest_question_info, null);
        ImageView imageView = bottomSheetView.findViewById(R.id.imageView);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView descriptionTextView = bottomSheetView.findViewById(R.id.descriptionTextView);
        TextView queTextView = bottomSheetView.findViewById(R.id.queTextView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });
        descriptionTextView.setVisibility(View.GONE);

        queTextView.setText(getString(R.string.str_nice_try_but_the_right_answer_is) + answer);
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.embarrased));

        changePwBottomSheet.setOnDismissListener(dialog -> {
            if (isLast) {
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingQuestionComplete, true).apply();
                Intent intent = new Intent(OnBoardingQuestionsScreen.this, RBCHomeScreen.class);
                startActivity(intent);
                finish();
            } else {
                answerSelect(-1);
                nextQuestionSet();
            }
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (Commons.isEcoShiftEnable()) {
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }

    }
}