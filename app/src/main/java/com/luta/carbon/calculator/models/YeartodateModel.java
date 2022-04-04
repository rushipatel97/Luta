package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class YeartodateModel implements Parcelable {

    public int id;
    public int fk_user_id;
    public String furance_co2_consumption;
    public String ac_co2_consumption;
    public String daily_average_communte_co2_consumption;
    public String food_co2_consumption;
    public String air_travel_co2_consumption;
    public String furnace_saving;
    public String ac_saving;
    public String tree_saving;
    public long creationTimestamp;
    public UserModel user;

    public YeartodateModel(){

    }

    protected YeartodateModel(Parcel in) {
        id = in.readInt();
        fk_user_id = in.readInt();
        furance_co2_consumption = in.readString();
        ac_co2_consumption = in.readString();
        daily_average_communte_co2_consumption = in.readString();
        food_co2_consumption = in.readString();
        air_travel_co2_consumption = in.readString();
        furnace_saving = in.readString();
        ac_saving = in.readString();
        tree_saving = in.readString();
        creationTimestamp = in.readLong();
        user = in.readParcelable(UserModel.class.getClassLoader());
    }

    public static final Creator<YeartodateModel> CREATOR = new Creator<YeartodateModel>() {
        @Override
        public YeartodateModel createFromParcel(Parcel in) {
            return new YeartodateModel(in);
        }

        @Override
        public YeartodateModel[] newArray(int size) {
            return new YeartodateModel[size];
        }
    };

    public static ArrayList<YeartodateModel> getYearToDateList(JsonElement jsonElement) {
        ArrayList<YeartodateModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                YeartodateModel dealsModel = new YeartodateModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        furance_co2_consumption = Commons.getJsonString(jsonObject, "furance_co2_consumption");
        ac_co2_consumption = Commons.getJsonString(jsonObject, "ac_co2_consumption");
        daily_average_communte_co2_consumption = Commons.getJsonString(jsonObject, "daily_average_communte_co2_consumption");
        food_co2_consumption = Commons.getJsonString(jsonObject, "food_co2_consumption");
        air_travel_co2_consumption = Commons.getJsonString(jsonObject, "air_travel_co2_consumption");
        furnace_saving = Commons.getJsonString(jsonObject, "furnace_saving");
        ac_saving = Commons.getJsonString(jsonObject, "ac_saving");
        tree_saving = Commons.getJsonString(jsonObject, "tree_saving");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");

        JsonObject userObj = Commons.getJsonObject(jsonObject, "user");
        if (userObj != null) {
            user = UserModel.getUserModel(userObj);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(id);
        parcel.writeInt(fk_user_id);
        parcel.writeString(furance_co2_consumption);
        parcel.writeString(ac_co2_consumption);
        parcel.writeString(daily_average_communte_co2_consumption);
        parcel.writeString(food_co2_consumption);
        parcel.writeString(air_travel_co2_consumption);
        parcel.writeString(furnace_saving);
        parcel.writeString(ac_saving);
        parcel.writeString(tree_saving);
        parcel.writeLong(creationTimestamp);
        parcel.writeParcelable(user, i);
    }
}
