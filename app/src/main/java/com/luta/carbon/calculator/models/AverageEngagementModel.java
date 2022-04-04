package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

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
