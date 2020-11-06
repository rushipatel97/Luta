package com.luta.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class AirConditionAuditModel implements Parcelable {

    public AcAuditReportModel acAuditReportModel = new AcAuditReportModel();
    public int id;
    public int fk_user_id;
    public String current_furnace_age;
    public String state_name;
    public String city_name;
    public String postal_code;
    public String equivalent_trees_planted;
    public String status;

    public AirConditionAuditModel(int id, int fk_user_id, String current_furnace_age, String state_name, String city_name, String postal_code, String equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.state_name = state_name;
        this.city_name = city_name;
        this.postal_code = postal_code;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public AirConditionAuditModel() {

    }

    public static ArrayList<AirConditionAuditModel> airConditionAuditModels(JsonElement jsonElement) {
        ArrayList<AirConditionAuditModel> airConditionAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();
                airConditionAuditModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                airConditionAuditModels.add(airConditionAuditModel);
            }
        }
        return airConditionAuditModels;
    }

    public static AirConditionAuditModel airConditionAuditModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();
            airConditionAuditModel.decodeJson(jsonElement.getAsJsonObject());
            return airConditionAuditModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        current_furnace_age = Commons.getJsonString(jsonObject, "current_furnace_age");
        state_name = Commons.getJsonString(jsonObject, "state_name");
        city_name = Commons.getJsonString(jsonObject, "city_name");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        equivalent_trees_planted = Commons.getJsonString(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");

        if (jsonObject.get("acAuditReport") != null && !jsonObject.get("acAuditReport").isJsonNull()) {
            acAuditReportModel.decodeJson(jsonObject.get("acAuditReport").getAsJsonObject());
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.acAuditReportModel, flags);
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.current_furnace_age);
        dest.writeString(this.state_name);
        dest.writeString(this.city_name);
        dest.writeString(this.postal_code);
        dest.writeString(this.equivalent_trees_planted);
        dest.writeString(this.status);
    }

    protected AirConditionAuditModel(Parcel in) {
        this.acAuditReportModel = in.readParcelable(AcAuditReportModel.class.getClassLoader());
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.current_furnace_age = in.readString();
        this.state_name = in.readString();
        this.city_name = in.readString();
        this.postal_code = in.readString();
        this.equivalent_trees_planted = in.readString();
        this.status = in.readString();
    }

    public static final Creator<AirConditionAuditModel> CREATOR = new Creator<AirConditionAuditModel>() {
        @Override
        public AirConditionAuditModel createFromParcel(Parcel source) {
            return new AirConditionAuditModel(source);
        }

        @Override
        public AirConditionAuditModel[] newArray(int size) {
            return new AirConditionAuditModel[size];
        }
    };
}
