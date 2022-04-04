package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class AirConditionAuditModel implements Parcelable {

    public AcAuditReportModel acAuditReportModel = new AcAuditReportModel();
    public int id;
    public int fk_user_id;
    public String current_furnace_age;
    public String state_name;
    public String city_name;
    public String postal_code;
    public int equivalent_trees_planted;
    public String annual_ghg_emmision;
    public String status;
    public String user_control_ac;
    public String user_building_livein;

    public AirConditionAuditModel(int id, int fk_user_id, String current_furnace_age, String state_name, String city_name, String postal_code, int equivalent_trees_planted, String status) {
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

    protected AirConditionAuditModel(Parcel in) {
        acAuditReportModel = in.readParcelable(AcAuditReportModel.class.getClassLoader());
        id = in.readInt();
        fk_user_id = in.readInt();
        current_furnace_age = in.readString();
        state_name = in.readString();
        city_name = in.readString();
        postal_code = in.readString();
        equivalent_trees_planted = in.readInt();
        annual_ghg_emmision = in.readString();
        status = in.readString();
        user_control_ac = in.readString();
        user_building_livein = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(acAuditReportModel, flags);
        dest.writeInt(id);
        dest.writeInt(fk_user_id);
        dest.writeString(current_furnace_age);
        dest.writeString(state_name);
        dest.writeString(city_name);
        dest.writeString(postal_code);
        dest.writeInt(equivalent_trees_planted);
        dest.writeString(annual_ghg_emmision);
        dest.writeString(status);
        dest.writeString(user_control_ac);
        dest.writeString(user_building_livein);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<AirConditionAuditModel> CREATOR = new Creator<AirConditionAuditModel>() {
        @Override
        public AirConditionAuditModel createFromParcel(Parcel in) {
            return new AirConditionAuditModel(in);
        }

        @Override
        public AirConditionAuditModel[] newArray(int size) {
            return new AirConditionAuditModel[size];
        }
    };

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
        equivalent_trees_planted = Commons.getJsonInt(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");
        user_control_ac = Commons.getJsonString(jsonObject, "user_control_ac");
        user_building_livein = Commons.getJsonString(jsonObject, "user_building_livein");
        annual_ghg_emmision = Commons.getJsonString(jsonObject, "annual_ghg_emmision");

        if (jsonObject.get("acAuditReport") != null && !jsonObject.get("acAuditReport").isJsonNull()) {
            acAuditReportModel.decodeJson(jsonObject.get("acAuditReport").getAsJsonObject());
        }
    }
}
