package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.luta.trees.utils.Commons;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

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

    public int likeCount;
    public int dislikeCount;
    public int commentCount;

    public int isLikeByYou;

    public int fk_user_id;
    public int user_participation_point;
    public int joined_user_count;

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
    public static ChallengesModel fromJsonString(String jsonString) {
        JsonObject jsonObject = JsonParser.parseString(jsonString).getAsJsonObject();
        ChallengesModel model = new ChallengesModel();
        model.decodeJson(jsonObject);
        return model;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        challenge_name = Commons.getJsonString(jsonObject, "challenge_name");
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            challenge_description = Commons.getJsonString(jsonObject, "french_challenge_description");
        } else {
            challenge_description = Commons.getJsonString(jsonObject, "challenge_description");
        }
        challenge_cover_image = Commons.getJsonString(jsonObject, "challenge_cover_image");
        status = Commons.getJsonString(jsonObject, "userstatus");
        challenge_start_date = Commons.getJsonLong(jsonObject, "challenge_start_date");
        challenge_end_date = Commons.getJsonLong(jsonObject, "challenge_end_date");
        challengeJoinedTimestamp = Commons.getJsonLong(jsonObject, "challengeJoinedTimestamp");
        number_of_days = String.valueOf(Commons.getJsonInt(jsonObject, "days"));
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            incentives = Commons.getJsonString(jsonObject, "french_prize");
        } else {
            incentives = Commons.getJsonString(jsonObject, "prize");
        }
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        dislikeCount = Commons.getJsonInt(jsonObject, "dislikeCount");
        commentCount = Commons.getJsonInt(jsonObject, "commentCount");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        user_participation_point = Commons.getJsonInt(jsonObject, "user_participation_point");
        joined_user_count = Commons.getJsonInt(jsonObject, "joined_user_count");

        //  SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy HH:mm");
        Locale locale;
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            locale = Locale.FRENCH;
        } else {
            locale = Locale.US;
        }
        SimpleDateFormat formatter = new SimpleDateFormat("EEEE, dd MMM, yyyy, hh:mm a zzz", locale);
        start_date = formatter.format(new Date(challenge_start_date * 1000));
        end_Date = formatter.format(new Date(challenge_end_date * 1000));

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
        dest.writeInt(this.likeCount);
        dest.writeInt(this.dislikeCount);
        dest.writeInt(this.commentCount);
        dest.writeInt(this.isLikeByYou);
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.user_participation_point);
        dest.writeInt(this.joined_user_count);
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
        this.likeCount = source.readInt();
        this.dislikeCount = source.readInt();
        this.commentCount = source.readInt();
        this.isLikeByYou = source.readInt();
        this.fk_user_id = source.readInt();
        this.user_participation_point = source.readInt();
        this.joined_user_count = source.readInt();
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
        this.likeCount = in.readInt();
        this.dislikeCount = in.readInt();
        this.commentCount = in.readInt();
        this.isLikeByYou = in.readInt();
        this.fk_user_id = in.readInt();
        this.user_participation_point = in.readInt();
        this.joined_user_count = in.readInt();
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
}