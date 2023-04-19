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
    public String business_trip;
    public String offset;
    public String departure_airport;
    public String arrival_airport;
    public int fk_departure_airport_id;
    public int fk_arrival_airport_id;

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
        business_trip = Commons.getJsonString(jsonObject, "business_trip");
        offset = Commons.getJsonString(jsonObject, "offset");
        departure_airport = Commons.getJsonString(jsonObject, "departure_airport");
        arrival_airport = Commons.getJsonString(jsonObject, "arrival_airport");
        fk_departure_airport_id = Commons.getJsonInt(jsonObject, "fk_departure_airport_id");
        fk_arrival_airport_id = Commons.getJsonInt(jsonObject, "fk_arrival_airport_id");
    }

    public FlightModel() {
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
        dest.writeString(this.business_trip);
        dest.writeString(this.offset);
        dest.writeString(this.departure_airport);
        dest.writeString(this.arrival_airport);
        dest.writeInt(this.fk_departure_airport_id);
        dest.writeInt(this.fk_arrival_airport_id);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.air_distance = source.readString();
        this.flight_option = source.readString();
        this.travel_mode = source.readString();
        this.ghg_emission = source.readString();
        this.creationTimestamp = source.readLong();
        this.business_trip = source.readString();
        this.offset = source.readString();
        this.departure_airport = source.readString();
        this.arrival_airport = source.readString();
        this.fk_departure_airport_id = source.readInt();
        this.fk_arrival_airport_id = source.readInt();
    }

    protected FlightModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.air_distance = in.readString();
        this.flight_option = in.readString();
        this.travel_mode = in.readString();
        this.ghg_emission = in.readString();
        this.creationTimestamp = in.readLong();
        this.business_trip = in.readString();
        this.offset = in.readString();
        this.departure_airport = in.readString();
        this.arrival_airport = in.readString();
        this.fk_departure_airport_id = in.readInt();
        this.fk_arrival_airport_id = in.readInt();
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
