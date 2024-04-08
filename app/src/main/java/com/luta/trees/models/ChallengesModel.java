package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class ChallengesModel implements Parcelable {

    public int id;
    public String challenge_name;
    public String challenge_description;
    public String challenge_cover_image;
    public long challenge_start_date;
    public long challenge_end_date;
    public long challengeJoinedTimestamp;
    public String start_date;
    public String currentChallengeDay;
    public String end_Date;

    public String status;
    public String number_of_days;
    public String incentives;

    public ChallengesModel() {
    }

    public ChallengesModel(String challenge_name, String challenge_description, String challenge_cover_image, String start_date, String end_Date) {
        this.challenge_name = challenge_name;
        this.challenge_description = challenge_description;
        this.challenge_cover_image = challenge_cover_image;
        this.start_date = start_date;
        this.end_Date = end_Date;
    }

    public static ArrayList<ChallengesModel> getChallenges(JsonElement jsonElement) {
        ArrayList<ChallengesModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ChallengesModel dealsModel = new ChallengesModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        challenge_name = Commons.getJsonString(jsonObject, "challenge_name");
        challenge_description = Commons.getJsonString(jsonObject, "challenge_description");
        challenge_cover_image = Commons.getJsonString(jsonObject, "challenge_cover_image");
        status = Commons.getJsonString(jsonObject, "userstatus");
        challenge_start_date = Commons.getJsonLong(jsonObject, "challenge_start_date");
        challenge_end_date = Commons.getJsonLong(jsonObject, "challenge_end_date");
        challengeJoinedTimestamp = Commons.getJsonLong(jsonObject, "challengeJoinedTimestamp");

        //  SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy HH:mm");
        SimpleDateFormat formatter = new SimpleDateFormat("EEEE, d MMMM yyyy");
        start_date = formatter.format(new Date(challenge_start_date * 1000));
        end_Date = formatter.format(new Date(challenge_end_date * 1000));

        start_date = addDaySuffix(start_date);
        end_Date = addDaySuffix(end_Date);

        long currentTimeStamp = System.currentTimeMillis();
        long differentTimeStamp = (currentTimeStamp) - (challengeJoinedTimestamp * 1000);
        long differenceInDays = ((differentTimeStamp) / (1000 * 60 * 60 * 24)) + 1;
        currentChallengeDay = String.valueOf(differenceInDays);

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.challenge_name);
        dest.writeString(this.challenge_description);
        dest.writeString(this.challenge_cover_image);
        dest.writeString(this.number_of_days);
        dest.writeString(this.status);
        dest.writeString(this.incentives);
        dest.writeString(this.start_date);
        dest.writeString(this.end_Date);
        dest.writeString(this.currentChallengeDay);
        dest.writeLong(this.challenge_start_date);
        dest.writeLong(this.challenge_end_date);
        dest.writeLong(this.challengeJoinedTimestamp);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.challenge_name = source.readString();
        this.challenge_description = source.readString();
        this.challenge_cover_image = source.readString();
        this.status = source.readString();
        this.incentives = source.readString();
        this.start_date = source.readString();
        this.end_Date = source.readString();
        this.currentChallengeDay = source.readString();
        this.number_of_days = source.readString();
        this.challenge_start_date = source.readLong();
        this.challenge_end_date = source.readLong();
        this.challengeJoinedTimestamp = source.readLong();
    }

    protected ChallengesModel(Parcel in) {
        this.id = in.readInt();
        this.challenge_name = in.readString();
        this.challenge_description = in.readString();
        this.challenge_cover_image = in.readString();
        this.status = in.readString();
        this.incentives = in.readString();
        this.start_date = in.readString();
        this.end_Date = in.readString();
        this.number_of_days = in.readString();
        this.currentChallengeDay = in.readString();
        this.challenge_start_date = in.readLong();
        this.challenge_end_date = in.readLong();
        this.challengeJoinedTimestamp = in.readLong();
    }

    public static final Creator<ChallengesModel> CREATOR = new Creator<ChallengesModel>() {
        @Override
        public ChallengesModel createFromParcel(Parcel source) {
            return new ChallengesModel(source);
        }

        @Override
        public ChallengesModel[] newArray(int size) {
            return new ChallengesModel[size];
        }
    };

    public String addDaySuffix(String date) {
        if (date != null && !date.isEmpty()) {
            String[] parts = date.split(" ");
            if (parts.length >= 2) {
                String day = parts[1];
                int dayInt = Integer.parseInt(day);
                switch (dayInt) {
                    case 1:
                    case 21:
                    case 31:
                        day += "st";
                        break;
                    case 2:
                    case 22:
                        day += "nd";
                        break;
                    case 3:
                    case 23:
                        day += "rd";
                        break;
                    default:
                        day += "th";
                        break;
                }
                parts[1] = day;
                return String.join(" ", parts);
            }
        }
        return date;
    }
}