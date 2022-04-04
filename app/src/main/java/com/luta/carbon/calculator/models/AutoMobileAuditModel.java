package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class AutoMobileAuditModel implements Parcelable {

    public VincentricCarModel vincentricCarModel = new VincentricCarModel();
    public VincentricCarModel vincentric_gasoline_car = new VincentricCarModel();
    public VincentricCarModel vincentric_ev_phev_car = new VincentricCarModel();
    public int id;
    public int fk_user_id;
    public int user_car_vincentric_trimid;
    public int gasoline_car_vincentric_trimid;
    public int ev_car_vincentric_trimid;
    public String kilometer_travel_per_year;
    public String province;
    public double current_car_ghg_emission;
    public double current_car_cost;
    public int selected_car_id;
    public double selected_car_ghg_emission;
    public double selected_car_cost;
    public String yearofownership;
    public String status;
    public int nr_can_car_year;
    public String nr_can_car_make;
    public String nr_can_car_model;
    public double nr_can_car_co2_emission;
    public String nr_can_car_type;
    public int selected_car_year;
    public String selected_car_make;
    public String selected_car_model;

    public AutoMobileAuditModel(){

    }

    public AutoMobileAuditModel(int id, int fk_user_id, int user_car_vincentric_trimid, int gasoline_car_vincentric_trimid, int ev_car_vincentric_trimid, String kilometer_travel_per_year, String province, double current_car_ghg_emission, double current_car_cost, int selected_car_id, double selected_car_ghg_emission, double selected_car_cost, String yearofownership, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.user_car_vincentric_trimid = user_car_vincentric_trimid;
        this.gasoline_car_vincentric_trimid = gasoline_car_vincentric_trimid;
        this.ev_car_vincentric_trimid = ev_car_vincentric_trimid;
        this.kilometer_travel_per_year = kilometer_travel_per_year;
        this.province = province;
        this.current_car_ghg_emission = current_car_ghg_emission;
        this.current_car_cost = current_car_cost;
        this.selected_car_id = selected_car_id;
        this.selected_car_ghg_emission = selected_car_ghg_emission;
        this.selected_car_cost = selected_car_cost;
        this.yearofownership = yearofownership;
        this.status = status;
    }

    public static ArrayList<AutoMobileAuditModel> autoMobileAuditModels(JsonElement jsonElement) {
        ArrayList<AutoMobileAuditModel> airConditionAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                AutoMobileAuditModel airConditionAuditModel = new AutoMobileAuditModel();
                airConditionAuditModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                airConditionAuditModels.add(airConditionAuditModel);
            }
        }
        return airConditionAuditModels;
    }

    public static AutoMobileAuditModel autoMobileAuditModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            AutoMobileAuditModel airConditionAuditModel = new AutoMobileAuditModel();
            airConditionAuditModel.decodeJson(jsonElement.getAsJsonObject());
            return airConditionAuditModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        user_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "user_car_vincentric_trimid");
        gasoline_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "gasoline_car_vincentric_trimid");
        ev_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "ev_car_vincentric_trimid");
        kilometer_travel_per_year = Commons.getJsonString(jsonObject, "kilometer_travel_per_year");
        province = Commons.getJsonString(jsonObject, "province");
        current_car_ghg_emission = Commons.getJsonDouble(jsonObject, "current_car_ghg_emission");
        current_car_cost = Commons.getJsonDouble(jsonObject, "current_car_cost");
        selected_car_id = Commons.getJsonInt(jsonObject, "selected_car_id");
        selected_car_ghg_emission = Commons.getJsonDouble(jsonObject, "selected_car_ghg_emission");
        selected_car_cost = Commons.getJsonDouble(jsonObject, "selected_car_cost");
        yearofownership = Commons.getJsonString(jsonObject, "yearofownership");
        status = Commons.getJsonString(jsonObject, "status");
        nr_can_car_year = Commons.getJsonInt(jsonObject, "nr_can_car_year");
        nr_can_car_make = Commons.getJsonString(jsonObject, "nr_can_car_make");
        nr_can_car_model = Commons.getJsonString(jsonObject, "nr_can_car_model");
        nr_can_car_co2_emission = Commons.getJsonDouble(jsonObject, "nr_can_car_co2_emission");
        nr_can_car_type = Commons.getJsonString(jsonObject, "nr_can_car_type");
        selected_car_year = Commons.getJsonInt(jsonObject, "selected_car_year");
        selected_car_make = Commons.getJsonString(jsonObject, "selected_car_make");
        selected_car_model = Commons.getJsonString(jsonObject, "selected_car_model");

        if (jsonObject.get("vincentric_used_car") != null && !jsonObject.get("vincentric_used_car").isJsonNull()) {
            vincentricCarModel.decodeJson(jsonObject.get("vincentric_used_car").getAsJsonObject());
        }

        if (jsonObject.get("vincentric_gasoline_car") != null && !jsonObject.get("vincentric_gasoline_car").isJsonNull()) {
            vincentric_gasoline_car.decodeJson(jsonObject.get("vincentric_gasoline_car").getAsJsonObject());
        }

        if (jsonObject.get("vincentric_ev_phev_car") != null && !jsonObject.get("vincentric_ev_phev_car").isJsonNull()) {
            vincentric_ev_phev_car.decodeJson(jsonObject.get("vincentric_ev_phev_car").getAsJsonObject());
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.vincentricCarModel, flags);
        dest.writeParcelable(this.vincentric_gasoline_car, flags);
        dest.writeParcelable(this.vincentric_ev_phev_car, flags);
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.user_car_vincentric_trimid);
        dest.writeInt(this.gasoline_car_vincentric_trimid);
        dest.writeInt(this.ev_car_vincentric_trimid);
        dest.writeString(this.kilometer_travel_per_year);
        dest.writeString(this.province);
        dest.writeDouble(this.current_car_ghg_emission);
        dest.writeDouble(this.current_car_cost);
        dest.writeInt(this.selected_car_id);
        dest.writeDouble(this.selected_car_ghg_emission);
        dest.writeDouble(this.selected_car_cost);
        dest.writeString(this.yearofownership);
        dest.writeString(this.status);
        dest.writeInt(this.nr_can_car_year);
        dest.writeString(this.nr_can_car_make);
        dest.writeString(this.nr_can_car_model);
        dest.writeDouble(this.nr_can_car_co2_emission);
        dest.writeString(this.nr_can_car_type);
        dest.writeInt(this.selected_car_year);
        dest.writeString(this.selected_car_make);
        dest.writeString(this.selected_car_model);
    }

    public void readFromParcel(Parcel source) {
        this.vincentricCarModel = source.readParcelable(VincentricCarModel.class.getClassLoader());
        this.vincentric_gasoline_car = source.readParcelable(VincentricCarModel.class.getClassLoader());
        this.vincentric_ev_phev_car = source.readParcelable(VincentricCarModel.class.getClassLoader());
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.user_car_vincentric_trimid = source.readInt();
        this.gasoline_car_vincentric_trimid = source.readInt();
        this.ev_car_vincentric_trimid = source.readInt();
        this.kilometer_travel_per_year = source.readString();
        this.province = source.readString();
        this.current_car_ghg_emission = source.readDouble();
        this.current_car_cost = source.readDouble();
        this.selected_car_id = source.readInt();
        this.selected_car_ghg_emission = source.readDouble();
        this.selected_car_cost = source.readDouble();
        this.yearofownership = source.readString();
        this.status = source.readString();
        this.nr_can_car_year = source.readInt();
        this.nr_can_car_make = source.readString();
        this.nr_can_car_model = source.readString();
        this.nr_can_car_co2_emission = source.readDouble();
        this.nr_can_car_type = source.readString();
        this.selected_car_year = source.readInt();
        this.selected_car_make = source.readString();
        this.selected_car_model = source.readString();
    }

    protected AutoMobileAuditModel(Parcel in) {
        this.vincentricCarModel = in.readParcelable(VincentricCarModel.class.getClassLoader());
        this.vincentric_gasoline_car = in.readParcelable(VincentricCarModel.class.getClassLoader());
        this.vincentric_ev_phev_car = in.readParcelable(VincentricCarModel.class.getClassLoader());
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.user_car_vincentric_trimid = in.readInt();
        this.gasoline_car_vincentric_trimid = in.readInt();
        this.ev_car_vincentric_trimid = in.readInt();
        this.kilometer_travel_per_year = in.readString();
        this.province = in.readString();
        this.current_car_ghg_emission = in.readDouble();
        this.current_car_cost = in.readDouble();
        this.selected_car_id = in.readInt();
        this.selected_car_ghg_emission = in.readDouble();
        this.selected_car_cost = in.readDouble();
        this.yearofownership = in.readString();
        this.status = in.readString();
        this.nr_can_car_year = in.readInt();
        this.nr_can_car_make = in.readString();
        this.nr_can_car_model = in.readString();
        this.nr_can_car_co2_emission = in.readDouble();
        this.nr_can_car_type = in.readString();
        this.selected_car_year = in.readInt();
        this.selected_car_make = in.readString();
        this.selected_car_model = in.readString();
    }

    public static final Creator<AutoMobileAuditModel> CREATOR = new Creator<AutoMobileAuditModel>() {
        @Override
        public AutoMobileAuditModel createFromParcel(Parcel source) {
            return new AutoMobileAuditModel(source);
        }

        @Override
        public AutoMobileAuditModel[] newArray(int size) {
            return new AutoMobileAuditModel[size];
        }
    };
}