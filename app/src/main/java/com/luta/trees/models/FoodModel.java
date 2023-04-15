package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class FoodModel implements Parcelable {

    public int id;
    public int fk_user_id;
    public String eat_meat;
    public String eat_beef_or_lamb;
    public double ghg_emission;
    public long creationTimestamp;
    public int ounces;

    public static ArrayList<FoodModel> getFood(JsonElement jsonElement) {
        ArrayList<FoodModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                FoodModel dealsModel = new FoodModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        eat_meat = Commons.getJsonString(jsonObject, "eat_meat");
        eat_beef_or_lamb = Commons.getJsonString(jsonObject, "eat_beef_or_lamb");
        ghg_emission = Commons.getJsonDouble(jsonObject, "ghg_emission");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.eat_meat);
        dest.writeString(this.eat_beef_or_lamb);
        dest.writeDouble(this.ghg_emission);
        dest.writeLong(this.creationTimestamp);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.eat_meat = source.readString();
        this.eat_beef_or_lamb = source.readString();
        this.ghg_emission = source.readDouble();
        this.creationTimestamp = source.readLong();
    }

    public FoodModel() {
    }

    protected FoodModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.eat_meat = in.readString();
        this.eat_beef_or_lamb = in.readString();
        this.ghg_emission = in.readDouble();
        this.creationTimestamp = in.readLong();
    }

    public static final Creator<FoodModel> CREATOR = new Creator<FoodModel>() {
        @Override
        public FoodModel createFromParcel(Parcel source) {
            return new FoodModel(source);
        }

        @Override
        public FoodModel[] newArray(int size) {
            return new FoodModel[size];
        }
    };
}
