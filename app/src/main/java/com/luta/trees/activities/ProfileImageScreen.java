package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.demoVideoUrl;
import static com.luta.trees.utils.Commons.demoVideoUrlForEcoShift;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MultipartBody;

public class ProfileImageScreen extends BaseActivity implements ResponseInterface {

    private UserModel userModel;
    private boolean isSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_image_screen);

        userModel = getIntent().getParcelableExtra("userModel");
        isSignup = getIntent().getBooleanExtra("isSignup", false);

        TextView skipTextView = findViewById(R.id.skipTextView);
        TextView cancelTextView = findViewById(R.id.cancelTextView);

        if (isSignup) {
            cancelTextView.setVisibility(View.GONE);
            skipTextView.setVisibility(View.VISIBLE);
        }

        cancelTextView.setOnClickListener(view -> {
            finish();
        });

        skipTextView.setOnClickListener(view -> {
            /*boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
            if (!userInfoAdded) {*/
            if (Commons.isRogersEnable()) {
                boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {
                    Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                    startActivity(intent);
                    finish();
                }
            } else if (Commons.isEcoShiftEnable()) {
                boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                if (!isOnBoardingQuestionComplete) {

                    Intent intent = new Intent(this, OnBoardingIntroActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                }
            } else {
                boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
                if (!userInfoAdded) {
                    Intent intent = new Intent(this, UserInformationScreen.class);
                    startActivity(intent);
                    finish();
                }
            }
            /*Intent intent = new Intent(this, InterviewPreviewScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();*/

            /*Intent intent = new Intent(this, ChooseYourInterest.class);
            intent.putExtra("userModel", userModel);
            intent.putExtra("isSignup", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();*/
        });

        CircleImageView userProfilePic = findViewById(R.id.userProfilePic);
        String proficPic = LutaPreferences.getInstance().getPref().getString(Commons.profilepic, "");
        if (!isDestroyed()) {
            Glide.with(this).load(proficPic).placeholder(R.drawable.default_user).into(userProfilePic);
        }
        userProfilePic.setOnClickListener(view -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pickImageLauncher.launch(new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build());
            } else {
                ImagePicker.Companion.with(this).crop().compress(1024).maxResultSize(1080, 1080).start();
            }

        });
    }

    private final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    String realPath = Commons.getRealPathFromUri(this, uri);

                    if (realPath != null && !realPath.isEmpty()) {
                        MultipartBody.Part part = prepareFilePart(realPath);
                        uploadImage(this, "imageupload", part);
                    }

                } else {
                    Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("imageupload")) {
            userModel.profile_image = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            LutaPreferences.getInstance().getEditor().putString(Commons.profilepic, userModel.profile_image).apply();
            updateUser(this, userModel, "userProfileUpdate");
        } else if (apiTag.equalsIgnoreCase("userProfileUpdate")) {
            if (isSignup) {
                /*boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
                if (!userInfoAdded) {*/
                if (Commons.isRogersEnable()) {
                    boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                    if (!isOnBoardingQuestionComplete) {
                        Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                        startActivity(intent);
                        finish();
                    }
                } else if (Commons.isEcoShiftEnable()) {
                    boolean isOnBoardingVideoComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingVideoComplete, false);
                    if (!isOnBoardingVideoComplete) {
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("isFromOnBoarding", true);
                        intent.putExtra("url", demoVideoUrlForEcoShift);
                        startActivity(intent);
                        finish();
                        return;
                    }

                    boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                    if (!isOnBoardingQuestionComplete) {

                        Intent intent = new Intent(this, OnBoardingIntroActivity.class);
                        startActivity(intent);
                        finish();
                        return;
                    }
                }
                /*Intent intent = new Intent(this, InterviewPreviewScreen.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();*/
/*                Intent intent = new Intent(this, ChooseYourInterest.class);
                intent.putExtra("userModel", userModel);
                intent.putExtra("isSignup", true);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();*/
            } else {
                setResult(RESULT_OK);
                finish();
            }

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {

            if (data != null) {
                Uri fileUri = data.getData();
                MultipartBody.Part part = prepareFilePart(fileUri.getPath());
                uploadImage(this, "imageupload", part);
            }
        }
    }
}