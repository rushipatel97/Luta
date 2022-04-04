package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterUploadImages;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.NrCanAutoMobileAuditModel;
import com.luta.carbon.calculator.models.ProofPurchaseModel;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

import okhttp3.MultipartBody;

public class SelectUploadedImages extends BaseActivity implements ResponseInterface {

    private ArrayList<Uri> uris = new ArrayList<>();
    private AdapterUploadImages adapterUploadImages;
    private boolean isFromRewards;
    private boolean isOnlyRewards;
    private boolean isAC;
    private boolean isFurnace;
    private NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    private int airId;
    private int furanceId;
    private int nrCanId;
    private int apiCounter = 0;
    private int total = 0;
    private ArrayList<String> urls = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uploaded_images);

        isOnlyRewards = getIntent().getBooleanExtra("isOnlyRewards", false);
        isFromRewards = getIntent().getBooleanExtra("isFromRewards", false);
        isFurnace = getIntent().getBooleanExtra("isFurnace", false);
        isAC = getIntent().getBooleanExtra("isAC", false);
        airId = getIntent().getIntExtra("airId", 0);
        furanceId = getIntent().getIntExtra("furanceId", 0);
        nrCanAutoMobileAuditModel = getIntent().getParcelableExtra("nrCanAutoMobileAuditModel");

        setIds();
    }

    private void setIds() {
        TextView uploadButton = findViewById(R.id.uploadButton);
        TextView selectImageButton = findViewById(R.id.selectImageButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        RecyclerView uploadedImagesRecyclerView = findViewById(R.id.uploadedImagesRecyclerView);

        uris = new ArrayList<>();
        uris.add(getIntent().getParcelableExtra("fileUri"));

        adapterUploadImages = new AdapterUploadImages(this, uris);
        uploadedImagesRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        uploadedImagesRecyclerView.setAdapter(adapterUploadImages);

        backIcon.setOnClickListener(view -> finish());

        selectImageButton.setOnClickListener(view -> ImagePicker.Companion.with(this).crop().compress(1024)
                .maxResultSize(1080, 1080).start());

        uploadButton.setOnClickListener(view -> {
            if (isFromRewards) {
                addNrCanAutoMobileAudit(this, nrCanAutoMobileAuditModel, Commons.nrcanPostApi);
            } else if (isFurnace || isAC || isOnlyRewards) {
                uploadImags();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ImagePicker.REQUEST_CODE && resultCode == RESULT_OK) {
            if (data != null) {
                Uri fileUri = data.getData();
                uris.add(fileUri);

                if (adapterUploadImages != null) {
                    adapterUploadImages.notifyDataSetChanged();
                }
            }
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.nrcanPostApi)) {

            NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel = NrCanAutoMobileAuditModel.getNrCanModel(jsonElement);
            if (nrCanAutoMobileAuditModel != null) {
                nrCanId = nrCanAutoMobileAuditModel.id;
                uploadImags();
            }
        } else if (apiTag.equalsIgnoreCase("imageupload")) {
            String fullImageUrl = Commons.getJsonString(jsonElement.getAsJsonObject(), "fullImageUrl");
            urls.add(fullImageUrl);
            setCounter();
        } else if (apiTag.equalsIgnoreCase("proof")) {
            Intent intent = new Intent(this, ThankYouScreen.class);
            startActivity(intent);
            finish();
        }
    }

    private void setCounter() {
        apiCounter = apiCounter + 1;
        if (apiCounter == total) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < urls.size(); i++) {
                if (urls.size() == (i + 1)) {
                    stringBuilder.append(urls.get(i));
                } else {
                    stringBuilder.append(urls.get(i)).append(",");
                }
            }

            ProofPurchaseModel proofPurchaseModel = new ProofPurchaseModel();
            proofPurchaseModel.proof_of_purchase_image_url = stringBuilder.toString();

            if (isOnlyRewards){
                proofPurchaseModel.fk_reference_id = 0;
                proofPurchaseModel.proof_of_purchase_image_type = "3";
            }else if (isAC) {
                proofPurchaseModel.fk_reference_id = airId;
                proofPurchaseModel.proof_of_purchase_image_type = "1";
            } else if (isFurnace) {
                proofPurchaseModel.fk_reference_id = furanceId;
                proofPurchaseModel.proof_of_purchase_image_type = "0";
            } else if (isFromRewards) {
                proofPurchaseModel.fk_reference_id = nrCanId;
                proofPurchaseModel.proof_of_purchase_image_type = "2";
            }

            uploadProofOfPurchase(this, "proof", proofPurchaseModel);
        }
    }

    private void uploadImags() {
        total = uris.size();
        for (int i = 0; i < uris.size(); i++) {
            MultipartBody.Part part = prepareFilePart(uris.get(i).getPath());
            uploadImage(this, "imageupload", part);
        }
    }
}