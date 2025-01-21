package com.luta.trees.activities;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.luta.trees.utils.Commons.callGalleryPermission;
import static com.luta.trees.utils.Commons.demoVideoUrl;
import static com.luta.trees.utils.Commons.demoVideoUrlForEcoShift;
import static com.luta.trees.utils.Commons.galleryPermissionCheck;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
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

import java.util.Calendar;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MultipartBody;

public class ProfileImageScreen extends BaseActivity implements ResponseInterface {

    private UserModel userModel;
    private boolean isSignup;
    private Uri cameraImageUri = null;
    private CircleImageView userProfilePic;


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

        userProfilePic = findViewById(R.id.userProfilePic);
        String proficPic = LutaPreferences.getInstance().getPref().getString(Commons.profilepic, "");
        if (!isDestroyed()) {
            Glide.with(this).load(proficPic).placeholder(R.drawable.default_user).into(userProfilePic);
        }
        userProfilePic.setOnClickListener(view -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                showImageDialog();
            } else {
                ImagePicker.Companion.with(this).crop().compress(1024).maxResultSize(1080, 1080).start();
            }

        });
    }

    private void showImageDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.popup_media);

        TextView imageTextView = dialog.findViewById(R.id.imageTextView);
        TextView videoTextView = dialog.findViewById(R.id.videoTextView);
        TextView infoText = dialog.findViewById(R.id.infoText);

        infoText.setText(getResources().getString(R.string.str_image));
        imageTextView.setText(getResources().getString(R.string.str_capture));
        videoTextView.setText(getResources().getString(R.string.str_gallery));

        imageTextView.setOnClickListener(view -> {
            dialog.dismiss();

            if (galleryPermissionCheck(this)) {
                callGalleryPermission(this);
            } else {
                openCamera();
            }
        });

        videoTextView.setOnClickListener(view -> {
            dialog.dismiss();
            pickImageLauncher.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });

        dialog.getWindow().setLayout(MATCH_PARENT, WRAP_CONTENT);
        dialog.show();
    }

    private void openCamera() {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, "image_" + System.currentTimeMillis() + ".jpg");
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");

        // Insert an empty image into the MediaStore
        Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if (uri != null) {
            cameraImageUri = uri;
            takePictureLauncher.launch(uri);
        }
    }

    private final ActivityResultLauncher<Uri> takePictureLauncher =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), success -> {
                if (success) {
                    if (cameraImageUri != null) {
                        String realPath = Commons.getRealPathFromUri(this, cameraImageUri);

                        if (realPath != null && !realPath.isEmpty()) {
                            MultipartBody.Part part = prepareFilePart(realPath);

                            Glide.with(this)
                                    .load("file://" + realPath)
                                    .placeholder(R.drawable.default_user)
                                    .into(userProfilePic);
                            uploadImage(this, "imageupload", part);
                        }

                    }
                }
            });

    private final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    String realPath = Commons.getRealPathFromUri(this, uri);

                    if (realPath != null && !realPath.isEmpty()) {
                        MultipartBody.Part part = prepareFilePart(realPath);
                        Glide.with(this)
                                .load("file://" + realPath)
                                .placeholder(R.drawable.default_user)
                                .into(userProfilePic);
                        uploadImage(this, "imageupload", part);
                    }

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