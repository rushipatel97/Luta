package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class NrCanAutoMobileAuditModel implements Parcelable {
    public int id;
    public int fk_user_id;
    public int old_nr_can_car_id;
    public int new_nr_can_car_id;
    public String kilometer_per_year;
    public String old_nr_can_car_type;
    public String new_nr_can_car_type;
    public int equivalent_trees_planted;
    public String status;

    public NrCanAutoMobileAuditModel(int id, int fk_user_id, int old_nr_can_car_id, int new_nr_can_car_id, String kilometer_per_year, String old_nr_can_car_type, String new_nr_can_car_type, int equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.old_nr_can_car_id = old_nr_can_car_id;
        this.new_nr_can_car_id = new_nr_can_car_id;
        this.kilometer_per_year = kilometer_per_year;
        this.old_nr_can_car_type = old_nr_can_car_type;
        this.new_nr_can_car_type = new_nr_can_car_type;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public NrCanAutoMobileAuditModel() {

    }

    public static ArrayList<NrCanAutoMobileAuditModel> nrCanAutoMobileAuditModels(JsonElement jsonElement) {
        ArrayList<NrCanAutoMobileAuditModel> nrCanAutoMobileAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel = new NrCanAutoMobileAuditModel();
                nrCanAutoMobileAuditModel.decodeJson(j);
                nrCanAutoMobileAuditModels.add(nrCanAutoMobileAuditModel);
            }
        }
        return nrCanAutoMobileAuditModels;
    }

    public static NrCanAutoMobileAuditModel getNrCanModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
                NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel = new NrCanAutoMobileAuditModel();
                nrCanAutoMobileAuditModel.decodeJson(jsonElement.getAsJsonObject());
                return nrCanAutoMobileAuditModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        old_nr_can_car_id = Commons.getJsonInt(jsonObject, "old_nr_can_car_id");
        new_nr_can_car_id = Commons.getJsonInt(jsonObject, "new_nr_can_car_id");
        kilometer_per_year = Commons.getJsonString(jsonObject, "kilometer_per_year");
        old_nr_can_car_type = Commons.getJsonString(jsonObject, "old_nr_can_car_type");
        new_nr_can_car_type = Commons.getJsonString(jsonObject, "new_nr_can_car_type");
        equivalent_trees_planted = Commons.getJsonInt(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.old_nr_can_car_id);
        dest.writeInt(this.new_nr_can_car_id);
        dest.writeString(this.kilometer_per_year);
        dest.writeString(this.old_nr_can_car_type);
        dest.writeString(this.new_nr_can_car_type);
        dest.writeInt(this.equivalent_trees_planted);
        dest.writeString(this.status);
    }

    protected NrCanAutoMobileAuditModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.old_nr_can_car_id = in.readInt();
        this.new_nr_can_car_id = in.readInt();
        this.kilometer_per_year = in.readString();
        this.old_nr_can_car_type = in.readString();
        this.new_nr_can_car_type = in.readString();
        this.equivalent_trees_planted = in.readInt();
        this.status = in.readString();
    }

    public static final Creator<NrCanAutoMobileAuditModel> CREATOR = new Creator<NrCanAutoMobileAuditModel>() {
        @Override
        public NrCanAutoMobileAuditModel createFromParcel(Parcel source) {
            return new NrCanAutoMobileAuditModel(source);
        }

        @Override
        public NrCanAutoMobileAuditModel[] newArray(int size) {
            return new NrCanAutoMobileAuditModel[size];
        }
    };
}

