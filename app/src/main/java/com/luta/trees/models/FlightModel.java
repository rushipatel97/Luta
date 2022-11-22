package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class FlightModel implements Parcelable {

    public int id;
    public int fk_user_id;
    public String air_distance;
    public String flight_option;
    public String travel_mode;
    public String ghg_emission;
    public long creationTimestamp;

    public static ArrayList<FlightModel> getFlight(JsonElement jsonElement) {
        ArrayList<FlightModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                FlightModel dealsModel = new FlightModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        air_distance = Commons.getJsonString(jsonObject, "air_distance");
        flight_option = Commons.getJsonString(jsonObject, "flight_option");
        travel_mode = Commons.getJsonString(jsonObject, "travel_mode");
        ghg_emission = Commons.getJsonString(jsonObject, "ghg_emission");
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
        dest.writeString(this.air_distance);
        dest.writeString(this.flight_option);
        dest.writeString(this.travel_mode);
        dest.writeString(this.ghg_emission);
        dest.writeLong(this.creationTimestamp);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.air_distance = source.readString();
        this.flight_option = source.readString();
        this.travel_mode = source.readString();
        this.ghg_emission = source.readString();
        this.creationTimestamp = source.readLong();
    }

    public FlightModel() {
    }

    protected FlightModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.air_distance = in.readString();
        this.flight_option = in.readString();
        this.travel_mode = in.readString();
        this.ghg_emission = in.readString();
        this.creationTimestamp = in.readLong();
    }

    public static final Creator<FlightModel> CREATOR = new Creator<FlightModel>() {
        @Override
        public FlightModel createFromParcel(Parcel source) {
            return new FlightModel(source);
        }

        @Override
        public FlightModel[] newArray(int size) {
            return new FlightModel[size];
        }
    };
}
