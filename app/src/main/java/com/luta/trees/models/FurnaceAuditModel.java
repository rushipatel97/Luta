package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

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
    public String user_control_furnace = "";
    public String user_building_livein;
    public String annual_ghg_emmision;
    public int equivalent_trees_planted;
    public String status;
    public String furance_type = "";
    public String pump_type = "";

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
        pump_type = Commons.getJsonString(jsonObject, "pump_type");
        furance_type = Commons.getJsonString(jsonObject, "furance_type");

        if (jsonObject.get("furanceAuditReport") != null && !jsonObject.get("furanceAuditReport").isJsonNull()) {
            furnaceAuditReportModel.decodeJson(jsonObject.get("furanceAuditReport").getAsJsonObject());

        }
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.furnaceAuditReportModel, flags);
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.current_furnace_age);
        dest.writeString(this.current_furnace_type);
        dest.writeString(this.state_name);
        dest.writeString(this.city_name);
        dest.writeString(this.postal_code);
        dest.writeString(this.user_control_furnace);
        dest.writeString(this.user_building_livein);
        dest.writeString(this.annual_ghg_emmision);
        dest.writeInt(this.equivalent_trees_planted);
        dest.writeString(this.status);
        dest.writeString(this.furance_type);
        dest.writeString(this.pump_type);
    }

    public void readFromParcel(Parcel source) {
        this.furnaceAuditReportModel = source.readParcelable(FurnaceAuditReportModel.class.getClassLoader());
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.current_furnace_age = source.readString();
        this.current_furnace_type = source.readString();
        this.state_name = source.readString();
        this.city_name = source.readString();
        this.postal_code = source.readString();
        this.user_control_furnace = source.readString();
        this.user_building_livein = source.readString();
        this.annual_ghg_emmision = source.readString();
        this.equivalent_trees_planted = source.readInt();
        this.status = source.readString();
        this.furance_type = source.readString();
        this.pump_type = source.readString();
    }

    protected FurnaceAuditModel(Parcel in) {
        this.furnaceAuditReportModel = in.readParcelable(FurnaceAuditReportModel.class.getClassLoader());
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.current_furnace_age = in.readString();
        this.current_furnace_type = in.readString();
        this.state_name = in.readString();
        this.city_name = in.readString();
        this.postal_code = in.readString();
        this.user_control_furnace = in.readString();
        this.user_building_livein = in.readString();
        this.annual_ghg_emmision = in.readString();
        this.equivalent_trees_planted = in.readInt();
        this.status = in.readString();
        this.furance_type = in.readString();
        this.pump_type = in.readString();
    }

    public static final Creator<FurnaceAuditModel> CREATOR = new Creator<FurnaceAuditModel>() {
        @Override
        public FurnaceAuditModel createFromParcel(Parcel source) {
            return new FurnaceAuditModel(source);
        }

        @Override
        public FurnaceAuditModel[] newArray(int size) {
            return new FurnaceAuditModel[size];
        }
    };
}
