package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class FurnaceAuditModel implements Parcelable {

    public FurnaceAuditReportModel furnaceAuditReportModel = new FurnaceAuditReportModel();
    public int id;
    public int fk_user_id;
    public String current_furnace_age;
    public String current_furnace_type;
    public String state_name;
    public String city_name;
    public String postal_code;
    public String user_control_furnace;
    public String user_building_livein;
    public String annual_ghg_emmision;
    public int equivalent_trees_planted;
    public String status;

    public FurnaceAuditModel(int id, int fk_user_id, String current_furnace_age,
                             String current_furnace_type, String state_name, String city_name,
                             String postal_code, int equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.current_furnace_type = current_furnace_type;
        this.state_name = state_name;
        this.city_name = city_name;
        this.postal_code = postal_code;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public FurnaceAuditModel() {

    }

    protected FurnaceAuditModel(Parcel in) {
        furnaceAuditReportModel = in.readParcelable(FurnaceAuditReportModel.class.getClassLoader());
        id = in.readInt();
        fk_user_id = in.readInt();
        current_furnace_age = in.readString();
        current_furnace_type = in.readString();
        state_name = in.readString();
        city_name = in.readString();
        postal_code = in.readString();
        user_control_furnace = in.readString();
        user_building_livein = in.readString();
        annual_ghg_emmision = in.readString();
        equivalent_trees_planted = in.readInt();
        status = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(furnaceAuditReportModel, flags);
        dest.writeInt(id);
        dest.writeInt(fk_user_id);
        dest.writeString(current_furnace_age);
        dest.writeString(current_furnace_type);
        dest.writeString(state_name);
        dest.writeString(city_name);
        dest.writeString(postal_code);
        dest.writeString(user_control_furnace);
        dest.writeString(user_building_livein);
        dest.writeString(annual_ghg_emmision);
        dest.writeInt(equivalent_trees_planted);
        dest.writeString(status);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<FurnaceAuditModel> CREATOR = new Creator<FurnaceAuditModel>() {
        @Override
        public FurnaceAuditModel createFromParcel(Parcel in) {
            return new FurnaceAuditModel(in);
        }

        @Override
        public FurnaceAuditModel[] newArray(int size) {
            return new FurnaceAuditModel[size];
        }
    };

    public static ArrayList<FurnaceAuditModel> furnaceAuditModels(JsonElement jsonElement) {
        ArrayList<FurnaceAuditModel> furnaceAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
                furnaceAuditModel.decodeJson(j);
                furnaceAuditModels.add(furnaceAuditModel);
            }
        }
        return furnaceAuditModels;
    }

    public static FurnaceAuditModel furnaceAuditModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
                FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
                furnaceAuditModel.decodeJson(jsonObject);
                return furnaceAuditModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        current_furnace_age = Commons.getJsonString(jsonObject, "current_furnace_age");
        current_furnace_type = Commons.getJsonString(jsonObject, "current_furnace_type");
        state_name = Commons.getJsonString(jsonObject, "state_name");
        city_name = Commons.getJsonString(jsonObject, "city_name");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        equivalent_trees_planted = Commons.getJsonInt(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");
        user_building_livein = Commons.getJsonString(jsonObject, "user_building_livein");
        user_control_furnace = Commons.getJsonString(jsonObject, "user_control_furnace");
        annual_ghg_emmision = Commons.getJsonString(jsonObject, "annual_ghg_emmision");

        if (jsonObject.get("furanceAuditReport") != null && !jsonObject.get("furanceAuditReport").isJsonNull()) {
            furnaceAuditReportModel.decodeJson(jsonObject.get("furanceAuditReport").getAsJsonObject());

        }
    }
}
