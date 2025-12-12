package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.isLutaDemoEnable;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ContestModel;
import com.luta.trees.models.ContestQuestionModel;
import com.luta.trees.models.PostModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

public class ContestQuestionScreen extends BaseActivity implements ResponseInterface {

    private ContestModel contestModel;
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
    private AppCompatButton nextButton;
    private RelativeLayout mainRelativeLayout;
    private ImageView cancelImageView;
    private ArrayList<ContestQuestionModel> notAnswered = new ArrayList<>();
    private int index = 0;
    private CountDownTimer countDownTimer;
    private String selectedAnswer = "";
    private String correctAnsString = "";
    private int selectedView = -1;
    private boolean isCorrectAns = false;
    private boolean isQuit = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contests_question_screen);

        contestModel = getIntent().getParcelableExtra("contestModel");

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
        timerTextView = findViewById(R.id.timerTextView);
        nextButton = findViewById(R.id.nextButton);
        mainRelativeLayout = findViewById(R.id.mainRelativeLayout);
        cancelImageView = findViewById(R.id.cancelImageView);
        LinearLayout lyStopwatch = findViewById(R.id.lyStopwatch);
        ImageView imgStopwatch = findViewById(R.id.imgStopwatch);
        if (Commons.isLutaDemoEnable()) {
            try {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    // make it lighter (add offset)
                    int r = (backgroundColor >> 16) & 0xFF;
                    int g = (backgroundColor >> 8) & 0xFF;
                    int b = backgroundColor & 0xFF;

                    float factor = 0.5f; // try 0.6 or 0.7 for even lighter

                    r = Math.min(255, (int) (r + (255 - r) * factor));
                    g = Math.min(255, (int) (g + (255 - g) * factor));
                    b = Math.min(255, (int) (b + (255 - b) * factor));

                    int lighterColor = Color.rgb(r, g, b);
                    nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                    lyStopwatch.setBackground(getResources().getDrawable(R.drawable.background_rounded));
                    lyStopwatch.setBackgroundTintList(ColorStateList.valueOf(lighterColor));
                    imgStopwatch.setImageTintList(ColorStateList.valueOf(backgroundColor));
                    timerTextView.setTextColor(backgroundColor);
                }
            } catch (Exception e) {
            }
        }
        cancelImageView.setOnClickListener(v -> {
            isQuit = true;
            selectedAnswer = "5";
            answerSelect(5);

            nextButton.performClick();
        });

        nextButton.setOnClickListener(v -> {
            int fkUserId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (selectedAnswer.isEmpty() || selectedAnswer.equalsIgnoreCase("-1")) {
                showSnackbar(this, getResources().getString(R.string.str_no_answer_select), false);
                return;
            }
            isCorrectAns = selectedAnswer.equalsIgnoreCase(notAnswered.get(index).correct_answer_option);

            if (!Commons.isRogersEnable()) {
                showAnsUI();
            }

            if (countDownTimer != null) {
                countDownTimer.cancel();
            }

            String correctAns = "0";
            if (isCorrectAns) {
                correctAns = "1";
            }

            PostModel postModel = new PostModel(fkUserId, notAnswered.get(index).fkContestId, notAnswered.get(index).id, selectedAnswer, correctAns);
            postConstestAnswer(this, postModel, "postConstestAnswer");
        });

        getContestQuestion(this, contestModel.id, "getContestQuestion");
    }

    private void showAnsUI() {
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
        if (notAnswered.get(index).correct_answer_option.equalsIgnoreCase("1")) {
            correctAnsString = notAnswered.get(index).answer_option_1;
        } else if (notAnswered.get(index).correct_answer_option.equalsIgnoreCase("2")) {
            correctAnsString = notAnswered.get(index).answer_option_2;
        } else if (notAnswered.get(index).correct_answer_option.equalsIgnoreCase("3")) {
            correctAnsString = notAnswered.get(index).answer_option_3;
        } else if (notAnswered.get(index).correct_answer_option.equalsIgnoreCase("4")) {
            correctAnsString = notAnswered.get(index).answer_option_4;
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("getContestQuestion")) {
            notAnswered = ContestQuestionModel.getQuestionsNotAnswered(jsonElement);

            if (notAnswered.size() > 0) {
                index = 0;
                nextQuestionSet();
                mainRelativeLayout.setVisibility(View.VISIBLE);
            } else {
                /*showMessage("You have answered all the questions for this contest.");
                finish();*/
                Intent intent = new Intent(this, ThankYouScreen.class);
                intent.putExtra("isFromContest", true);
                startActivity(intent);
                finish();
            }
        } else if (apiTag.equalsIgnoreCase("postConstestAnswer")) {
            PostModel postModel = PostModel.getPostal(jsonElement);
            if (Commons.isRogersEnable() || isLutaDemoEnable()) {
                try {
                    JSONObject jsonObject = new JSONObject(jsonElement.toString());

                    String isCorrectAnswer = jsonObject.getString("isCorrectAnswer");

                    if (isCorrectAnswer != null && !isCorrectAnswer.isEmpty()) {
                        if (isCorrectAnswer.equalsIgnoreCase("1")) {
                            isCorrectAns = true;
                        } else {
                            isCorrectAns = false;
                        }
                    }
                    showAnsUI();
                } catch (Exception e) {
                    e.printStackTrace();
                }

              /*  if (notAnswered.get(index).question_knowledge_text.isEmpty() || notAnswered.get(index).question_knowledge_text.isBlank()) {
                    if (isQuit) {
                        finish();
                        return;
                    }

                    answerSelect(-1);

                    index = index + 1;
                    if (notAnswered.size() > index) {
                        nextQuestionSet();
                    } else {
                        Intent intent = new Intent(this, ThankYouScreen.class);
                        intent.putExtra("isFromContest", true);
                        startActivity(intent);
                        finish();
                    }
                } else {*/
                new Handler().postDelayed(() -> showDescription(notAnswered.get(index).question_knowledge_text, postModel.user_earned_point, isCorrectAns), 1000);
                //  }
            } else {
                new Handler().postDelayed(() -> showDescription(notAnswered.get(index).question_knowledge_text, postModel.user_earned_point, isCorrectAns), 1000);
            }

            selectedAnswer = "";
        }
    }

    private void nextQuestionSet() {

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

        ContestQuestionModel contestQuestionModel = notAnswered.get(index);

        questionTextView.setText(contestQuestionModel.question_title);
        answer1TextView.setText(contestQuestionModel.answer_option_1);
        answer2TextView.setText(contestQuestionModel.answer_option_2);
        answer3TextView.setText(contestQuestionModel.answer_option_3);
        answer4TextView.setText(contestQuestionModel.answer_option_4);

        if (Commons.isRogersEnable() || isLutaDemoEnable()) {
            hideEmptyTextView(answer1TextView, answer11TextView, contestQuestionModel.answer_option_1);
            hideEmptyTextView(answer2TextView, answer22TextView, contestQuestionModel.answer_option_2);
            hideEmptyTextView(answer3TextView, answer33TextView, contestQuestionModel.answer_option_3);
            hideEmptyTextView(answer4TextView, answer44TextView, contestQuestionModel.answer_option_4);
        }

        answer1TextView.setOnClickListener(v -> answerSelect(1));
        answer2TextView.setOnClickListener(v -> answerSelect(2));
        answer3TextView.setOnClickListener(v -> answerSelect(3));
        answer4TextView.setOnClickListener(v -> answerSelect(4));
    }

    private void hideEmptyTextView(TextView textView, TextView textView2, String answerOption) {
        if (answerOption.isEmpty() || answerOption.isBlank()) {
            textView.setVisibility(View.GONE);
            textView2.setVisibility(View.GONE);
        } else {
            textView.setVisibility(View.VISIBLE);
            textView2.setVisibility(View.VISIBLE);
        }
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

    @Override
    public void onBackPressed() {
    }

    public void showDescription(String description, String points, boolean wrongAns) {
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
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                queTextView.setTextColor(backgroundColor);
            }
        }
        if (isQuit) {
            queTextView.setText(getString(R.string.str_sorry_to_see_you_go_the_right_answer_is) + correctAnsString);
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.ashamed));
        } else if (selectedAnswer != null && selectedAnswer.equalsIgnoreCase("5")) {
            queTextView.setText(getString(R.string.str_oops_time_out_the_right_answer_is) + correctAnsString);
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.ashamed));
        } else if (!wrongAns) {
            queTextView.setText(getString(R.string.str_nice_try_but_the_right_answer_is) + correctAnsString);
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.embarrased));
        }

        changePwBottomSheet.setOnDismissListener(dialog -> {

            if (isQuit) {
                finish();
                return;
            }

            answerSelect(-1);

            index = index + 1;
            if (notAnswered.size() > index) {
                nextQuestionSet();
            } else {
                /*showMessage("You have answered all the questions for this contest.");
                finish();*/
                Intent intent = new Intent(this, ThankYouScreen.class);
                intent.putExtra("isFromContest", true);
                startActivity(intent);
                finish();
            }
        });

        descriptionTextView.setText(Html.fromHtml(description + "<br>" + getString(R.string.str_you_earned) + points + getString(R.string.str_points)));

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}