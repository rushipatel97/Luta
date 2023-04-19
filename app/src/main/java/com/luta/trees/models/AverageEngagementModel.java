package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AverageEngagementModel implements Parcelable {

    public int id;
    public int fk_user_id;
    public String averagekms;
    public String mode_of_transport;
    public String co2consumption;
    public String car_type;
    public int number_of_people;
    public long creationTimestamp;

    public String is_travelling_monday;
    public String is_travelling_tuesday;
    public String is_travelling_wednesday;
    public String is_travelling_thursday;
    public String is_travelling_friday;
    public String is_travelling_saturday;
    public String is_travelling_sunday;
    public String travel_type = "0";
    public AverageEngagementModel(int id, int fk_user_id, String averagekms, String mode_of_transport, String co2consumption, String car_type, int number_of_people, long creationTimestamp) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.averagekms = averagekms;
        this.mode_of_transport = mode_of_transport;
        this.co2consumption = co2consumption;
        this.car_type = car_type;
        this.number_of_people = number_of_people;
        this.creationTimestamp = creationTimestamp;
    }

    public AverageEngagementModel() {
    }

    public static ArrayList<AverageEngagementModel> getAverageEngagements(JsonElement jsonElement) {
        ArrayList<AverageEngagementModel> dailyEngagementModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                AverageEngagementModel dailyEngagementModel = new AverageEngagementModel();
                dailyEngagementModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dailyEngagementModels.add(dailyEngagementModel);
            }
        }
        return dailyEngagementModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        averagekms = Commons.getJsonString(jsonObject, "averagekms");
        mode_of_transport = Commons.getJsonString(jsonObject, "mode_of_transport");
        co2consumption = Commons.getJsonString(jsonObject, "co2consumption");
        car_type = Commons.getJsonString(jsonObject, "car_type");
        number_of_people = Commons.getJsonInt(jsonObject, "number_of_people");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");

        is_travelling_monday = Commons.getJsonString(jsonObject, "is_travelling_monday");
        is_travelling_tuesday = Commons.getJsonString(jsonObject, "is_travelling_tuesday");
        is_travelling_wednesday = Commons.getJsonString(jsonObject, "is_travelling_wednesday");
        is_travelling_thursday = Commons.getJsonString(jsonObject, "is_travelling_thursday");
        is_travelling_friday = Commons.getJsonString(jsonObject, "is_travelling_friday");
        is_travelling_saturday = Commons.getJsonString(jsonObject, "is_travelling_saturday");
        is_travelling_sunday = Commons.getJsonString(jsonObject, "is_travelling_sunday");
        travel_type = Commons.getJsonString(jsonObject, "travel_type");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.averagekms);
        dest.writeString(this.mode_of_transport);
        dest.writeString(this.co2consumption);
        dest.writeString(this.car_type);
        dest.writeInt(this.number_of_people);
        dest.writeLong(this.creationTimestamp);
        dest.writeString(this.is_travelling_monday);
        dest.writeString(this.is_travelling_tuesday);
        dest.writeString(this.is_travelling_wednesday);
        dest.writeString(this.is_travelling_thursday);
        dest.writeString(this.is_travelling_friday);
        dest.writeString(this.is_travelling_saturday);
        dest.writeString(this.is_travelling_sunday);
        dest.writeString(this.travel_type);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.averagekms = source.readString();
        this.mode_of_transport = source.readString();
        this.co2consumption = source.readString();
        this.car_type = source.readString();
        this.number_of_people = source.readInt();
        this.creationTimestamp = source.readLong();
        this.is_travelling_monday = source.readString();
        this.is_travelling_tuesday = source.readString();
        this.is_travelling_wednesday = source.readString();
        this.is_travelling_thursday = source.readString();
        this.is_travelling_friday = source.readString();
        this.is_travelling_saturday = source.readString();
        this.is_travelling_sunday = source.readString();
        this.travel_type = source.readString();
    }

    protected AverageEngagementModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.averagekms = in.readString();
        this.mode_of_transport = in.readString();
        this.co2consumption = in.readString();
        this.car_type = in.readString();
        this.number_of_people = in.readInt();
        this.creationTimestamp = in.readLong();
        this.is_travelling_monday = in.readString();
        this.is_travelling_tuesday = in.readString();
        this.is_travelling_wednesday = in.readString();
        this.is_travelling_thursday = in.readString();
        this.is_travelling_friday = in.readString();
        this.is_travelling_saturday = in.readString();
        this.is_travelling_sunday = in.readString();
        this.travel_type = in.readString();
    }

    public static final Creator<AverageEngagementModel> CREATOR = new Creator<AverageEngagementModel>() {
        @Override
        public AverageEngagementModel createFromParcel(Parcel source) {
            return new AverageEngagementModel(source);
        }

        @Override
        public AverageEngagementModel[] newArray(int size) {
            return new AverageEngagementModel[size];
        }
    };
}
