package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class CarbonNeutralModel implements Parcelable {
    public double footprint;
    public double totalimpact;
    public double treesaving;
    public double averageimpact;
    public int treetocarbonneutral;
    public int amount;
    public CarbonNeutralModel(){

    }
    protected CarbonNeutralModel(Parcel in) {
        this.footprint = in.readInt();
        this.totalimpact = in.readInt();
        this.treesaving = in.readInt();
        this.averageimpact = in.readInt();
        this.treetocarbonneutral = in.readInt();
        this.amount = in.readInt();
    }

    public static final Creator<CarbonNeutralModel> CREATOR = new Creator<CarbonNeutralModel>() {
        @Override
        public CarbonNeutralModel createFromParcel(Parcel in) {
            return new CarbonNeutralModel(in);
        }

        @Override
        public CarbonNeutralModel[] newArray(int size) {
            return new CarbonNeutralModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }
    public static CarbonNeutralModel getCarbons(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            CarbonNeutralModel carbonNeutralModel = new CarbonNeutralModel();
            carbonNeutralModel.decodeJson(jsonElement.getAsJsonObject());
            return carbonNeutralModel;
        }
        return null;
    }
    private void decodeJson(JsonObject jsonObject) {
        footprint = Commons.getJsonDouble(jsonObject, "footprint");
        totalimpact = Commons.getJsonDouble(jsonObject, "totalimpact");
        treesaving = Commons.getJsonDouble(jsonObject, "treesaving");
        treetocarbonneutral = Commons.getJsonInt(jsonObject, "treetocarbonneutral");
        amount = Commons.getJsonInt(jsonObject, "amount");
        averageimpact = Commons.getJsonDouble(jsonObject, "averageimpact");
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int i) {
        dest.writeInt(this.treetocarbonneutral);
        dest.writeInt(this.amount);
        dest.writeDouble(this.footprint);
        dest.writeDouble(this.totalimpact);
        dest.writeDouble(this.averageimpact);
        dest.writeDouble(this.treesaving);
    }
}
