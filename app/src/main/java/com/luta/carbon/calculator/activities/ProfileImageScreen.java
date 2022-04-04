package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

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
            Intent intent = new Intent(this, InterviewPreviewScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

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
            ImagePicker.Companion.with(this).crop().compress(1024).maxResultSize(1080, 1080).start();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("imageupload")) {
            userModel.profile_image = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            LutaPreferences.getInstance().getEditor().putString(Commons.profilepic, userModel.profile_image).apply();
            updateUser(this, userModel, "userProfileUpdate");
        } else if (apiTag.equalsIgnoreCase("userProfileUpdate")) {
            if (isSignup) {
                Intent intent = new Intent(this, InterviewPreviewScreen.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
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