package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ContestModel implements Parcelable {

    public int id;
    public String contest_name;
    public String contest_description;
    public String contest_image;
    public long contest_start_date;
    public long contest_end_date;
    public String prize;
    public int rank;

    public String start_date;
    public String end_Date;
    public String is_knowledge_test;
    public int isUserCompletedKnowlwdgeTestQuestions;
    public ContestModel() {
    }

    public static ArrayList<ContestModel> getContests(JsonElement jsonElement) {
        ArrayList<ContestModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ContestModel dealsModel = new ContestModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        contest_name = Commons.getJsonString(jsonObject, "contest_name");
        contest_description = Commons.getJsonString(jsonObject, "contest_description");
        contest_image = Commons.getJsonString(jsonObject, "contest_image");
        contest_start_date = Commons.getJsonLong(jsonObject, "contest_start_date");
        contest_end_date = Commons.getJsonLong(jsonObject, "contest_end_date");
        prize = Commons.getJsonString(jsonObject, "prize");
        is_knowledge_test = Commons.getJsonString(jsonObject, "is_knowledge_test");
        isUserCompletedKnowlwdgeTestQuestions = Commons.getJsonInt(jsonObject, "isUserCompletedKnowlwdgeTestQuestions");
        rank = Commons.getJsonInt(jsonObject, "rank");

        SimpleDateFormat formatter = new SimpleDateFormat("dd MMM, yyyy HH:mm");
        start_date = formatter.format(new Date(contest_start_date * 1000));
        end_Date = formatter.format(new Date(contest_end_date * 1000));

        /*CharSequence start = DateUtils.getRelativeTimeSpanString(contest_start_date * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
        start_date = start.toString();

        CharSequence end = DateUtils.getRelativeTimeSpanString(contest_end_date * 1000, Calendar.getInstance().getTimeInMillis(), DateUtils.MINUTE_IN_MILLIS);
        end_Date = end.toString();*/
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.contest_name);
        dest.writeString(this.contest_description);
        dest.writeString(this.contest_image);
        dest.writeLong(this.contest_start_date);
        dest.writeLong(this.contest_end_date);
        dest.writeString(this.prize);
        dest.writeString(this.is_knowledge_test);
        dest.writeInt(this.isUserCompletedKnowlwdgeTestQuestions);
        dest.writeInt(this.rank);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.contest_name = source.readString();
        this.contest_description = source.readString();
        this.contest_image = source.readString();
        this.contest_start_date = source.readLong();
        this.contest_end_date = source.readLong();
        this.prize = source.readString();
        this.is_knowledge_test = source.readString();
        this.isUserCompletedKnowlwdgeTestQuestions = source.readInt();
        this.rank = source.readInt();
    }

    protected ContestModel(Parcel in) {
        this.id = in.readInt();
        this.contest_name = in.readString();
        this.contest_description = in.readString();
        this.contest_image = in.readString();
        this.contest_start_date = in.readLong();
        this.contest_end_date = in.readLong();
        this.prize = in.readString();
        this.is_knowledge_test = in.readString();
        this.isUserCompletedKnowlwdgeTestQuestions = in.readInt();
        this.rank = in.readInt();
    }

    public static final Creator<ContestModel> CREATOR = new Creator<ContestModel>() {
        @Override
        public ContestModel createFromParcel(Parcel source) {
            return new ContestModel(source);
        }

        @Override
        public ContestModel[] newArray(int size) {
            return new ContestModel[size];
        }
    };
}